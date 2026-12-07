package gg.wellplayed.backend.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gg.wellplayed.backend.dataTransfer.playlist.PlaylistCreateDTO;
import gg.wellplayed.backend.dataTransfer.playlist.PlaylistPatchDTO;
import gg.wellplayed.backend.exception.ConflictException;
import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Playlist;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.repository.GameRepository;
import gg.wellplayed.backend.repository.PlaylistRepository;

@Service
public class PlaylistService {
	@Autowired
	PlaylistRepository playlistRepository;
	@Autowired
	GameRepository gameRepository;
	@Autowired
	UserService userService;

	public Playlist savePlaylist(Playlist playlist) {
		return playlistRepository.save(playlist);
	}

	public Playlist createFromDTO(PlaylistCreateDTO dto) {
		User owner = userService.getOne(dto.owner());

		Playlist playlist = new Playlist();
		playlist.setName(dto.name());
		playlist.setDescription(dto.description());
		playlist.setIsPrivate(dto.isPrivate() != null ? dto.isPrivate() : false);
		playlist.setAuthor(owner);
		if (dto.games() != null) {
			playlist.setGames(findGames(dto.games()));
		}

		return playlistRepository.save(playlist);
	}
	
	// Regla de negocio: un juego no puede estar dos veces en la misma playlist
	private List<Game> findGames(List<Long> gameIds) {
		// Un Set no admite repetidos: si queda más chico que la lista, había alguno
		if (new HashSet<>(gameIds).size() < gameIds.size()) {
			throw new ConflictException("A game can only be once in a playlist");
		}
		return gameIds.stream()
			.map(gameId -> gameRepository.findById(gameId)
				.orElseThrow(() -> new NotFoundException("Game not found: " + gameId)))
			.collect(java.util.stream.Collectors.toList());
	}

	// viewerNick: nick de quien hace el pedido, o null si no está logueado
	public List<Playlist> findAll(String viewerNick) {
		return playlistRepository.findAll().stream()
			.filter(p -> isVisibleTo(p, viewerNick))
			.collect(java.util.stream.Collectors.toList());
	}

	public List<Playlist> findByOwner(Long ownerId, String viewerNick) {
		return playlistRepository.findByAuthor_Id(ownerId).stream()
			.filter(p -> isVisibleTo(p, viewerNick))
			.collect(java.util.stream.Collectors.toList());
	}

	public Long resolveOwnerId(String nick) {
		return userService.findByNick(nick).map(User::getId).orElse(null);
	}
	
	public Playlist getOne(Long id) {
		return playlistRepository.findById(id)
			.orElseThrow(() -> new NotFoundException("Playlist not found"));
	}

	public Playlist getVisible(Long id, String viewerNick) {
		Playlist p = getOne(id);
		if (!isVisibleTo(p, viewerNick)) {
			// 404 y no 403: no se revela que la playlist existe
			throw new NotFoundException("Playlist not found");
		}
		return p;
	}

	// Una playlist privada solo la ve su dueño
	private boolean isVisibleTo(Playlist playlist, String viewerNick) {
		if (!Boolean.TRUE.equals(playlist.getIsPrivate())) {
			return true;
		}
		return playlist.getAuthor() != null && playlist.getAuthor().getNick().equals(viewerNick);
	}
	
	public Playlist update(Long id, Playlist newPlaylist) {
		Playlist p = getOne(id);
		p.setName(newPlaylist.getName());
		p.setDescription(newPlaylist.getDescription());
		p.setIsPrivate(newPlaylist.getIsPrivate());
		if (newPlaylist.getGames() != null) {
			p.setGames(newPlaylist.getGames());
		}

		return playlistRepository.save(p);
	}

	public Playlist patch(Long id, PlaylistPatchDTO playlistPatch) {
		Playlist p = getOne(id);

		if (playlistPatch.name() != null) {
			p.setName(playlistPatch.name());
		}
		if (playlistPatch.description() != null) {
			p.setDescription(playlistPatch.description());
		}
		if (playlistPatch.isPrivate() != null) {
			p.setIsPrivate(playlistPatch.isPrivate());
		}

		if (playlistPatch.games() != null) {
			p.setGames(findGames(playlistPatch.games()));
		}

		return playlistRepository.save(p);
	}

	public Playlist delete(Long id) {
		Playlist p = getOne(id);
		Playlist ret = new Playlist();
		ret.setId(p.getId());
		ret.setName(p.getName());
		ret.setDescription(p.getDescription());
		ret.setIsPrivate(p.getIsPrivate());
		// Copia de la lista: games es lazy y después del delete ya no se puede leer al armar el JSON
		ret.setGames(new ArrayList<>(p.getGames()));
		ret.setAuthor(p.getAuthor());
		playlistRepository.delete(p);
		return ret;
	}

}
