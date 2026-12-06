package gg.wellplayed.backend.dataTransfer.user;

import gg.wellplayed.backend.model.UserRole;
import jakarta.validation.constraints.NotNull;

// Body de PATCH /users/{id}/role: {"role": "ADMIN"} o {"role": "USER"}
public record UserRoleDTO(
	@NotNull UserRole role
) {
}
