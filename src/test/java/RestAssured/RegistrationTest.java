package RestAssured;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class RegistrationTest extends BaseApiTest {

    @Test
    void register_createsUserInUsersCollection_thenCanBeFetched_thenDeleted() {
        String email = "user_" + UUID.randomUUID() + "@test.com";

        Map<String, Object> userPayload = Map.of(
                "userId", 9000,
                "email", email,
                "password", "Password123!",
                "fullName", "API Created User",
                "role", "Employee",
                "department", "IT",
                "phoneNumber", "555555555"
        );

        // Create user
        String createdId =
                given()
                        .contentType(ContentType.JSON)
                        .body(userPayload)
                        .when()
                        .post("/users")
                        .then()
                        .statusCode(anyOf(is(200), is(201)))
                        .body("email", equalTo(email))
                        .extract()
                        .path("id")
                        .toString();

        // Fetch user by id
        given()
                .when()
                .get("/users/{id}", createdId)
                .then()
                .statusCode(200)
                .body("email", equalTo(email))
                .body("fullName", equalTo("API Created User"));

        // Cleanup
        given()
                .when()
                .delete("/users/{id}", createdId)
                .then()
                .statusCode(anyOf(is(200), is(204)));
    }
}
