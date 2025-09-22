package ar.com.starwars.repository;

import java.util.List;

import ar.com.starwars.entity.Characters;

public interface ICharacterRepository {

	List<Characters> findAll();
	
	List<Characters> findCharacterByName(String name);
}
