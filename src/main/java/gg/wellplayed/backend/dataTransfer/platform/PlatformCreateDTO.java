package gg.wellplayed.backend.dataTransfer.platform;



import gg.wellplayed.backend.model.Platform;
import jakarta.validation.constraints.NotBlank;

public record PlatformCreateDTO (@NotBlank(message = "Name is required") String name, String img){
	
	public Platform parseToPlatformEntity() {
		Platform p = new Platform();
		p.setName(this.name());
		p.setImg(this.img());
		return p;
	}
}
