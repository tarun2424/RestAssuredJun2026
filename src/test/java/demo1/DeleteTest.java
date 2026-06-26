package demo1;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class DeleteTest {
	
	@Test
	public void delete_test() {
		given()
			.accept(ContentType.JSON)
			.header("api_key","special-key")
		.when()
			.delete("https://petstore.swagger.io/v2/pet/2223333")
		.then()
			.statusCode(200)
			.log().all();
	}

}
