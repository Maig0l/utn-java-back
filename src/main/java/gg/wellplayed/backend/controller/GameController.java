package gg.wellplayed.backend.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import jakarta.validation.Valid;

import gg.wellplayed.backend.dataTransfer.api.ApiResponse;
import gg.wellplayed.backend.dataTransfer.game.GameCreateDTO;
import gg.wellplayed.backend.dataTransfer.game.GamePatchDTO;
import gg.wellplayed.backend.dataTransfer.game.GamePicturesDTO;
import gg.wellplayed.backend.dataTransfer.game.LinkPlatformDTO;
import gg.wellplayed.backend.dataTransfer.game.LinkShopDTO;
import gg.wellplayed.backend.dataTransfer.game.LinkStudioDTO;
import gg.wellplayed.backend.dataTransfer.review.ReviewPostDTO;
import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Review;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.service.FileStorageService;
import gg.wellplayed.backend.service.GameService;
import gg.wellplayed.backend.service.ReviewService;
import gg.wellplayed.backend.service.UserService;

@RestController
@RequestMapping("/games")
@CrossOrigin(origins = "*", methods = {org.springframework.web.bind.annotation.RequestMethod.GET,
	org.springframework.web.bind.annotation.RequestMethod.POST,
	org.springframework.web.bind.annotation.RequestMethod.PUT,
	org.springframework.web.bind.annotation.RequestMethod.PATCH,
	org.springframework.web.bind.annotation.RequestMethod.DELETE})
public class GameController {
	@Autowired
	GameService gameService;
	@Autowired
	ReviewService reviewService;
	@Autowired
	UserService userService;
	@Autowired
	FileStorageService fileStorageService;


	/*  CRUD operations  */
	
	@GetMapping
	public ApiResponse listGames() {
		List<Game> games = gameService.findAll();
		String msj = String.format("Total: %d games", games.size());

		return new ApiResponse(msj, games);
	}
	
	@GetMapping("/{id}")
	public ApiResponse getGame(@PathVariable("id") Long id) {
		
		Game game = gameService.getOne(id);
		String title = game.getTitle();
		System.out.println(game);
		return new ApiResponse(
			title,
			game, 
			HttpStatus.OK);
	}

	@PostMapping
	public ApiResponse makeGame(@RequestBody GameCreateDTO gameReq) {
		Game saved = gameService.createFromDTO(gameReq);
		return new ApiResponse("Game created successfully", saved, HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{id}")
	public ApiResponse deleteGame(@PathVariable("id") Long id) {
		gameService.deleteById(id);
		return new ApiResponse("Game  deleted");
	}

	@PatchMapping("/{id}")
	public ApiResponse patch(@PathVariable("id") Long id, @RequestBody GamePatchDTO gameReq) {
		Game updated = gameService.patch(id, gameReq);
		return new ApiResponse("Game updated successfully", updated);
	}

	/*  Search & filter  */

	@GetMapping("/search")
	public ApiResponse search(@RequestParam("title") String title) {
		return new ApiResponse(gameService.findByTitle(title));
	}

	@GetMapping("/filter")
	public ApiResponse filter(
			@RequestParam(value = "tags", required = false) List<Long> tags,
			@RequestParam(value = "platform", required = false) List<Long> platform,
			@RequestParam(value = "studio", required = false) List<Long> studio,
			@RequestParam(value = "franchise", required = false) List<Long> franchise,
			@RequestParam(value = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
			@RequestParam(value = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
			@RequestParam(value = "minStarValue", required = false) Double minStarValue,
			@RequestParam(value = "maxStarValue", required = false) Double maxStarValue) {
		List<Game> games = gameService.filterGames(
				tags, platform, studio, franchise,
				startDate != null ? startDate.toLocalDate() : null,
				endDate != null ? endDate.toLocalDate() : null,
				minStarValue, maxStarValue);
		return new ApiResponse(games);
	}

	/*  Reviews anidadas  */

	@GetMapping("/{id}/reviews")
	public ApiResponse listGameReviews(@PathVariable("id") Long id) {
		return new ApiResponse(gameService.getOne(id).getReviews());
	}

	@PostMapping("/{id}/reviews")
	public ApiResponse postGameReview(@PathVariable("id") Long id, @Valid @RequestBody ReviewPostDTO reviewReq, Authentication authentication) {
		if (!isAuthenticated(authentication)) {
			return new ApiResponse("Unauthorized", HttpStatus.UNAUTHORIZED);
		}
		Game game = gameService.getOne(id);
		User author = userService.findByNick(authentication.getName()).orElseThrow();

		Review review = Review.builder()
				.author(author)
				.game(game)
				.title(reviewReq.title())
				.body(reviewReq.body())
				.score(reviewReq.score())
				.build();
		Review saved = reviewService.saveReview(review);

		return new ApiResponse("Review created successfully", saved, HttpStatus.CREATED);
	}

	private boolean isAuthenticated(Authentication authentication) {
		return authentication != null
			&& authentication.isAuthenticated()
			&& !"anonymousUser".equals(authentication.getName());
	}

	/*  Uploads  */

	@PatchMapping("/{id}/uploads/portrait")
	public ApiResponse uploadPortrait(@PathVariable("id") Long id, @RequestParam("portrait") MultipartFile file) {
		Game game = gameService.getOne(id);
		String filename = fileStorageService.store(file);
		game.setPortrait(filename);
		Game updated = gameService.saveUser(game);
		return new ApiResponse("Portrait actualizado", updated);
	}

	@PatchMapping("/{id}/uploads/banner")
	public ApiResponse uploadBanner(@PathVariable("id") Long id, @RequestParam("banner") MultipartFile file) {
		Game game = gameService.getOne(id);
		String filename = fileStorageService.store(file);
		game.setBanner(filename);
		Game updated = gameService.saveUser(game);
		return new ApiResponse("Banner actualizado", updated);
	}

	@PostMapping("/{id}/pictures")
	public ApiResponse addPictures(@PathVariable("id") Long id, @RequestBody GamePicturesDTO picturesReq) {
		Game updated = gameService.addPictures(id, picturesReq.urls());
		return new ApiResponse("Fotos agregadas", updated);
	}

	/*  Relationship operations	 */

	@PostMapping("/{id}/shops")
	public ApiResponse linkShop(@PathVariable("id") Long gameId, @RequestBody LinkShopDTO linkShopReq) {
		gameService.linkShop(gameId, linkShopReq.shopId());
		return new ApiResponse("Dang, they really sell this there? (Game associated to shop and updated)");
	}
	
	@PostMapping("/{id}/studios")
	public ApiResponse linkStudio(@PathVariable("id") Long gameId, @RequestBody LinkStudioDTO linkStudioReq) {
		gameService.linkStudio(gameId, linkStudioReq.studioId());
		return new ApiResponse("Studio linked correctly");
	}
	
	@PostMapping("/{id}/platforms")
	public ApiResponse linkPlatform(@PathVariable("id") Long gameId, @RequestBody LinkPlatformDTO linkPlatformReq) {
		gameService.linkPlatform(gameId, linkPlatformReq.platformId());
		return new ApiResponse("Platform linked correctly");
	}
	
}
