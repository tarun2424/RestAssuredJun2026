package demo1;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/*[ { 
	   "badmintonBrand" : "Yonex",
	    "racketName" : "Voltric 50 E-tune"
	},	
	 { 
	   "badmintonBrand" : "Victor",
	    "racketName" : "Woods 20"
	},
	 { 
	   "badmintonBrand" : "Lining",
	    "racketName" : "Woods N-90"
	},
	]
*/
public class POJOClassJSONArrayPayload {

	private String badmintonBrand;
	private String racketName;
	
	public String getBadmintonBrand() {
		return badmintonBrand;
	}
	public void setBadmintonBrand(String badmintonBrand) {
		this.badmintonBrand = badmintonBrand;
	}
	public String getRacketName() {
		return racketName;
	}
	public void setRacketName(String racketName) {
		this.racketName = racketName;
	}
	
	@Test
	public void createList() throws JsonProcessingException {
		//Badminton Detail - 1
		POJOClassJSONArrayPayload yonex = new POJOClassJSONArrayPayload();
		yonex.setBadmintonBrand("Yonex");
		yonex.setRacketName("Voltric 50 E-tune");
		
		//Badminton Detail - 2
		POJOClassJSONArrayPayload victor = new POJOClassJSONArrayPayload();
		victor.setBadmintonBrand("Victor");
		victor.setRacketName("Woods 20");
		
		//Badminton Detail - 3
		POJOClassJSONArrayPayload lining = new POJOClassJSONArrayPayload();
		lining.setBadmintonBrand("Lining");
		lining.setRacketName("Woods N-90");
		
		//creating a list
		List<POJOClassJSONArrayPayload> allBadmintonDetails = new ArrayList<POJOClassJSONArrayPayload>();
		allBadmintonDetails.add(yonex);
		allBadmintonDetails.add(victor);
		allBadmintonDetails.add(lining);
		
		//class object --> String (JSON Array Payload ) -- Serialization
		ObjectMapper objectMapper1 = new ObjectMapper();
		String allPojoJSONPayload  = objectMapper1.writerWithDefaultPrettyPrinter().writeValueAsString(allBadmintonDetails);
		System.out.println(allPojoJSONPayload);
		
		//String (JSON Array Payload ) to class object (Deserialization)
		ObjectMapper objMapper2 = new ObjectMapper();
		List<POJOClassJSONArrayPayload> allDetails = objMapper2.readValue(allPojoJSONPayload, new TypeReference<List<POJOClassJSONArrayPayload>>() {});
		
		for(POJOClassJSONArrayPayload body: allDetails) {
			System.out.println("++++++++++++++++++++++++++++++++++++++++++++");
			System.out.println("Badminton Brand: "+body.getBadmintonBrand());
			System.out.println("Racket Name: "+body.getRacketName());
		}

		
		
	}
}
