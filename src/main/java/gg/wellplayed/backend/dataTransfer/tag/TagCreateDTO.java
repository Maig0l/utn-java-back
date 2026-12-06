package gg.wellplayed.backend.dataTransfer.tag;



import gg.wellplayed.backend.model.Tag;
import jakarta.validation.constraints.NotBlank;

public record TagCreateDTO(
	@NotBlank(message = "Name is required")
	String name ,
	String description )
	
{
	public Tag parseToTagEntity() {
		Tag t  =new Tag();
		t.setName(this.name());
		t.setDescription(this.description);
		return t;
	}
}
