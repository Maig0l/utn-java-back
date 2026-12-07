package gg.wellplayed.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import gg.wellplayed.backend.dataTransfer.review.ReviewCreateDTO;
import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Review;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.service.GameService;
import gg.wellplayed.backend.service.ReviewService;
import gg.wellplayed.backend.service.UserService;

// Test unitario de las reglas de permisos de las reseñas: los services son mocks
@ExtendWith(MockitoExtension.class)
class ReviewControllerTest {

	@Mock
	ReviewService reviewService;
	@Mock
	GameService gameService;
	@Mock
	UserService userService;

	@InjectMocks
	ReviewController controller;

	Authentication luciano;
	Review reviewOfMiguel;

	@BeforeEach
	void setUp() {
		luciano = new UsernamePasswordAuthenticationToken("luciano", null, List.of());
		User miguel = User.builder().id(3L).nick("miguel").build();
		reviewOfMiguel = Review.builder().id(7L).author(miguel).build();
	}

	private static void assertStatus(int expected, ResponseEntity<?> response) {
		assertEquals(expected, response.getStatusCode().value());
	}

	@Test
	void theAuthorOfANewReviewComesFromTheTokenNotFromTheBody() {
		User lucianoUser = User.builder().id(2L).nick("luciano").build();
		Game game = new Game();
		game.setId(10L);
		when(userService.findByNick("luciano")).thenReturn(Optional.of(lucianoUser));
		when(gameService.getOne(10L)).thenReturn(game);
		when(reviewService.saveReview(any(Review.class))).thenAnswer(inv -> inv.getArgument(0));

		// El body dice que el autor es el usuario 3 (miguel): se tiene que ignorar
		ReviewCreateDTO body = new ReviewCreateDTO("t", "b", 4, 10L, 3L);
		assertStatus(201, controller.makeReview(body, luciano));

		ArgumentCaptor<Review> saved = ArgumentCaptor.forClass(Review.class);
		verify(reviewService).saveReview(saved.capture());
		assertEquals("luciano", saved.getValue().getAuthor().getNick());
	}

	@Test
	void anonymousCannotWriteAReview() {
		ReviewCreateDTO body = new ReviewCreateDTO("t", "b", 4, 10L, null);

		assertStatus(401, controller.makeReview(body, null));
		verify(reviewService, never()).saveReview(any());
	}

	@Test
	void onlyTheAuthorCanEditAReview() {
		when(reviewService.getOne(7L)).thenReturn(reviewOfMiguel);

		assertStatus(403, controller.update(7L, new Review(), luciano));
		assertStatus(403, controller.patch(7L, null, luciano));
		verify(reviewService, never()).update(any(), any());
		verify(reviewService, never()).patch(any(), any());
	}

	@Test
	void onlyTheAuthorCanDeleteAReview() {
		when(reviewService.getOne(7L)).thenReturn(reviewOfMiguel);

		assertStatus(403, controller.delete(7L, luciano));
		verify(reviewService, never()).delete(any());
	}

	@Test
	void theAuthorCanDeleteTheirReview() {
		Authentication miguel = new UsernamePasswordAuthenticationToken("miguel", null, List.of());
		when(reviewService.getOne(7L)).thenReturn(reviewOfMiguel);
		when(reviewService.delete(7L)).thenReturn(reviewOfMiguel);

		assertStatus(200, controller.delete(7L, miguel));
		verify(reviewService).delete(7L);
	}
}
