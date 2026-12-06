package gg.wellplayed.backend.dataTransfer.review;

import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Review;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.service.GameService;
import gg.wellplayed.backend.service.UserService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReviewCreateDTO {
	String title;
	String body;
	@Min(1)
	@Max(5)
	int score;
	Long game;
	Long author;
}


