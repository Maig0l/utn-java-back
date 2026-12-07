package gg.wellplayed.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gg.wellplayed.backend.dataTransfer.user.UserPatchDTO;
import gg.wellplayed.backend.dataTransfer.user.UserPutDTO;
import gg.wellplayed.backend.dataTransfer.user.UserResponseDTO;
import gg.wellplayed.backend.exception.ForbiddenException;
import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.model.UserRole;
import gg.wellplayed.backend.repository.PlaylistRepository;
import gg.wellplayed.backend.repository.ReviewRepository;
import gg.wellplayed.backend.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	UserRepository userRepo;
	@Autowired
	ReviewRepository reviewRepo;
	@Autowired
	PlaylistRepository playlistRepo;
	@Autowired
	PasswordEncoder passwordEncoder;
	@Autowired
	TagService tagService;

	public User save(User user) {
		return userRepo.save(user);
	}
	
	public Optional<User> findByNick(String nick) {
		return userRepo.findByNick(nick);
	}
	
	public User getOne(Long id) {
		return userRepo.findById(id)
			.orElseThrow(() -> new NotFoundException("User not found"));
	}

	public UserResponseDTO getOwnedProfile(Long id, String requesterNick) {
		User user = getOne(id);
		assertOwnership(user, requesterNick);
		return UserResponseDTO.fromEntity(user);
	}

	public UserResponseDTO putOwnedProfile(Long id, UserPutDTO request, String requesterNick) {
		User user = getOne(id);
		assertOwnership(user, requesterNick);

		user.setNick(request.nick());
		user.setEmail(request.email());
		user.setProfileImg(request.profileImg());
		user.setBiographyText(request.biographyText());
		if (request.password() != null) {
			user.setHashedPassword(passwordEncoder.encode(request.password()));
		}
		if (request.linkedAccounts() != null) {
			user.setLinkedAccounts(request.linkedAccounts());
		}
		if (request.likedTags() != null) {
			user.setLikedTags(request.likedTags().stream()
				.map(tagId -> tagService.getOne(tagId))
				.collect(java.util.stream.Collectors.toList()));
		}

		return UserResponseDTO.fromEntity(userRepo.save(user));
	}

	public UserResponseDTO patchOwnedProfile(Long id, UserPatchDTO request, String requesterNick) {
		User user = getOne(id);
		assertOwnership(user, requesterNick);

		if (request.nick() != null) {
			user.setNick(request.nick());
		}
		if (request.email() != null) {
			user.setEmail(request.email());
		}
		if (request.profileImg() != null) {
			user.setProfileImg(request.profileImg());
		}
		if (request.biographyText() != null) {
			user.setBiographyText(request.biographyText());
		}
		if (request.password() != null) {
			user.setHashedPassword(passwordEncoder.encode(request.password()));
		}
		if (request.linkedAccounts() != null) {
			user.setLinkedAccounts(request.linkedAccounts());
		}
		if (request.likedTags() != null) {
			user.setLikedTags(request.likedTags().stream()
				.map(tagId -> tagService.getOne(tagId))
				.collect(java.util.stream.Collectors.toList()));
		}

		return UserResponseDTO.fromEntity(userRepo.save(user));
	}

	/* Gestión de usuarios por un ADMIN (el permiso se exige en SecurityConfig) */

	@Transactional(readOnly = true)
	public List<UserResponseDTO> findAll() {
		return userRepo.findAll().stream().map(UserResponseDTO::fromEntity).toList();
	}

	public UserResponseDTO changeRole(Long id, UserRole role, String requesterNick) {
		User user = getOne(id);
		// Un admin no puede cambiarse el rol a sí mismo: así el sistema nunca se queda sin administrador
		assertNotSelf(user, requesterNick, "You cannot change your own role");

		user.setRole(role);
		return UserResponseDTO.fromEntity(userRepo.save(user));
	}

	// Es una sola transacción: si algo falla no queda el usuario a medio borrar
	@Transactional
	public UserResponseDTO delete(Long id, String requesterNick) {
		User user = getOne(id);
		assertNotSelf(user, requesterNick, "You cannot delete your own user");

		return deleteWithContent(user);
	}

	/* Baja de la propia cuenta (cualquier usuario logueado) */

	@Transactional
	public UserResponseDTO deleteOwnAccount(String requesterNick) {
		User user = findByNick(requesterNick)
			.orElseThrow(() -> new NotFoundException("User not found"));
		// Un admin no puede borrarse: así el sistema nunca se queda sin administrador
		if (user.getRole() == UserRole.ADMIN) {
			throw new ForbiddenException("An admin cannot delete their own account");
		}

		return deleteWithContent(user);
	}

	private UserResponseDTO deleteWithContent(User user) {
		// Las reseñas y playlists apuntan al usuario (FK), así que se borran primero
		UserResponseDTO deleted = UserResponseDTO.fromEntity(user);
		reviewRepo.deleteAll(reviewRepo.findByAuthor_Nick(user.getNick()));
		playlistRepo.deleteAll(playlistRepo.findByAuthor_Id(user.getId()));
		userRepo.delete(user);
		// Se devuelve el usuario borrado, igual que en reseñas y playlists
		return deleted;
	}

	private void assertNotSelf(User targetUser, String requesterNick, String message) {
		if (targetUser.getNick().equals(requesterNick)) {
			throw new ForbiddenException(message);
		}
	}

	private void assertOwnership(User targetUser, String requesterNick) {
		if (!targetUser.getNick().equals(requesterNick)) {
			throw new AccessDeniedException("You can only modify your own user");
		}
	}
}
