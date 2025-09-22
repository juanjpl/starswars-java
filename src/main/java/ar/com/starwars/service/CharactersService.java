package ar.com.starwars.service;

import java.util.ArrayList;
import java.util.List;

import ar.com.starwars.dto.request.ReqNameDTO;
import ar.com.starwars.dto.response.CharacterDTO;
import ar.com.starwars.entity.Characters;
import ar.com.starwars.repository.CharacterRepository;
import ar.com.starwars.repository.ICharacterRepository;

public class CharactersService implements ICharacterService{
	
	ICharacterRepository characterRepository;
	
	public CharactersService(CharacterRepository characterRepository) {
		this.characterRepository = characterRepository;
	}

	@Override
	public List findCharacterByName(ReqNameDTO reqNameDTO) {
		List<Characters> encontrados = characterRepository.findCharacterByName(reqNameDTO.getName());
		
		List<CharacterDTO> paraRetornar =  new ArrayList<>();
		encontrados.stream().forEach(pjE -> {
			paraRetornar.add(new CharacterDTO(pjE.getName(),pjE.getHeight(),pjE.getMass(),pjE.getGender(),pjE.getHomeworld(),pjE.getSpecies()));
		});
		return paraRetornar;
	}

}
