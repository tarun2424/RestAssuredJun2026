package demo1;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import demo1.Employee;
import io.restassured.http.ContentType;

public class SerializationExample {

//Serialization (POJO -> JSON [from class object to JSON Object])
@Test
public void test1() throws JsonProcessingException {
	Employee employee = new Employee();  //java object created which is not JSON
	employee.setName("Tarun");
	employee.setJob("Trainer");
	
	given()
		.contentType(ContentType.JSON)
		.header("x-api-key","reqres_55aa2f4b33ce4b28ae0d8132143dbce2")
		.body(employee)    //rest assured detects it is java object and automatically uses a JSON Serializer (typically jackson) to convert POJO to JSON
	.when()
		.post("https://reqres.in/api/users")
	.then()
		.statusCode(201)
		.log().all();
}

@Test
public void test2() throws JsonProcessingException {
	Employee employee = new Employee();  //java object created which is not JSON
	employee.setName("Tarun");
	employee.setJob("Trainer");

	//Explicit Jakson Serialization
	ObjectMapper ObjectMapper = new ObjectMapper();
	String jsonBody = ObjectMapper.writeValueAsString(employee);
		
	given()
		.contentType(ContentType.JSON)
		.header("x-api-key","reqres_55aa2f4b33ce4b28ae0d8132143dbce2")
		.body(jsonBody)    //uaing the converted JSON object by serialization in the request body
	.when()
		.post("https://reqres.in/api/users")
	.then()
		.statusCode(201)
		.log().all();
}

}
