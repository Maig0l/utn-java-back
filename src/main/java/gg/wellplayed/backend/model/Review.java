package gg.wellplayed.backend.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
// Una reseña por usuario por juego, también a nivel base de datos (la regla principal está en ReviewService)
@Table(uniqueConstraints = @UniqueConstraint(name = "uk_review_author_game", columnNames = {"author_id", "game_id"}))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Review {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	// @Builder.Default es necesario: @Builder por si solo ignora los inicializadores de campo,
	// así que sin esto Review.builder().build() (usado al crear reviews) siempre dejaba createdAt en null.
	@Builder.Default
	private LocalDateTime createdAt = LocalDateTime.now();
	@Min(1)
	@Max(5)
	private int score;
	private String title = null;
	private String body = null;

	// Del juego solo se publican id y título: así no se vuelve a serializar sus reseñas (ciclo)
	@JsonIncludeProperties({"id", "title"})
	@ManyToOne(optional = false)
	@JoinColumn(name = "game_id", nullable = false)
	private Game game;
	// Del autor solo se publican estos campos: el resto (email, rol, etc.) es privado
	@JsonIncludeProperties({"id", "nick", "profileImg"})
	@ManyToOne(optional = false)
	@JoinColumn(name = "author_id", nullable = false)
	private User author;
}
