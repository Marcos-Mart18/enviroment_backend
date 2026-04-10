package pe.edu.upeu.gestionambientes.modules.schedule.application.service.orchestrator;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.CoursePersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.GroupPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.application.ports.output.TeacherPersistencePort;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Group;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.TeacherEntity;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository.TeacherRepository;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.CourseAssignmentEntity;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository.CourseAssignmentJpaRepository;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Service for importing academic load from Excel files.
 * Maps Excel columns to domain models and creates CourseAssignment records.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class AcademicLoadImporterService {

    private final TeacherPersistencePort teacherPort;
    private final TeacherRepository teacherRepository;
    private final CoursePersistencePort coursePort;
    private final GroupPersistencePort groupPort;
    private final CourseAssignmentJpaRepository courseAssignmentRepo;

    // Excel column headers (Spanish)
    private static final String HEADER_FACULTAD = "FACULTAD";
    private static final String HEADER_ESCUELA = "ESCUELA";
    private static final String HEADER_NOMBRE_CURSO = "NOMBRE CURSO";
    private static final String HEADER_MODO = "MODO";
    private static final String HEADER_CICLO = "CICLO";
    private static final String HEADER_GRUPO = "GRUPO";
    private static final String HEADER_PLAN = "PLAN";
    private static final String HEADER_CREDITO = "CREDITO";
    private static final String HEADER_HT = "HT";
    private static final String HEADER_HP = "HP";
    private static final String HEADER_TOTAL_HORAS = "TOTAL HORAS";
    private static final String HEADER_DOCENTE = "DOCENTE";
    private static final String HEADER_AFORO = "AFORO POR CURSO Y GRUPO";
    private static final String HEADER_AMBIENTE = "AMBIENTE ESPECIALIZADO";

    /**
     * Import academic load from an Excel file.
     *
     * @param inputStream Excel file input stream
     * @param idProfessionalSchool Professional school ID for context
     * @return ImportResult with statistics
     */
    public ImportResult importAcademicLoad(InputStream inputStream, Long idProfessionalSchool) {
        ImportResult result = new ImportResult();

        try (Workbook workbook = WorkbookFactory.create(inputStream)) {
            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0);

            if (headerRow == null) {
                result.errors.add("No header row found in Excel file");
                return result;
            }

            // Map column indices
            Map<String, Integer> columnMap = mapColumns(headerRow);
            if (columnMap.isEmpty()) {
                result.errors.add("Unable to identify Excel columns");
                return result;
            }

            // Process data rows (skip header at row 0)
            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null || isEmptyRow(row)) {
                    continue;
                }

                try {
                    processRow(row, columnMap, result);
                    result.imported++;
                } catch (Exception e) {
                    result.skipped++;
                    result.errors.add("Row " + (rowIndex + 1) + ": " + e.getMessage());
                    log.warn("Error processing row {}: {}", rowIndex + 1, e.getMessage());
                }
            }

        } catch (Exception e) {
            log.error("Error reading Excel file", e);
            result.errors.add("Error reading Excel file: " + e.getMessage());
        }

        log.info("Import completed: {} imported, {} skipped, {} errors",
                result.imported, result.skipped, result.errors.size());
        return result;
    }

    /**
     * Map Excel column headers to their indices.
     */
    private Map<String, Integer> mapColumns(Row headerRow) {
        Map<String, Integer> columnMap = new HashMap<>();

        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            String header = headerRow.getCell(i).getStringCellValue().trim().toUpperCase();
            columnMap.put(header, i);
        }

        return columnMap;
    }

    /**
     * Check if a row is empty.
     */
    private boolean isEmptyRow(Row row) {
        for (int i = 0; i < row.getLastCellNum(); i++) {
            if (row.getCell(i) != null && !row.getCell(i).getStringCellValue().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Process a single row and create CourseAssignment.
     */
    private void processRow(Row row, Map<String, Integer> columnMap, ImportResult result) {
        // Extract values
        String facultad = getCellValue(row, columnMap, HEADER_FACULTAD);
        String escuela = getCellValue(row, columnMap, HEADER_ESCUELA);
        String nombreCurso = getCellValue(row, columnMap, HEADER_NOMBRE_CURSO);
        String modo = getCellValue(row, columnMap, HEADER_MODO);
        String ciclo = getCellValue(row, columnMap, HEADER_CICLO);
        String grupo = getCellValue(row, columnMap, HEADER_GRUPO);
        String plan = getCellValue(row, columnMap, HEADER_PLAN);
        String credito = getCellValue(row, columnMap, HEADER_CREDITO);
        String ht = getCellValue(row, columnMap, HEADER_HT);
        String hp = getCellValue(row, columnMap, HEADER_HP);
        String totalHoras = getCellValue(row, columnMap, HEADER_TOTAL_HORAS);
        String docente = getCellValue(row, columnMap, HEADER_DOCENTE);
        String aforo = getCellValue(row, columnMap, HEADER_AFORO);
        String ambiente = getCellValue(row, columnMap, HEADER_AMBIENTE);

        // Validate required fields
        if (nombreCurso == null || nombreCurso.isEmpty()) {
            throw new IllegalArgumentException("NOMBRE CURSO is required");
        }
        if (docente == null || docente.isEmpty()) {
            throw new IllegalArgumentException("DOCENTE is required");
        }

        // Resolve or create teacher
        Teacher teacher = resolveTeacher(docente);

        // Resolve or create course
        Course course = resolveCourse(nombreCurso, modo, ht, hp, totalHoras, credito, plan);

        // Resolve or create group
        Group group = resolveGroup(grupo, aforo);

        // Create CourseAssignment
        CourseAssignmentEntity assignment = CourseAssignmentEntity.builder()
                .idTeacher(teacher.getIdTeacher())
                .idGroup(group.getIdGroup())
                .idCourse(course.getIdCourse())
                .totalHours(parseInteger(totalHoras, 0))
                .assignedHours(0)
                .isSplittable(false)
                .priority(1)
                .isAssigned(false)
                .isActive(true)
                .createdAt(LocalDateTime.now())
                .build();

        courseAssignmentRepo.save(assignment);
    }

    /**
     * Resolve teacher by full name using ILIKE. Creates a new teacher if not found.
     */
    private Teacher resolveTeacher(String fullName) {
        // Search by full name using ILIKE
        List<TeacherEntity> found = teacherRepository.findByFullNameContainingIgnoreCase(fullName);

        if (!found.isEmpty()) {
            // Return first match
            TeacherEntity entity = found.get(0);
            return new Teacher(entity.getIdTeacher(), entity.getName(), entity.getLastName(), entity.getEmail());
        }

        // Create new teacher if not found
        // Split name: assume last word is last_name, rest is name
        String[] parts = fullName.trim().split("\\s+");
        String name = parts.length > 1 ? String.join(" ", Arrays.copyOf(parts, parts.length - 1)) : fullName;
        String lastName = parts.length > 1 ? parts[parts.length - 1] : "";

        Teacher newTeacher = new Teacher();
        newTeacher.setName(name);
        newTeacher.setLastName(lastName);
        newTeacher.setEmail(generatePlaceholderEmail(name, lastName));
        newTeacher.setIsActive(true);

        return teacherPort.save(newTeacher);
    }

    /**
     * Generate a placeholder email for new teachers.
     */
    private String generatePlaceholderEmail(String name, String lastName) {
        String combined = (name + lastName).replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return combined + "_" + System.currentTimeMillis() + "@placeholder.local";
    }

    /**
     * Resolve course by name. Creates a new course if not found.
     */
    private Course resolveCourse(String nombre, String modo, String ht, String hp,
                                 String totalHoras, String credito, String plan) {
        // Search by name (exact match first, then partial)
        Optional<Course> found = coursePort.findAll().stream()
                .filter(c -> c.getName().equalsIgnoreCase(nombre))
                .findFirst();

        if (found.isPresent()) {
            return found.get();
        }

        // Create new course
        Course newCourse = new Course();
        newCourse.setName(nombre);
        newCourse.setCode(generateCourseCode(nombre));
        newCourse.setCredits(parseInteger(credito, 0));
        newCourse.setTheoreticalHours(parseInteger(ht, 0));
        newCourse.setPracticalHours(parseInteger(hp, 0));
        newCourse.setTotalHours(parseInteger(totalHoras, 0));

        if (modo != null && !modo.isEmpty()) {
            try {
                newCourse.setModality(Course.CourseModality.valueOf(modo.toUpperCase()));
            } catch (IllegalArgumentException e) {
                newCourse.setModality(Course.CourseModality.PRESENCIAL);
            }
        }

        return coursePort.save(newCourse);
    }

    /**
     * Generate a course code from the course name.
     */
    private String generateCourseCode(String name) {
        // Simple approach: use initials + hash
        String[] words = name.split("\\s+");
        StringBuilder code = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                code.append(word.charAt(0));
            }
        }
        return (code.toString() + System.nanoTime()).toUpperCase().substring(0, Math.min(20, code.length() + 10));
    }

    /**
     * Resolve group by number. Creates a new group if not found.
     */
    private Group resolveGroup(String groupNumber, String aforo) {
        // Search by group number
        Optional<Group> found = groupPort.findAll().stream()
                .filter(g -> g.getGroupNumber().equals(groupNumber))
                .findFirst();

        if (found.isPresent()) {
            Group group = found.get();
            // Update capacity if provided and different
            if (aforo != null && !aforo.isEmpty()) {
                int newCapacity = parseInteger(aforo, 0);
                if (group.getCapacity() != newCapacity) {
                    group.setCapacity(newCapacity);
                    return groupPort.save(group);
                }
            }
            return group;
        }

        // Create new group
        Group newGroup = new Group();
        newGroup.setGroupNumber(groupNumber != null ? groupNumber : "GROUP_" + System.currentTimeMillis());
        newGroup.setCapacity(parseInteger(aforo, 30));

        return groupPort.save(newGroup);
    }

    /**
     * Get cell value from row by column name.
     */
    private String getCellValue(Row row, Map<String, Integer> columnMap, String columnName) {
        Integer colIndex = columnMap.get(columnName);
        if (colIndex == null || colIndex >= row.getLastCellNum()) {
            return null;
        }

        try {
            return row.getCell(colIndex).getStringCellValue().trim();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Parse string to integer with default value.
     */
    private Integer parseInteger(String value, Integer defaultValue) {
        if (value == null || value.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * Import result DTO.
     */
    public static class ImportResult {
        public int imported = 0;
        public int skipped = 0;
        public List<String> errors = new ArrayList<>();
    }
}
