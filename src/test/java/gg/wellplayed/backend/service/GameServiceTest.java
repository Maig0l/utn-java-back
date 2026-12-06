package gg.wellplayed.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Review;
import gg.wellplayed.backend.repository.GameRepository;

// Test unitario: el repositorio es un mock, no hace falta base de datos
@ExtendWith(MockitoExtension.class)
class GameServiceTest {

	@Mock
	GameRepository gameRepo;

	@InjectMocks
	GameService gameService;

	Game fiveStars;
	Game threeAndAHalf;
	Game noReviews;

	@BeforeEach
	void setUp() {
		fiveStars = gameWithScores("Five stars", 5, 5, 5);
		threeAndAHalf = gameWithScores("Three and a half", 4, 3);
		noReviews = gameWithScores("No reviews");
	}

	@Test
	void maxStarsComparesAverageNotSum() {
		when(gameRepo.findAll()).thenReturn(List.of(fiveStars, threeAndAHalf, noReviews));

		// Antes se comparaba la suma (15 y 7) y solo quedaba el juego sin reseñas
		List<Game> result = filterByStars(null, 4.0);

		assertEquals(List.of(threeAndAHalf, noReviews), result);
	}

	@Test
	void minStarsComparesAverageNotSum() {
		when(gameRepo.findAll()).thenReturn(List.of(fiveStars, threeAndAHalf, noReviews));

		// Antes entraban los dos juegos con reseñas, porque la suma de los dos es mayor a 4.5
		List<Game> result = filterByStars(4.5, null);

		assertEquals(List.of(fiveStars), result);
	}

	@Test
	void averageRatingIsRoundedToOneDecimal() {
		Game game = gameWithScores("Seven reviews", 5, 4, 3, 5, 2, 4, 1);

		assertEquals(24, game.getCumulativeRating());
		assertEquals(3.4, game.getAverageRating());
	}

	private List<Game> filterByStars(Double minStars, Double maxStars) {
		return gameService.filterGames(null, null, null, null, null, null, minStars, maxStars);
	}

	private Game gameWithScores(String title, int... scores) {
		Game game = new Game();
		game.setTitle(title);
		List<Review> reviews = new ArrayList<>();
		for (int score : scores) {
			reviews.add(Review.builder().game(game).score(score).build());
		}
		game.setReviews(reviews);
		return game;
	}
}
