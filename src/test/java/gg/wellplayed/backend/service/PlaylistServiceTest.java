package gg.wellplayed.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.Playlist;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.repository.PlaylistRepository;

// Test unitario: el repositorio es un mock, no hace falta base de datos
@ExtendWith(MockitoExtension.class)
class PlaylistServiceTest {

	@Mock
	PlaylistRepository playlistRepository;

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
