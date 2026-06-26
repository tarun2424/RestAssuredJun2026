package demo1;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class GraphQLExample {

	@Test
	public void testQuery() {
		baseURI = "https://countries.trevorblades.com/";
		given()
			.contentType(ContentType.JSON)
			.body("{\"query\":\"query($countryCode:ID!){\\n  country(code:$countryCode){\\n    capital\\n    name\\n  }\\n}\",\"variables\":{\"countryCode\":\"IN\"}}")
		.when()
			.post()
		.then()
			.statusCode(200)
			.log().all();
			
	}
}
