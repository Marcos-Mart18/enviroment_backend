package pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.input.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthUser;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.input.UserManagementUseCase;
import pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.input.dto.UserActiveStatusUpdateDTO;
import pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.input.dto.UserResponseDTO;
import pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.input.mapper.UserMapper;

@Slf4j
@RestController
@RequestMapping("/internal/auth/users")
@RequiredArgsConstructor
public class InternalUserController {

    private final UserManagementUseCase userManagementUseCase;
    private final UserMapper userMapper;

    @PutMapping("/by-profile/{profileId}/active-status")
    public ResponseEntity<UserResponseDTO> updateUserActiveStatusByProfileId(
            @PathVariable Long profileId,
            @Valid @RequestBody UserActiveStatusUpdateDTO request) {
        log.info("PUT /internal/auth/users/by-profile/{}/active-status", profileId);

        AuthUser updatedUser = userManagementUseCase.updateUserActiveStatusByProfileId(profileId, request.getIsActive());
        UserResponseDTO response = userMapper.toResponseDTO(updatedUser);

        return ResponseEntity.ok(response);
    }
}
