package pe.edu.upeu.gestionambientes.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Test controller MINIMAL que no usa ninguna dependencia del proyecto.
 * Solo devuelve un string hardcodeado.
 * 
 * Si este funciona, el problema está en la inyección de CourseRestAdapter.
 * Si no funciona, el problema está en otro lugar (seguridad, component scan, etc.)
 */
@RestController
public class MinimalTestController {

    @GetMapping("/minimal-test")
    public String test() {
        return "MINIMAL TEST WORKS!";
    }
}
