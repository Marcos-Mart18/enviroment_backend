package pe.edu.upeu.gestionambientes.modules.user.infrastructure.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthUser;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.Role;
import pe.edu.upeu.gestionambientes.modules.auth.domain.port.input.UserManagementUseCase;
import pe.edu.upeu.gestionambientes.modules.user.infrastructure.client.dto.AuthUserActiveStatusUpdateRequestDto;
import pe.edu.upeu.gestionambientes.modules.user.infrastructure.client.dto.AuthUserResponseDto;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AuthUserClient {

    private final UserManagementUseCase userManagementUseCase;

    public AuthUserResponseDto getUserByProfileId(Long profileId) {
        AuthUser user = userManagementUseCase.getUserByProfileId(profileId);
        return toDto(user);
    }

    public AuthUserResponseDto updateUserActiveStatusByProfileId(
            Long profileId,
            AuthUserActiveStatusUpdateRequestDto request) {
        AuthUser user = userManagementUseCase.updateUserActiveStatusByProfileId(profileId, request.getIsActive());
        return toDto(user);
    }

    private AuthUserResponseDto toDto(AuthUser authUser) {
        if (authUser == null) {
            return null;
        }
        return AuthUserResponseDto.builder()
                .id(authUser.getIdAuthUser())
                .username(authUser.getUsername())
                .isActive(authUser.getIsActive())
                .userProfileId(authUser.getIdUserProfile())
                .roles(toRoleDto(authUser.getRoles()))
                .build();
    }

    private Set<AuthUserResponseDto.RoleDto> toRoleDto(Set<Role> roles) {
        if (roles == null) {
            return Set.of();
        }
        return roles.stream()
                .map(role -> AuthUserResponseDto.RoleDto.builder()
                        .id(role.getIdRole())
                        .name(role.getName())
                        .build())
                .collect(Collectors.toSet());
    }
}
