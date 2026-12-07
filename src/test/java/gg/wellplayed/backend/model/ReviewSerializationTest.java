package gg.wellplayed.backend.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

// Test unitario: serializa como lo hace la API y mira cómo salen la reseña y su juego
class ReviewSerializationTest {

	ObjectMapper mapper = new ObjectMapper().findAndRegisterModules();

	Game game;
	Review review;

	@BeforeEach
	void setUp() {
		game = new Game();
		game.setId(3L);
		game.setTitle("Hades");
		review = Review.builder().score(5).game(game).build();
		game.setReviews(List.of(review));
	}

	@Test
	void reviewIncludesIdAndTitleOfItsGame() {
		assertOnlyIdAndTitle(mapper.valueToTree(review).get("game"));
	}

	// El juego trae sus reseñas y cada reseña su juego: no tiene que entrar en un ciclo
	@Test
	void gameWithReviewsDoesNotLoop() {
		assertOnlyIdAndTitle(mapper.valueToTree(game).get("reviews").get(0).get("game"));
	}

	private void assertOnlyIdAndTitle(JsonNode json) {
		assertEquals(3, json.get("id").asLong());
		assertEquals("Hades", json.get("title").asText());
		assertEquals(2, json.size(), "solo id y title: " + json);
	}
}
