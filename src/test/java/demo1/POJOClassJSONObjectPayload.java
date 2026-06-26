package demo1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/*{ 
	   "badmintonBrand" : "Yonex",
	    "racketName" : "Voltric 50 E-tune"
	}*/
public class POJOClassJSONObjectPayload {
	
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
    
   //using Data Provider
	@DataProvider(name="badminton")
	public Object[][] createtestData(){
		return new Object[][] {
			{"Yonex", "Voltric 50 E-tune"},
			{"Victor","Woods 20"}
		};
	}
	
	@Test(dataProvider="badminton")
	public void BadmintonJSONFromPOJOClass(String a, String b) throws JsonProcessingException {
		//create the object of this class
		POJOClassJSONObjectPayload objPojo = new POJOClassJSONObjectPayload();
		
		//set value
		objPojo.setBadmintonBrand("a");
		objPojo.setRacketName(b);
		
		//class object --> String (JSON Object Payload) --Serialization
		ObjectMapper objectMapper = new ObjectMapper();
		String objPojoJson  = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(objPojo);
		System.out.println(objPojoJson);
		
		//String (JSON Object Payload)  --> Class Object ---- Deserilization
		POJOClassJSONObjectPayload objPojo2 = objectMapper.readValue(objPojoJson, POJOClassJSONObjectPayload.class);
		System.out.println("Badminton Brand: "+objPojo2.getBadmintonBrand());
		System.out.println("RacketName: "+objPojo2.getRacketName());
	}
	
}
