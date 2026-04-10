package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pe.edu.upeu.gestionambientes.modules.course.domain.exception.*;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.ErrorResponse;
import pe.edu.upeu.gestionambientes.modules.course.utils.ErrorCatalog;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static pe.edu.upeu.gestionambientes.modules.course.utils.ErrorCatalog.*;

@RestControllerAdvice
public class GlobalControllerAdvice {

    private static final Logger log = LoggerFactory.getLogger(GlobalControllerAdvice.class);

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler({
            CourseNotFoundException.class,
            GroupNotFoundException.class,
            TeacherNotFoundException.class,
            CourseAssignmentNotFoundException.class
    })
    public ErrorResponse handleNotFoundException(RuntimeException exception) {
        ErrorCatalog catalog = resolveCatalog(exception);
        return buildResponse(catalog, null);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        BindingResult result = exception.getBindingResult();
        List<String> details = result.getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .collect(Collectors.toList());
        return buildResponse(INVALID_REQUEST, details);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(IllegalArgumentException.class)
    public ErrorResponse handleBadRequest(RuntimeException exception) {
        return buildResponse(INVALID_REQUEST, Collections.singletonList(exception.getMessage()));
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ErrorResponse handleConflict(DataIntegrityViolationException exception) {
        return buildResponse(RESOURCE_CONFLICT,
                Collections.singletonList("Verifique que no exista un registro duplicado o una restricción única incumplida."));
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ErrorResponse handleGenericException(Exception exception) {
        log.error("Error en Course endpoint: ", exception);
        return buildResponse(GENERIC_ERROR,
                Collections.singletonList("Revise el log del servidor para obtener más detalle del error."));
    }

    private ErrorResponse buildResponse(ErrorCatalog catalog, List<String> details) {
        return new ErrorResponse(
                catalog.getCode(),
                catalog.getMessage(),
                details,
                LocalDateTime.now());
    }

    private ErrorCatalog resolveCatalog(RuntimeException exception) {
        if (exception instanceof GroupNotFoundException) {
            return GROUP_NOT_FOUND;
        }
        if (exception instanceof TeacherNotFoundException) {
            return TEACHER_NOT_FOUND;
        }
        if (exception instanceof CourseAssignmentNotFoundException) {
            return COURSE_ASSIGNMENT_NOT_FOUND;
        }
        return COURSE_NOT_FOUND;
    }
}
