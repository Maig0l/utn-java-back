package gg.wellplayed.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import gg.wellplayed.backend.dataTransfer.api.ApiResponse;
import gg.wellplayed.backend.dataTransfer.playlist.PlaylistCreateDTO;
import gg.wellplayed.backend.dataTransfer.playlist.PlaylistPatchDTO;
import gg.wellplayed.backend.model.Playlist;
import gg.wellplayed.backend.service.PlaylistService;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {
	@Autowired
	PlaylistService playlistService;

	/*  CRUD operations  */

	@GetMapping
	public ApiResponse listPlaylists(Authentication authentication) {
		List<Playlist> platforms = playlistService.findAll(viewerNick(authentication));
		String msj = String.format("Total = %d playlists", platforms.size());

		return new ApiResponse(msj, platforms);
	}

	@GetMapping("/{id}")
	public ApiResponse getPlaylist(@PathVariable("id") Long id, Authentication authentication) {
		return new ApiResponse(	"Tuki toma playlist",	playlistService.getVisible(id, viewerNick(authentication)));
	}

	@GetMapping("/search")
	public ApiResponse search(@RequestParam("owner") Long owner, Authentication authentication) {
		return new ApiResponse(playlistService.findByOwner(owner, viewerNick(authentication)));
	}

	@PostMapping
	public ApiResponse create(@RequestBody PlaylistCreateDTO playlistReq, Authentication authentication) {
		if (!isAuthenticated(authentication)) {
			return new ApiResponse("Unauthorized", HttpStatus.UNAUTHORIZED);
		}
		if (!isOwner(playlistReq.owner(), authentication)) {
			return new ApiResponse("No podés crear una playlist a nombre de otro usuario", HttpStatus.FORBIDDEN);
		}
		return new ApiResponse("Playlist created successfully",	playlistService.createFromDTO(playlistReq), HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ApiResponse update(@PathVariable("id") Long id, @RequestBody PlaylistPatchDTO playlistReq, Authentication authentication) {
		if (!isAuthenticated(authentication)) {
			return new ApiResponse("Unauthorized", HttpStatus.UNAUTHORIZED);
		}
		if (!isOwner(playlistService.getOne(id), authentication)) {
			return new ApiResponse("Forbidden", HttpStatus.FORBIDDEN);
		}
		return new ApiResponse("Playlist updated", playlistService.patch(id, playlistReq));
	}

	@PatchMapping("/{id}")
	public ApiResponse patch(@PathVariable("id") Long id, @RequestBody PlaylistPatchDTO playlistReq, Authentication authentication) {
		if (!isAuthenticated(authentication)) {
			return new ApiResponse("Unauthorized", HttpStatus.UNAUTHORIZED);
		}
		if (!isOwner(playlistService.getOne(id), authentication)) {
			return new ApiResponse("Forbidden", HttpStatus.FORBIDDEN);
		}
		return new ApiResponse("Playlist updated partially", playlistService.patch(id, playlistReq));
	}

	@DeleteMapping("/{id}")
	public ApiResponse delete (@PathVariable("id") Long id, Authentication authentication) {
		if (!isAuthenticated(authentication)) {
			return new ApiResponse("Unauthorized", HttpStatus.UNAUTHORIZED);
		}
		if (!isOwner(playlistService.getOne(id), authentication)) {
			return new ApiResponse("Forbidden", HttpStatus.FORBIDDEN);
		}
		return new ApiResponse("Deleted Playlist N° "+id.toString(), playlistService.delete(id));
	}

	private boolean isAuthenticated(Authentication authentication) {
		return authentication != null
			&& authentication.isAuthenticated()
			&& !"anonymousUser".equals(authentication.getName());
	}

	// Los GET son públicos: si no hay login, el nick es null y solo se ven las públicas
	private String viewerNick(Authentication authentication) {
		return isAuthenticated(authentication) ? authentication.getName() : null;
	}

	private boolean isOwner(Playlist playlist, Authentication authentication) {
		return playlist.getAuthor() != null
			&& playlist.getAuthor().getNick().equals(authentication.getName());
	}

	private boolean isOwner(Long ownerId, Authentication authentication) {
		return ownerId != null && ownerId.equals(playlistService.resolveOwnerId(authentication.getName()));
	}

}
