package demo1;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class GetTest {

	@Test
	public void test() {
		Response response = RestAssured.get("https://petstore.swagger.io/v2/pet/findByStatus?status=sold");
		System.out.println(response.statusCode());
		System.out.println(response.asPrettyString());
	}
	
	
	@Test
	public void test2() {
		given()
			.accept(ContentType.JSON)
		.when()
			.get("https://petstore.swagger.io/v2/pet/findByStatus?status=pending")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test
	public void test3() {
		given()
			.accept(ContentType.JSON)
			.header("x-api-key","reqres_55aa2f4b33ce4b28ae0d8132143dbce2")
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.assertThat()
			.statusCode(200)
				.and()
			.body("data[2].id", equalTo(9))
				.and()
			.body("data.first_name", hasItems("Michael","Lindsay","Tobias")) //check that the response contains these names
				.and()
			.body("data.first_name", hasSize(6)) // check the count of data returned 
			.log().all();
	}
}
