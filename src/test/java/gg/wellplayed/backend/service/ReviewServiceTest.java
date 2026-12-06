package gg.wellplayed.backend.service;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import gg.wellplayed.backend.exception.ConflictException;
import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Review;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.repository.ReviewRepository;

// Test unitario: el repositorio es un mock, no hace falta base de datos
@ExtendWith(MockitoExtension.class)
class ReviewServiceTest {

	@Mock
	ReviewRepository reviewRepository;

	@InjectMocks
	ReviewService reviewService;

	Review review;

	@BeforeEach
	void setUp() {
		User author = new User();
		author.setId(1L);
		Game game = new Game();
		game.setId(10L);
		review = Review.builder().author(author).game(game).score(4).build();
	}

	@Test
	void rejectsSecondReviewOfSameGame() {
		when(reviewRepository.existsByAuthor_IdAndGame_Id(1L, 10L)).thenReturn(true);

		assertThrows(ConflictException.class, () -> reviewService.saveReview(review));
		verify(reviewRepository, never()).save(any());
	}

	@Test
	void savesFirstReviewOfGame() {
		when(reviewRepository.existsByAuthor_IdAndGame_Id(1L, 10L)).thenReturn(false);
		when(reviewRepository.save(review)).thenReturn(review);

		assertSame(review, reviewService.saveReview(review));
	}

	@Test
	void deleteReturnsDeletedReview() {
		when(reviewRepository.findById(5L)).thenReturn(Optional.of(review));

		assertSame(review, reviewService.delete(5L));
		verify(reviewRepository).delete(review);
	}

	@Test
	void deleteOfMissingReviewThrowsNotFound() {
		when(reviewRepository.findById(5L)).thenReturn(Optional.empty());

		assertThrows(NotFoundException.class, () -> reviewService.delete(5L));
		verify(reviewRepository, never()).delete(any());
	}
}
