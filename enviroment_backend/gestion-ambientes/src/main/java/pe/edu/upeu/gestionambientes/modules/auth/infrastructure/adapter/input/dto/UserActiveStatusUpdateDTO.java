package pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.input.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserActiveStatusUpdateDTO {

    @NotNull
    private Boolean isActive;
}
