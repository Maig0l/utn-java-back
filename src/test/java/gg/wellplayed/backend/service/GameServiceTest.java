package gg.wellplayed.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import gg.wellplayed.backend.dataTransfer.game.GameCreateDTO;
import gg.wellplayed.backend.dataTransfer.game.GamePatchDTO;
import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.Franchise;
import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Review;
import gg.wellplayed.backend.model.Tag;
import gg.wellplayed.backend.repository.GameRepository;

// Test unitario: el repositorio es un mock, no hace falta base de datos
@ExtendWith(MockitoExtension.class)
class GameServiceTest {

	@Mock
	GameRepository gameRepo;
	@Mock
	FranchiseService franchiseService;
	@Mock
	TagService tagService;
	@Mock
	StudioService studioService;
	@Mock
	ShopService shopService;
	@Mock
	PlatformService platformService;

	@InjectMocks
	GameService gameService;

	@Test
	@SuppressWarnings("unchecked")
	void filterGamesDelegatesToRepositorySpecification() {
		Game sample = gameWithScores("Sample", 5);
		when(gameRepo.findAll(any(Specification.class))).thenReturn(List.of(sample));

		List<Game> result = gameService.filterGames(
			List.of(1L), null, null, null, null, null, 4.0, 5.0);

		assertEquals(List.of(sample), result);
		verify(gameRepo).findAll(any(Specification.class));
		verify(gameRepo, never()).findAll();
	}

	@Test
	void averageRatingIsRoundedToOneDecimal() {
		Game game = gameWithScores("Seven reviews", 5, 4, 3, 5, 2, 4, 1);

		assertEquals(24, game.getCumulativeRating());
		assertEquals(3.4, game.getAverageRating());
	}

	@Test
	void createFromDTOResolvesRelationshipsAndSaves() {
		Tag rpg = new Tag();
		rpg.setId(2L);
		rpg.setName("RPG");
		Franchise saga = new Franchise();
		saga.setId(5L);
		saga.setName("Persona");
		when(tagService.getOne(2L)).thenReturn(rpg);
		when(franchiseService.getOne(5L)).thenReturn(saga);
		when(gameRepo.save(any(Game.class))).thenAnswer(inv -> inv.getArgument(0));

		GameCreateDTO dto = new GameCreateDTO(
			"Persona 5", "JRPG", "", "", null,
			LocalDate.of(2016, 9, 15), 5L, List.of(2L), null, null, null);

		Game saved = gameService.createFromDTO(dto);

		assertEquals("Persona 5", saved.getTitle());
		assertEquals(saga, saved.getFranchise());
		assertEquals(List.of(rpg), saved.getTags());
	}

	@Test
	void createFromDTOThrowsNotFoundWhenRelatedIdDoesNotExist() {
		when(tagService.getOne(999L)).thenThrow(new NotFoundException("Tag not found"));
		GameCreateDTO dto = new GameCreateDTO(
			"Test", "desc", "", "", null,
			LocalDate.of(2020, 1, 1), null, List.of(999L), null, null, null);

		assertThrows(NotFoundException.class, () -> gameService.createFromDTO(dto));
		verify(gameRepo, never()).save(any(Game.class));
	}

	@Test
	void patchUpdatesProvidedFieldsAndUnlinksFranchiseWithZero() {
		Franchise oldSaga = new Franchise();
		oldSaga.setId(5L);
		Game existing = new Game();
		existing.setId(1L);
		existing.setTitle("Old title");
		existing.setSynopsis("Keep me");
		existing.setFranchise(oldSaga);
		when(gameRepo.findById(1L)).thenReturn(Optional.of(existing));
		when(gameRepo.save(any(Game.class))).thenAnswer(inv -> inv.getArgument(0));

		GamePatchDTO dto = new GamePatchDTO(
			"New title", null, null, null, null, null,
			0L, null, null, null, null);

		Game updated = gameService.patch(1L, dto);

		assertEquals("New title", updated.getTitle());
		assertEquals("Keep me", updated.getSynopsis());
		assertNull(updated.getFranchise());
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
