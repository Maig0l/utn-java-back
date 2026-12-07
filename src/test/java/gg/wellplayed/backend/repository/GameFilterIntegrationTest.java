package gg.wellplayed.backend.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import gg.wellplayed.backend.model.Franchise;
import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Platform;
import gg.wellplayed.backend.model.Review;
import gg.wellplayed.backend.model.Studio;
import gg.wellplayed.backend.model.Studio.StudioType;
import gg.wellplayed.backend.model.Tag;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.model.UserRole;
import gg.wellplayed.backend.service.GameService;

// Prueba real contra la base de datos: @Transactional hace rollback al terminar cada test (no ensucia los datos cargados)
@SpringBootTest
@Transactional
class GameFilterIntegrationTest {

	@Autowired
	GameService gameService;
	@Autowired
	GameRepository gameRepo;
	@Autowired
	TagRepository tagRepo;
	@Autowired
	PlatformRepository platformRepo;
	@Autowired
	StudioRepository studioRepo;
	@Autowired
	FranchiseRepository franchiseRepo;
	@Autowired
	UserRepository userRepo;
	@Autowired
	ReviewRepository reviewRepo;

	Tag rpg;
	Tag indie;
	Platform pc;
	Studio supergiant;
	Franchise saga;
	Game fiveStars;
	Game roundedThreePointFour;
	Game noReviews;

	@BeforeEach
	void setUp() {
		rpg = tagRepo.save(new Tag(null, "FilterTest-RPG", null, null));
		indie = tagRepo.save(new Tag(null, "FilterTest-Indie", null, null));
		pc = platformRepo.save(new Platform(null, "FilterTest-PC", null, null));
		supergiant = studioRepo.save(new Studio(null, "FilterTest-Studio", StudioType.Developer, null, null));
		saga = franchiseRepo.save(new Franchise(null, "FilterTest-Saga", null));

		fiveStars = new Game();
		fiveStars.setTitle("FilterTest-FiveStars");
		fiveStars.setReleaseDate(LocalDate.of(2022, 6, 10));
		fiveStars.setTags(List.of(rpg, indie));
		fiveStars.setPlatforms(List.of(pc));
		fiveStars.setStudios(List.of(supergiant));
		fiveStars.setFranchise(saga);
		fiveStars = gameRepo.save(fiveStars);

		roundedThreePointFour = new Game();
		roundedThreePointFour.setTitle("FilterTest-Rounded34");
		roundedThreePointFour.setReleaseDate(LocalDate.of(2018, 1, 25));
		roundedThreePointFour.setTags(List.of(indie));
		roundedThreePointFour = gameRepo.save(roundedThreePointFour);

		noReviews = new Game();
		noReviews.setTitle("FilterTest-NoReviews");
		noReviews.setReleaseDate(LocalDate.of(2024, 3, 1));
		noReviews.setTags(List.of(rpg));
		noReviews = gameRepo.save(noReviews);

		addReviews(fiveStars, 5, 5, 5);
		addReviews(roundedThreePointFour, 5, 4, 3, 5, 2, 4, 1); // suma 24 / 7 = 3.428... -> 3.4
	}

	@Test
	void starFilterComparesRoundedAverageAndHandlesZeroReviewsInSql() {
		List<Long> ourTags = List.of(rpg.getId(), indie.getId());

		// maxStars = 4.0: incluye el de promedio 3.4 y el de 0 reseñas (promedio 0.0), excluye el de 5.0
		Set<Long> upToFour = idsOf(gameService.filterGames(ourTags, null, null, null, null, null, null, 4.0));
		assertEquals(Set.of(roundedThreePointFour.getId(), noReviews.getId()), upToFour);

		// minStars = 4.5: incluye solo el de promedio 5.0 (aunque el otro sume 24 puntos)
		Set<Long> fromFourHalf = idsOf(gameService.filterGames(ourTags, null, null, null, null, null, 4.5, null));
		assertEquals(Set.of(fiveStars.getId()), fromFourHalf);

		// Rango exacto 3.4..3.4: encuentra el de 24/7 = 3.428... porque SQL redondea a 1 decimal
		Set<Long> exact34 = idsOf(gameService.filterGames(ourTags, null, null, null, null, null, 3.4, 3.4));
		assertEquals(Set.of(roundedThreePointFour.getId()), exact34);
	}

	@Test
	void combinesMultipleCriteriaAndDoesNotDuplicateGameMatchingTwoTags() {
		// fiveStars tiene los DOS tags buscados (rpg e indie): DISTINCT evita que venga duplicado
		List<Game> byBothTags = gameService.filterGames(
			List.of(rpg.getId(), indie.getId()), null, null, null, null, null, null, null);
		long occurrences = byBothTags.stream().filter(g -> g.getId().equals(fiveStars.getId())).count();
		assertEquals(1, occurrences);

		// Todos los criterios combinados con AND
		List<Game> combined = gameService.filterGames(
			List.of(rpg.getId()),
			List.of(pc.getId()),
			List.of(supergiant.getId()),
			List.of(saga.getId()),
			LocalDate.of(2022, 1, 1),
			LocalDate.of(2022, 12, 31),
			4.5,
			5.0);
		assertEquals(List.of(fiveStars.getId()), combined.stream().map(Game::getId).toList());

		// Si la fecha no coincide, queda afuera
		List<Game> outOfDate = gameService.filterGames(
			List.of(rpg.getId()),
			List.of(pc.getId()),
			null, null,
			LocalDate.of(2023, 1, 1),
			null, null, null);
		assertTrue(outOfDate.isEmpty());
		assertFalse(combined.isEmpty());
	}

	private void addReviews(Game game, int... scores) {
		for (int i = 0; i < scores.length; i++) {
			User reviewer = userRepo.save(User.builder()
				.nick("ft_" + game.getId() + "_" + i)
				.email("ft_" + game.getId() + "_" + i + "@test.com")
				.hashedPassword("hash")
				.role(UserRole.USER)
				.build());
			reviewRepo.save(Review.builder()
				.author(reviewer)
				.game(game)
				.score(scores[i])
				.title("t")
				.body("b")
				.build());
		}
	}

	private Set<Long> idsOf(List<Game> games) {
		return games.stream().map(Game::getId).collect(Collectors.toSet());
	}
}
