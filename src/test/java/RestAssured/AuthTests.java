package RestAssured;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthTests extends BaseApiTest {

    @Test
    void login_validCredentials_returnsUserFromLoginCollection() {
        given()
                .queryParam("email", "admin@test.com")
                .queryParam("password", "Admin123!")
                .when()
                .get("/login")
                .then()
                .statusCode(200)
                .body("$", not(empty()))
                .body("[0].email", equalTo("admin@test.com"))
                .body("[0].role", notNullValue());
    }

    @Test
    void login_invalidCredentials_returnsEmptyArray() {
        given()
                .queryParam("email", "wrong@test.com")
                .queryParam("password", "WrongPassword!")
                .when()
                .get("/login")
                .then()
                .statusCode(200)
                .body("$", is(empty()));
    }
}
