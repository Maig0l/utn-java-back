package gg.wellplayed.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;

import gg.wellplayed.backend.dataTransfer.api.ApiResponse;
import gg.wellplayed.backend.dataTransfer.platform.PlatformCreateDTO;
import gg.wellplayed.backend.model.Platform;
import gg.wellplayed.backend.service.FileStorageService;
import gg.wellplayed.backend.service.PlatformService;

@RestController
@RequestMapping("/platforms")
public class PlatformController {
	@Autowired
	PlatformService platformService;
	@Autowired
	FileStorageService fileStorageService;

	/*  CRUD operations  */
	
	@GetMapping
	public ApiResponse listPlatforms() {
		List<Platform> platforms = platformService.findAll();
		String msj = String.format("Total = %d platforms", platforms.size());
		
		return new ApiResponse(msj, platforms);
	}
	
	@GetMapping("/{id}")
	public ApiResponse getPlatform(@PathVariable("id") Long id) {
		return new ApiResponse(	"Tuki toma plataforma",	platformService.getOne(id));
	}

	@GetMapping("/search")
	public ApiResponse search(@RequestParam("name") String name) {
		return new ApiResponse(platformService.findByName(name));
	}

	@PostMapping
	public ApiResponse create(@Valid @RequestBody PlatformCreateDTO platformReq) {
		return new ApiResponse("Platform created successfully",	platformService.saveUser(platformReq.parseToPlatformEntity()), HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ApiResponse update(@PathVariable("id") Long id, @Valid @RequestBody PlatformCreateDTO platformReq) {
		return new ApiResponse("Platform updated", platformService.update(id, platformReq.parseToPlatformEntity()));
	}

	@PatchMapping("/{id}")
	public ApiResponse patch(@PathVariable("id") Long id, @RequestBody Platform platformReq) {
		return new ApiResponse("Platform updated partially", platformService.patch(id, platformReq));
	}

	@DeleteMapping("/{id}")
	public ApiResponse delete (@PathVariable("id") Long id) {
		return new ApiResponse("Deleted plaftorm N° "+id.toString(), platformService.delete(id));
	}

	@PatchMapping("/{id}/upload")
	public ApiResponse upload(@PathVariable("id") Long id, @RequestParam("img") MultipartFile file) {
		Platform platform = platformService.getOne(id);
		String filename = fileStorageService.store(file);
		platform.setImg(filename);
		Platform updated = platformService.saveUser(platform);
		return new ApiResponse("Imagen actualizada", updated);
	}
}
