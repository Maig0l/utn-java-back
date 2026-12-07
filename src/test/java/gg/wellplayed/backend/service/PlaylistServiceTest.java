package gg.wellplayed.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import gg.wellplayed.backend.dataTransfer.playlist.PlaylistCreateDTO;
import gg.wellplayed.backend.dataTransfer.playlist.PlaylistPatchDTO;
import gg.wellplayed.backend.exception.ConflictException;
import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Playlist;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.repository.GameRepository;
import gg.wellplayed.backend.repository.PlaylistRepository;

// Test unitario: el repositorio es un mock, no hace falta base de datos
@ExtendWith(MockitoExtension.class)
class PlaylistServiceTest {

	@Mock
	PlaylistRepository playlistRepository;

	@Mock
	GameRepository gameRepository;

	@Mock
	UserService userService;

	@InjectMocks
	PlaylistService playlistService;

	Playlist publicOfAna;
	Playlist privateOfAna;
	Playlist privateOfBeto;

	@BeforeEach
	void setUp() {
		publicOfAna = playlist(1L, "ana", false);
		privateOfAna = playlist(2L, "ana", true);
		privateOfBeto = playlist(3L, "beto", true);
	}

	@Test
	void anonymousSeesOnlyPublicPlaylists() {
		when(playlistRepository.findAll()).thenReturn(List.of(publicOfAna, privateOfAna, privateOfBeto));

		assertEquals(List.of(publicOfAna), playlistService.findAll(null));
	}

	@Test
	void ownerAlsoSeesOwnPrivatePlaylists() {
		when(playlistRepository.findAll()).thenReturn(List.of(publicOfAna, privateOfAna, privateOfBeto));

		assertEquals(List.of(publicOfAna, privateOfAna), playlistService.findAll("ana"));
	}

	@Test
	void privatePlaylistOfAnotherUserIsNotFound() {
		when(playlistRepository.findById(3L)).thenReturn(Optional.of(privateOfBeto));

		assertThrows(NotFoundException.class, () -> playlistService.getVisible(3L, "ana"));
	}

	@Test
	void ownerGetsOwnPrivatePlaylist() {
		when(playlistRepository.findById(2L)).thenReturn(Optional.of(privateOfAna));

		assertSame(privateOfAna, playlistService.getVisible(2L, "ana"));
	}

	@Test
	void cannotCreatePlaylistWithARepeatedGame() {
		PlaylistCreateDTO dto = new PlaylistCreateDTO("Favoritos", null, false, 1L, List.of(7L, 7L));

		assertThrows(ConflictException.class, () -> playlistService.createFromDTO(dto));
		verify(playlistRepository, never()).save(any());
	}

	@Test
	void cannotRepeatAGameWhenEditingAPlaylist() {
		when(playlistRepository.findById(1L)).thenReturn(Optional.of(publicOfAna));
		PlaylistPatchDTO patch = new PlaylistPatchDTO(null, null, null, List.of(7L, 8L, 7L));

		assertThrows(ConflictException.class, () -> playlistService.patch(1L, patch));
		verify(playlistRepository, never()).save(any());
	}

	@Test
	void savesPlaylistWithDifferentGames() {
		Game hades = new Game();
		Game celeste = new Game();
		when(gameRepository.findById(7L)).thenReturn(Optional.of(hades));
		when(gameRepository.findById(8L)).thenReturn(Optional.of(celeste));
		when(playlistRepository.save(any(Playlist.class))).thenAnswer(call -> call.getArgument(0));
		PlaylistCreateDTO dto = new PlaylistCreateDTO("Favoritos", null, false, 1L, List.of(7L, 8L));

		assertEquals(2, playlistService.createFromDTO(dto).getGames().size());
	}

	@Test
	void addingAGameThatDoesNotExistIsNotFound() {
		when(gameRepository.findById(99L)).thenReturn(Optional.empty());
		PlaylistCreateDTO dto = new PlaylistCreateDTO("Favoritos", null, false, 1L, List.of(99L));

		assertThrows(NotFoundException.class, () -> playlistService.createFromDTO(dto));
	}

	private Playlist playlist(Long id, String authorNick, boolean isPrivate) {
		User author = new User();
		author.setNick(authorNick);
		Playlist p = new Playlist();
		p.setId(id);
		p.setAuthor(author);
		p.setIsPrivate(isPrivate);
		return p;
	}
}
