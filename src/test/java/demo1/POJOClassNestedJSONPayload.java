package demo1;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;


/*{
	"governingBody" : "BWF"
	"hostingCity" : "Tokyo",
	"sponsers" : "TotalEngergies",
	"elitePlayers":{
		"ms" : "LIN DAN"
		"ws" : "P V SINDHU"
	}

}*/

public class POJOClassNestedJSONPayload {
	
	public class ElitePlayers{
		private String ms;
		private String ws;
		
		public String getMs() {
			return ms;
		}
		public void setMs(String ms) {
			this.ms = ms;
		}
		public String getWs() {
			return ws;
		}
		public void setWs(String ws) {
			this.ws = ws;
		}
		
	}
	
	private String governingBody;
	private String hostingCity;
	private String sponsers;
	ElitePlayers elitePlayers;
	
	public String getGoverningBody() {
		return governingBody;
	}
	public void setGoverningBody(String governingBody) {
		this.governingBody = governingBody;
	}
	public String getHostingCity() {
		return hostingCity;
	}
	public void setHostingCity(String hostingCity) {
		this.hostingCity = hostingCity;
	}
	public String getSponsers() {
		return sponsers;
	}
	public void setSponsers(String sponsers) {
		this.sponsers = sponsers;
	}
	public ElitePlayers getElitePlayers() {
		return elitePlayers;
	}
	public void setElitePlayers(ElitePlayers elitePlayers) {
		this.elitePlayers = elitePlayers;
	}

	@Test
	public void nestedJSON() throws JsonProcessingException {
		POJOClassNestedJSONPayload nestedPojo = new POJOClassNestedJSONPayload();
		nestedPojo.setGoverningBody("BWF");
		nestedPojo.setHostingCity("Tokyo");
		nestedPojo.setSponsers("TotalEngergies");
		ElitePlayers elitePlayers = new ElitePlayers();
		elitePlayers.setMs("LIN DAN");
		elitePlayers.setWs("P V SINDHU");
		nestedPojo.setElitePlayers(elitePlayers);
		
		//class Object to String(JSON)
		ObjectMapper objMappper3 = new ObjectMapper();
		String nestedJSONPayload = objMappper3.writerWithDefaultPrettyPrinter().writeValueAsString(nestedPojo);
		System.out.println(nestedJSONPayload);
		
		//JSON String to Class Object
		POJOClassNestedJSONPayload nestedPojo2 = objMappper3.readValue(nestedJSONPayload, POJOClassNestedJSONPayload.class);
		System.out.println("Elite Players [WS]: "+nestedPojo2.getElitePlayers().getWs());
	}
}
