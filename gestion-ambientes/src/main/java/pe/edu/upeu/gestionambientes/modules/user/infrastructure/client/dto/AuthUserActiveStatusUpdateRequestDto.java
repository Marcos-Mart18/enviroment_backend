package pe.edu.upeu.gestionambientes.modules.user.infrastructure.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthUserActiveStatusUpdateRequestDto {

    private Boolean isActive;
}
