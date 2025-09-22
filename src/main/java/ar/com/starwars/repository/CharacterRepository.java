package ar.com.starwars.repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.util.ResourceUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ar.com.starwars.entity.Characters;

@Repository
public class CharacterRepository implements ICharacterRepository{

	private List<Characters>  listOfCharacters = new ArrayList<>();
	
	@Override
	public List<Characters> findAll()  {
		// TODO Auto-generated method stub
			try {
				loadList();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		return listOfCharacters;
	}
	
	private  void loadList() throws IOException{
		
		ObjectMapper mapper = new ObjectMapper();
		File fileJSON = null;		
		try {
			fileJSON = ResourceUtils.getFile("classpath:starwars.json");
			listOfCharacters = mapper.readValue(fileJSON, new TypeReference<List<Characters>>() {});
		}catch (Exception ex) {
			System.out.println("No existe el archivo. "+ex.getMessage());
		}
		
	}
	

	

	
	

}
