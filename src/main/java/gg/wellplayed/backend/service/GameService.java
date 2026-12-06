package gg.wellplayed.backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gg.wellplayed.backend.dataTransfer.game.GameCreateDTO;
import gg.wellplayed.backend.dataTransfer.game.GamePatchDTO;
import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.repository.GameRepository;

@Service
public class GameService {
	@Autowired
	GameRepository gameRepo;
	@Autowired
	FranchiseService franchiseService;
	@Autowired
	TagService tagService;
	@Autowired
	StudioService studioService;
	@Autowired
	ShopService shopService;
	@Autowired
	PlatformService platformService;
	
	public Game getOne(Long id) {
		return gameRepo.findById(id)
			.orElseThrow(() -> new NotFoundException("Game not found"));
	}
	
	public List<Game> findAll() {
		return gameRepo.findAll();
	}

	public List<Game> findByTitle(String title) {
		return gameRepo.findByTitleContainingIgnoreCase(title);
	}

	public List<Game> filterGames(
			List<Long> tagIds,
			List<Long> platformIds,
			List<Long> studioIds,
			List<Long> franchiseIds,
			LocalDate startDate,
			LocalDate endDate,
			Double minStars,
			Double maxStars) {
		return findAll().stream()
			.filter(game -> tagIds == null || tagIds.isEmpty()
				|| (game.getTags() != null && game.getTags().stream().anyMatch(t -> tagIds.contains(t.getId()))))
			.filter(game -> platformIds == null || platformIds.isEmpty()
				|| (game.getPlatforms() != null && game.getPlatforms().stream().anyMatch(p -> platformIds.contains(p.getId()))))
			.filter(game -> studioIds == null || studioIds.isEmpty()
				|| (game.getStudios() != null && game.getStudios().stream().anyMatch(s -> studioIds.contains(s.getId()))))
			.filter(game -> franchiseIds == null || franchiseIds.isEmpty()
				|| (game.getFranchise() != null && franchiseIds.contains(game.getFranchise().getId())))
			.filter(game -> startDate == null || game.getReleaseDate() == null
				|| !game.getReleaseDate().isBefore(startDate))
			.filter(game -> endDate == null || game.getReleaseDate() == null
				|| !game.getReleaseDate().isAfter(endDate))
			.filter(game -> minStars == null || game.getAverageRating() >= minStars)
			.filter(game -> maxStars == null || game.getAverageRating() <= maxStars)
			.collect(Collectors.toList());
	}

	public Game createFromDTO(GameCreateDTO gameReq) {
		Game game = gameReq.parseToGameEntity();
		applyRelationships(
			game,
			gameReq.franchise(),
			gameReq.tags(),
			gameReq.studios(),
			gameReq.shops(),
			gameReq.platforms());
		return gameRepo.save(game);
	}

	public Game patch(Long id, GamePatchDTO gameReq) {
		Game game = getOne(id);

		if (gameReq.title() != null) {
			game.setTitle(gameReq.title());
		}
		if (gameReq.synopsis() != null) {
			game.setSynopsis(gameReq.synopsis());
		}
		if (gameReq.releaseDate() != null) {
			game.setReleaseDate(gameReq.releaseDate());
		}
		if (gameReq.portrait() != null) {
			game.setPortrait(gameReq.portrait());
		}
		if (gameReq.banner() != null) {
			game.setBanner(gameReq.banner());
		}
		if (gameReq.pictures() != null) {
			game.setPictures(gameReq.pictures());
		}

		applyRelationships(
			game,
			gameReq.franchise(),
			gameReq.tags(),
			gameReq.studios(),
			gameReq.shops(),
			gameReq.platforms());

		return gameRepo.save(game);
	}

	public Game addPictures(Long id, List<String> urls) {
		Game game = getOne(id);
		String existing = game.getPictures();
		String joined = String.join(",", urls);
		game.setPictures((existing == null || existing.isBlank()) ? joined : existing + "," + joined);
		return gameRepo.save(game);
	}

	public Game linkShop(Long gameId, Long shopId) {
		Game game = getOne(gameId);
		game.linkShop(shopService.getOne(shopId));
		return gameRepo.save(game);
	}

	public Game linkStudio(Long gameId, Long studioId) {
		Game game = getOne(gameId);
		game.linkStudio(studioService.getOne(studioId));
		return gameRepo.save(game);
	}

	public Game linkPlatform(Long gameId, Long platformId) {
		Game game = getOne(gameId);
		game.linkPlatform(platformService.getOne(platformId));
		return gameRepo.save(game);
	}

	// Resuelve los ids enviados en el DTO a sus entidades reales (si alguno no existe, getOne lanza 404)
	private void applyRelationships(
			Game game,
			Long franchiseId,
			List<Long> tagIds,
			List<Long> studioIds,
			List<Long> shopIds,
			List<Long> platformIds) {
		if (franchiseId != null) {
			game.setFranchise(franchiseId > 0 ? franchiseService.getOne(franchiseId) : null);
		}
		if (tagIds != null) {
			game.setTags(tagIds.stream()
				.filter(id -> id != null && id > 0)
				.map(id -> tagService.getOne(id))
				.collect(Collectors.toList()));
		}
		if (studioIds != null) {
			game.setStudios(studioIds.stream()
				.filter(id -> id != null && id > 0)
				.map(id -> studioService.getOne(id))
				.collect(Collectors.toList()));
		}
		if (shopIds != null) {
			game.setShops(shopIds.stream()
				.filter(id -> id != null && id > 0)
				.map(id -> shopService.getOne(id))
				.collect(Collectors.toList()));
		}
		if (platformIds != null) {
			game.setPlatforms(platformIds.stream()
				.filter(id -> id != null && id > 0)
				.map(id -> platformService.getOne(id))
				.collect(Collectors.toList()));
		}
	}
	
	public Game saveUser(Game gameReq) {
		return gameRepo.save(gameReq);
	}
	
	public Game update(Long id, Game newGame) {
		Game s = getOne(id);
		
		return gameRepo.save(s);
	}
	
	public void deleteById(Long id) {
		gameRepo.deleteById(id);
	}
}
