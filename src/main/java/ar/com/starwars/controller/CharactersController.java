package ar.com.starwars.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import ar.com.starwars.repository.CharacterRepository;
import ar.com.starwars.repository.ICharacterRepository;

@RestController
public class CharactersController {
	
	
	
	ICharacterRepository characterRepository;
	
	public CharactersController(CharacterRepository characterRepository) {
		this.characterRepository = characterRepository;
	}
	
	 @GetMapping("/searchCharacterByName/{name}")
		public ResponseEntity<?> getCharacterByName(@PathVariable String name){
			
			return new ResponseEntity<>(characterRepository.findAll(), HttpStatus.OK) ;

		}


	
	@GetMapping("/welcome")
	public String getGreeting(){
		
		return "Your Welcome to Star Wars" ;
	}
}
