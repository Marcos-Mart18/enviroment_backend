package pe.edu.upeu.gestionambientes;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ApiIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String token = null;

    // ========== AUTH TESTS ==========

    @Test
    public void test01_Login_Success() {
        String url = "http://localhost:" + port + "/api/auth/login";
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        String requestBody = "{\"username\":\"admin\",\"password\":\"admin123\"}";
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        
        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
        
        System.out.println("=== test01_Login_Success ===");
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody());
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("access_token"));
        
        // Guardar token para siguientes tests
        String body = response.getBody();
        int tokenStart = body.indexOf("\"access_token\":\"") + 17;
        int tokenEnd = body.indexOf("\"", tokenStart);
        token = body.substring(tokenStart, tokenEnd);
        
        System.out.println("Token obtained: " + token.substring(0, Math.min(30, token.length())) + "...");
    }

    @Test
    public void test02_Login_InvalidPassword() {
        String url = "http://localhost:" + port + "/api/auth/login";
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        String requestBody = "{\"username\":\"admin\",\"password\":\"wrongpassword\"}";
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        
        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
        
        System.out.println("=== test02_Login_InvalidPassword ===");
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody());
        
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    // ========== SCHEDULE TESTS ==========

    @Test
    public void test03_Schedule_GetAll_WithoutToken_ShouldFail() {
        String url = "http://localhost:" + port + "/api/v1/schedules";
        
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        
        System.out.println("=== test03_Schedule_GetAll_WithoutToken_ShouldFail ===");
        System.out.println("Status: " + response.getStatusCode());
        
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    public void test04_Schedule_GetAll_WithToken() {
        // Primero login para obtener token
        String loginUrl = "http://localhost:" + port + "/api/auth/login";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String loginBody = "{\"username\":\"admin\",\"password\":\"admin123\"}";
        ResponseEntity<String> loginResponse = restTemplate.postForEntity(loginUrl, new HttpEntity<>(loginBody, headers), String.class);
        
        String token = extractToken(loginResponse.getBody());
        
        // Ahora probar schedule con token
        String url = "http://localhost:" + port + "/api/v1/schedules";
        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.set("Authorization", "Bearer " + token);
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(authHeaders), String.class);
        
        System.out.println("=== test04_Schedule_GetAll_WithToken ===");
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody());
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("[") || response.getBody().contains("idSchedule"));
    }

    @Test
    public void test05_Schedule_Create() {
        // Obtener token
        String token = getToken();
        
        String url = "http://localhost:" + port + "/api/v1/schedules";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        
        String requestBody = """
            {
                "startTime": "20:00:00",
                "endTime": "21:00:00",
                "isActive": true,
                "idTypeHour": 1,
                "idAcademicSpace": 1,
                "idWeekDay": 1
            }
            """;
        
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
        
        System.out.println("=== test05_Schedule_Create ===");
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody());
        
        assertTrue(response.getStatusCode().is2xxSuccessful() || response.getStatusCode() == HttpStatus.CREATED);
        assertTrue(response.getBody().contains("idSchedule"));
    }

    @Test
    public void test06_Schedule_Update() {
        String token = getToken();
        
        // Primero crear uno nuevo
        String createUrl = "http://localhost:" + port + "/api/v1/schedules";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        
        String createBody = """
            {
                "startTime": "21:00:00",
                "endTime": "22:00:00",
                "isActive": true,
                "idTypeHour": 1,
                "idAcademicSpace": 1,
                "idWeekDay": 2
            }
            """;
        
        ResponseEntity<String> createResponse = restTemplate.postForEntity(createUrl, new HttpEntity<>(createBody, headers), String.class);
        System.out.println("=== test06_Schedule_Update - Create ===");
        System.out.println("Status: " + createResponse.getStatusCode());
        
        // Ahora actualizar (asumiendo que hay al menos un registro)
        String getUrl = "http://localhost:" + port + "/api/v1/schedules";
        ResponseEntity<String> getResponse = restTemplate.exchange(getUrl, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        if (getResponse.getBody() != null && getResponse.getBody().contains("idSchedule")) {
            // Extraer ID del primer schedule
            int idStart = getResponse.getBody().indexOf("\"idSchedule\":") + 12;
            int idEnd = getResponse.getBody().indexOf(",", idStart);
            if (idEnd == -1) idEnd = getResponse.getBody().indexOf("}", idStart);
            String scheduleId = getResponse.getBody().substring(idStart, idEnd).trim();
            
            String updateUrl = "http://localhost:" + port + "/api/v1/schedules/" + scheduleId;
            String updateBody = """
                {
                    "startTime": "19:00:00",
                    "endTime": "20:00:00",
                    "isActive": false,
                    "idTypeHour": 1,
                    "idAcademicSpace": 1,
                    "idWeekDay": 1
                }
                """;
            
            ResponseEntity<String> updateResponse = restTemplate.exchange(updateUrl, HttpMethod.PUT, new HttpEntity<>(updateBody, headers), String.class);
            
            System.out.println("=== test06_Schedule_Update ===");
            System.out.println("Status: " + updateResponse.getStatusCode());
            System.out.println("Body: " + updateResponse.getBody());
            
            assertTrue(updateResponse.getStatusCode().is2xxSuccessful());
        }
    }

    @Test
    public void test07_Schedule_Delete() {
        String token = getToken();
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        
        // Obtener todos los schedules
        String getUrl = "http://localhost:" + port + "/api/v1/schedules";
        ResponseEntity<String> getResponse = restTemplate.exchange(getUrl, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        if (getResponse.getBody() != null && getResponse.getBody().contains("idSchedule")) {
            int idStart = getResponse.getBody().indexOf("\"idSchedule\":") + 12;
            int idEnd = getResponse.getBody().indexOf(",", idStart);
            if (idEnd == -1) idEnd = getResponse.getBody().indexOf("}", idStart);
            String scheduleId = getResponse.getBody().substring(idStart, idEnd).trim();
            
            String deleteUrl = "http://localhost:" + port + "/api/v1/schedules/" + scheduleId;
            ResponseEntity<String> deleteResponse = restTemplate.exchange(deleteUrl, HttpMethod.DELETE, new HttpEntity<>(headers), String.class);
            
            System.out.println("=== test07_Schedule_Delete ===");
            System.out.println("Status: " + deleteResponse.getStatusCode());
            
            assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatusCode());
        }
    }

    // ========== ENVIRONMENT TESTS ==========

    @Test
    public void test08_Building_GetAll() {
        String token = getToken();
        
        String url = "http://localhost:" + port + "/v1/api/building";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        System.out.println("=== test08_Building_GetAll ===");
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody());
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("idBuilding"));
    }

    @Test
    public void test09_Floor_GetAll() {
        String token = getToken();
        
        String url = "http://localhost:" + port + "/v1/api/floor";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        System.out.println("=== test09_Floor_GetAll ===");
        System.out.println("Status: " + response.getStatusCode());
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void test10_AcademicSpace_GetAll() {
        String token = getToken();
        
        String url = "http://localhost:" + port + "/v1/api/academic-space";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        System.out.println("=== test10_AcademicSpace_GetAll ===");
        System.out.println("Status: " + response.getStatusCode());
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void test11_State_GetAll() {
        String token = getToken();
        
        String url = "http://localhost:" + port + "/v1/api/state";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        System.out.println("=== test11_State_GetAll ===");
        System.out.println("Status: " + response.getStatusCode());
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ========== COURSE TESTS ==========

    @Test
    public void test12_Course_GetAll() {
        String token = getToken();
        
        String url = "http://localhost:" + port + "/api/v1/courses";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        System.out.println("=== test12_Course_GetAll ===");
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody());
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ========== TEACHER TESTS ==========

    @Test
    public void test13_Teacher_GetAll() {
        String token = getToken();
        
        String url = "http://localhost:" + port + "/api/v1/teachers";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        System.out.println("=== test13_Teacher_GetAll ===");
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body (first 200 chars): " + (response.getBody() != null ? response.getBody().substring(0, Math.min(200, response.getBody().length())) : "null"));
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ========== GROUP TESTS ==========

    @Test
    public void test14_Group_GetAll() {
        String token = getToken();
        
        String url = "http://localhost:" + port + "/group/v1/api";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), String.class);
        
        System.out.println("=== test14_Group_GetAll ===");
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body (first 200 chars): " + (response.getBody() != null ? response.getBody().substring(0, Math.min(200, response.getBody().length())) : "null"));
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ========== HELPER METHODS ==========

    private String getToken() {
        if (token != null) return token;
        
        String loginUrl = "http://localhost:" + port + "/api/auth/login";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String loginBody = "{\"username\":\"admin\",\"password\":\"admin123\"}";
        
        ResponseEntity<String> response = restTemplate.postForEntity(loginUrl, new HttpEntity<>(loginBody, headers), String.class);
        
        return extractToken(response.getBody());
    }
    
    private String extractToken(String body) {
        if (body == null) return null;
        int tokenStart = body.indexOf("\"access_token\":\"") + 17;
        int tokenEnd = body.indexOf("\"", tokenStart);
        return body.substring(tokenStart, tokenEnd);
    }
}