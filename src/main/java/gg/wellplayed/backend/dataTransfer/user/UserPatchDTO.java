package gg.wellplayed.backend.dataTransfer.user;

import java.util.List;

import gg.wellplayed.backend.dataTransfer.auth.StrongPassword;

public record UserPatchDTO(
	String nick,
	String email,
	// Si viene, tiene que cumplir la misma regla que en el registro
	@StrongPassword String password,
	String profileImg,
	String biographyText,
	List<String> linkedAccounts,
	List<Long> likedTags
) {
}
