package ar.com.starwars.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import ar.com.starwars.dto.request.ReqNameDTO;
import ar.com.starwars.service.CharactersService;
import ar.com.starwars.service.ICharacterService;


@RestController
public class CharactersController {
		
	ICharacterService characterService;
	
	public CharactersController(CharactersService characterService) {
		this.characterService = characterService;
	}
	
	 @GetMapping("/searchCharacterByName/{name}")
		public ResponseEntity<?> getCharacterByName(@PathVariable String name){
		 
			ReqNameDTO reqNameDTO = new ReqNameDTO(name);
			
			return new ResponseEntity<>(characterService.findCharacterByName(reqNameDTO),HttpStatus.OK);

		}


}
