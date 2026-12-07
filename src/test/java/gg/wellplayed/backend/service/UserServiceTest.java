package gg.wellplayed.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import gg.wellplayed.backend.dataTransfer.user.UserResponseDTO;
import gg.wellplayed.backend.exception.ForbiddenException;
import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.Playlist;
import gg.wellplayed.backend.model.Review;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.model.UserRole;
import gg.wellplayed.backend.repository.PlaylistRepository;
import gg.wellplayed.backend.repository.ReviewRepository;
import gg.wellplayed.backend.repository.UserRepository;

// Test unitario: los repositorios son mocks, no hace falta base de datos
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

	@Mock
	UserRepository userRepo;
	@Mock
	ReviewRepository reviewRepo;
	@Mock
	PlaylistRepository playlistRepo;

	@InjectMocks
	UserService userService;

	User target;

	@BeforeEach
	void setUp() {
		target = User.builder().id(2L).nick("luciano").role(UserRole.USER).build();
	}

	@Test
	void findAllReturnsEveryUser() {
		User admin = User.builder().id(1L).nick("admin").role(UserRole.ADMIN).build();
		when(userRepo.findAll()).thenReturn(List.of(admin, target));

		List<UserResponseDTO> users = userService.findAll();

		assertEquals(2, users.size());
		assertEquals("ADMIN", users.get(0).role());
	}

	@Test
	void changeRoleUpdatesAndSavesTheUser() {
		when(userRepo.findById(2L)).thenReturn(Optional.of(target));
		when(userRepo.save(target)).thenReturn(target);

		UserResponseDTO result = userService.changeRole(2L, UserRole.ADMIN, "admin");

		assertEquals("ADMIN", result.role());
		verify(userRepo).save(target);
	}

	@Test
	void adminCannotChangeOwnRole() {
		when(userRepo.findById(2L)).thenReturn(Optional.of(target));

		assertThrows(ForbiddenException.class, () -> userService.changeRole(2L, UserRole.USER, "luciano"));
		verify(userRepo, never()).save(any());
	}

	@Test
	void changeRoleOfMissingUserThrowsNotFound() {
		when(userRepo.findById(9L)).thenReturn(Optional.empty());

		assertThrows(NotFoundException.class, () -> userService.changeRole(9L, UserRole.ADMIN, "admin"));
	}

	@Test
	void deleteRemovesReviewsAndPlaylistsBeforeTheUser() {
		List<Review> reviews = List.of(new Review());
		List<Playlist> playlists = List.of(new Playlist());
		when(userRepo.findById(2L)).thenReturn(Optional.of(target));
		when(reviewRepo.findByAuthor_Nick("luciano")).thenReturn(reviews);
		when(playlistRepo.findByAuthor_Id(2L)).thenReturn(playlists);

		UserResponseDTO deleted = userService.delete(2L, "admin");

		assertEquals("luciano", deleted.nick());
		// Primero lo que apunta al usuario y al final el usuario (si no, la base rechaza el borrado)
		InOrder order = inOrder(reviewRepo, playlistRepo, userRepo);
		order.verify(reviewRepo).deleteAll(reviews);
		order.verify(playlistRepo).deleteAll(playlists);
		order.verify(userRepo).delete(target);
	}

	@Test
	void adminCannotDeleteOwnUser() {
		when(userRepo.findById(2L)).thenReturn(Optional.of(target));

		assertThrows(ForbiddenException.class, () -> userService.delete(2L, "luciano"));
		verify(userRepo, never()).delete(any());
		verify(reviewRepo, never()).deleteAll(any());
	}

	@Test
	void userDeletesOwnAccountWithReviewsAndPlaylists() {
		List<Review> reviews = List.of(new Review());
		List<Playlist> playlists = List.of(new Playlist());
		when(userRepo.findByNick("luciano")).thenReturn(Optional.of(target));
		when(reviewRepo.findByAuthor_Nick("luciano")).thenReturn(reviews);
		when(playlistRepo.findByAuthor_Id(2L)).thenReturn(playlists);

		userService.deleteOwnAccount("luciano");

		InOrder order = inOrder(reviewRepo, playlistRepo, userRepo);
		order.verify(reviewRepo).deleteAll(reviews);
		order.verify(playlistRepo).deleteAll(playlists);
		order.verify(userRepo).delete(target);
	}

	@Test
	void adminCannotDeleteOwnAccount() {
		target.setRole(UserRole.ADMIN);
		when(userRepo.findByNick("luciano")).thenReturn(Optional.of(target));

		assertThrows(ForbiddenException.class, () -> userService.deleteOwnAccount("luciano"));
		verify(userRepo, never()).delete(any());
		verify(reviewRepo, never()).deleteAll(any());
	}

	@Test
	void deleteOfMissingUserThrowsNotFound() {
		when(userRepo.findById(9L)).thenReturn(Optional.empty());

		assertThrows(NotFoundException.class, () -> userService.delete(9L, "admin"));
		verify(userRepo, never()).delete(any());
	}
}
