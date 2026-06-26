package demo1;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class ExtractExample {
	
	@Test
	public void extractValueAndUseInAnotherRequest() {
		
		baseURI = "https://jsonplaceholder.typicode.com/";
		//Step 1: Call first API and extract the field
		String var1 = 
		given()
		.when()
			.get("/users/2")
		.then()
			.statusCode(200)
			.extract()
			.path("username");
		System.out.println("Extracted Value is: "+var1);
		
		//Step 2: Use the extracted value in another request(https://jsonplaceholder.typicode.com/posts?username=Antonette)
		given()
			.queryParam("username", var1)
			.log().all()
		.when()
			.get("/posts")
		.then()
			.statusCode(200)
			.log().all();
	}

}
