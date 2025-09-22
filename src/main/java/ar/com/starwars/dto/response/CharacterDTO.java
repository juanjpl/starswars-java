package ar.com.starwars.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CharacterDTO {

	
	public CharacterDTO(String name2, String height2, String mass2, String gender2, String homeworld2,
			List<String> species2) {
		// TODO Auto-generated constructor stub
	}
	private String name;
	private String height;
	private String mass;
	private String gender;
	private String homeworld;
	private List<String> species;
}
