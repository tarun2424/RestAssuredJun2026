package demo1;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class AuthAPITest {

    @Test
    public void generateToken() {

        String token =
                given()
                    .contentType("application/json")
                    .body("""
                        {
                            "username":"admin",
                            "password":"password123"
                        }
                    """)
                .when()
                    .post("https://restful-booker.herokuapp.com/auth")
                .then()
                    .statusCode(200)
                    .log().all()
                    .body("token", notNullValue())
                    .extract()
                    .path("token");

        System.out.println("Token: " + token);
    }
}