package gg.wellplayed.backend.dataTransfer.studio;

import gg.wellplayed.backend.model.Studio;
import gg.wellplayed.backend.model.Studio.StudioType;
import jakarta.validation.constraints.NotBlank;

public record StudioCreateDTO (
		@NotBlank(message = "Name is required")
		String name,
		StudioType type,
		String site
		) {
	
	public Studio parseToStudioEntity() {
		Studio s = new Studio();
		s.setName(this.name());
		s.setType(this.type());
		s.setSite(this.site);
		return s;
	}
}


