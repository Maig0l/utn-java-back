package gg.wellplayed.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import gg.wellplayed.backend.dataTransfer.playlist.PlaylistCreateDTO;
import gg.wellplayed.backend.model.Playlist;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.service.PlaylistService;

// Test unitario de las reglas de permisos de las playlists: el service es un mock
@ExtendWith(MockitoExtension.class)
class PlaylistControllerTest {

	@Mock
	PlaylistService playlistService;

	@InjectMocks
	PlaylistController controller;

	Authentication luciano;
	Playlist playlistOfMiguel;

	@BeforeEach
	void setUp() {
		luciano = new UsernamePasswordAuthenticationToken("luciano", null, List.of());
		User miguel = User.builder().id(3L).nick("miguel").build();
		playlistOfMiguel = new Playlist();
		playlistOfMiguel.setId(5L);
		playlistOfMiguel.setAuthor(miguel);
	}

	private static void assertStatus(int expected, ResponseEntity<?> response) {
		assertEquals(expected, response.getStatusCode().value());
	}

	@Test
	void cannotCreateAPlaylistInTheNameOfAnotherUser() {
		when(playlistService.resolveOwnerId("luciano")).thenReturn(2L);

		ResponseEntity<?> response = controller.create(new PlaylistCreateDTO("Mia", "d", false, 3L, List.of()), luciano);

		assertStatus(403, response);
		verify(playlistService, never()).createFromDTO(any());
	}

	@Test
	void canCreateAPlaylistForOneself() {
		PlaylistCreateDTO dto = new PlaylistCreateDTO("Mia", "d", false, 2L, List.of());
		when(playlistService.resolveOwnerId("luciano")).thenReturn(2L);
		when(playlistService.createFromDTO(dto)).thenReturn(new Playlist());

		assertStatus(201, controller.create(dto, luciano));
	}

	@Test
	void anonymousCannotCreateAPlaylist() {
		Authentication anonymous = new AnonymousAuthenticationToken("key", "anonymousUser",
			List.of(new SimpleGrantedAuthority("ROLE_ANONYMOUS")));
		PlaylistCreateDTO dto = new PlaylistCreateDTO("Mia", "d", false, 2L, List.of());

		assertStatus(401, controller.create(dto, anonymous));
		assertStatus(401, controller.create(dto, null));
		verify(playlistService, never()).createFromDTO(any());
	}

	@Test
	void onlyTheOwnerCanEditAPlaylist() {
		when(playlistService.getOne(5L)).thenReturn(playlistOfMiguel);

		assertStatus(403, controller.update(5L, null, luciano));
		assertStatus(403, controller.patch(5L, null, luciano));
		verify(playlistService, never()).patch(any(), any());
	}

	@Test
	void onlyTheOwnerCanDeleteAPlaylist() {
		when(playlistService.getOne(5L)).thenReturn(playlistOfMiguel);

		assertStatus(403, controller.delete(5L, luciano));
		verify(playlistService, never()).delete(any());
	}

	@Test
	void theOwnerCanDeleteTheirPlaylist() {
		Authentication miguel = new UsernamePasswordAuthenticationToken("miguel", null, List.of());
		when(playlistService.getOne(5L)).thenReturn(playlistOfMiguel);
		when(playlistService.delete(5L)).thenReturn(playlistOfMiguel);

		assertStatus(200, controller.delete(5L, miguel));
		verify(playlistService).delete(5L);
	}
}
