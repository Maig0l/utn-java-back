package gg.wellplayed.backend.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gg.wellplayed.backend.exception.NotFoundException;
import gg.wellplayed.backend.model.Studio;
import gg.wellplayed.backend.repository.StudioRepository;

@Service
public class StudioService {
	@Autowired
	StudioRepository studioRepository;
	
	public Studio saveUser(Studio studio) {
		return studioRepository.save(studio);
	}
	
	public List<Studio> findAll(){
		return studioRepository.findAll();
	}

	public List<Studio> findByName(String name) {
		return studioRepository.findByNameContainingIgnoreCase(name);
	}
	
	public Studio getOne(Long id) {
		return studioRepository.findById(id)
			.orElseThrow(() -> new NotFoundException("Studio not found"));
	}
	
	public Studio update (Long id, Studio newStudio) {
		Studio s = getOne(id);
		s.setName(newStudio.getName());
		s.setType(newStudio.getType());
		s.setSite(newStudio.getSite());
		
		return studioRepository.save(s); 
	}

	public Studio patch(Long id, Studio studioPatch) {
		Studio s = getOne(id);

		if (studioPatch.getName() != null) {
			s.setName(studioPatch.getName());
		}
		if (studioPatch.getType() != null) {
			s.setType(studioPatch.getType());
		}
		if (studioPatch.getSite() != null) {
			s.setSite(studioPatch.getSite());
		}

		return studioRepository.save(s);
	}

	public Studio delete(Long id) {
		Studio s = getOne(id);
		Studio ret = new Studio(s);
		studioRepository.delete(s);
		return ret;
	}
}
