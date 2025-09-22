package ar.com.starwars.service;

import java.util.List;

import ar.com.starwars.dto.request.ReqNameDTO;
import ar.com.starwars.entity.Characters;

public interface ICharacterService {

	List<Characters> findCharacterByName(ReqNameDTO reqNameDTO);
}
