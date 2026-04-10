package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import pe.edu.upeu.gestionambientes.modules.schedule.application.service.orchestrator.AcademicLoadImporterService;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.import_schedule.ImportResultDTO;

/**
 * REST Controller for academic load import operations.
 *
 * Exposes:
 * - POST /api/v1/schedule/import - Import academic load from Excel file
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/schedule")
@RequiredArgsConstructor
public class ImportScheduleController {

    private final AcademicLoadImporterService importService;

    /**
     * Import academic load from an Excel file.
     *
     * @param file The Excel file (multipart/form-data)
     * @param idProfessionalSchool The professional school ID for context
     * @return ImportResultDTO with import statistics
     */
    @PostMapping("/import")
    public ResponseEntity<ImportResultDTO> importAcademicLoad(
            @RequestParam("file") MultipartFile file,
            @RequestParam("idProfessionalSchool") Long idProfessionalSchool) {

        log.info("Received import request for school: {}, file: {}", idProfessionalSchool, file.getOriginalFilename());

        if (file.isEmpty()) {
            log.warn("Empty file provided");
            return ResponseEntity.badRequest()
                    .body(ImportResultDTO.builder()
                            .success(false)
                            .message("File is empty")
                            .build());
        }

        try {
            AcademicLoadImporterService.ImportResult result = importService.importAcademicLoad(
                    file.getInputStream(),
                    idProfessionalSchool
            );

            ImportResultDTO response = ImportResultDTO.builder()
                    .success(result.errors.isEmpty())
                    .imported(result.imported)
                    .skipped(result.skipped)
                    .errors(result.errors)
                    .message("Import completed: " + result.imported + " records imported, " +
                             result.skipped + " skipped, " + result.errors.size() + " errors")
                    .build();

            HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.PARTIAL_CONTENT;
            return ResponseEntity.status(status).body(response);

        } catch (Exception e) {
            log.error("Error importing academic load", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ImportResultDTO.builder()
                            .success(false)
                            .message("Error: " + e.getMessage())
                            .build());
        }
    }
}
