package gg.wellplayed.backend.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import gg.wellplayed.backend.model.Game;
import gg.wellplayed.backend.model.Review;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;

public class GameSpecifications {

	// Arma la consulta SQL dinámicamente solo con los criterios enviados (AND entre criterios, OR dentro de cada lista)
	public static Specification<Game> withFilters(
			List<Long> tagIds,
			List<Long> platformIds,
			List<Long> studioIds,
			List<Long> franchiseIds,
			LocalDate startDate,
			LocalDate endDate,
			Double minStars,
			Double maxStars) {
		return (root, query, cb) -> {
			query.distinct(true);
			List<Predicate> predicates = new ArrayList<>();

			if (tagIds != null && !tagIds.isEmpty()) {
				predicates.add(root.join("tags").get("id").in(tagIds));
			}
			if (platformIds != null && !platformIds.isEmpty()) {
				predicates.add(root.join("platforms").get("id").in(platformIds));
			}
			if (studioIds != null && !studioIds.isEmpty()) {
				predicates.add(root.join("studios").get("id").in(studioIds));
			}
			if (franchiseIds != null && !franchiseIds.isEmpty()) {
				predicates.add(root.get("franchise").get("id").in(franchiseIds));
			}
			if (startDate != null) {
				predicates.add(cb.or(
					cb.isNull(root.get("releaseDate")),
					cb.greaterThanOrEqualTo(root.get("releaseDate"), startDate)));
			}
			if (endDate != null) {
				predicates.add(cb.or(
					cb.isNull(root.get("releaseDate")),
					cb.lessThanOrEqualTo(root.get("releaseDate"), endDate)));
			}
			if (minStars != null || maxStars != null) {
				Subquery<Double> avgSubquery = query.subquery(Double.class);
				Root<Review> review = avgSubquery.from(Review.class);
				avgSubquery.select(cb.avg(review.get("score")))
					.where(cb.equal(review.get("game"), root));

				// Sin reseñas AVG da NULL -> 0.0, redondeado a 1 decimal igual que Game.getAverageRating()
				Expression<Double> averageRating = cb.function(
					"ROUND",
					Double.class,
					cb.coalesce(avgSubquery, 0.0),
					cb.literal(1));

				if (minStars != null) {
					predicates.add(cb.greaterThanOrEqualTo(averageRating, minStars));
				}
				if (maxStars != null) {
					predicates.add(cb.lessThanOrEqualTo(averageRating, maxStars));
				}
			}

			return cb.and(predicates.toArray(new Predicate[0]));
		};
	}
}
