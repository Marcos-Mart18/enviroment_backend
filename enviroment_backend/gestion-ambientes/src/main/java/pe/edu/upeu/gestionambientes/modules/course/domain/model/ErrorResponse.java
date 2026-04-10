package pe.edu.upeu.gestionambientes.modules.course.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponse {
    private final String code;
    private final String message;
    private final List<String> details;
    private final LocalDateTime timestamp;

    public ErrorResponse(String code, String message, List<String> details, LocalDateTime timestamp) {
        this.code = code;
        this.message = message;
        this.details = details;
        this.timestamp = timestamp;
    }

    @JsonProperty("codigo")
    public String getCode() {
        return code;
    }

    @JsonProperty("mensaje")
    public String getMessage() {
        return message;
    }

    @JsonProperty("detalles")
    public List<String> getDetails() {
        return details;
    }

    @JsonProperty("fechaHora")
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
