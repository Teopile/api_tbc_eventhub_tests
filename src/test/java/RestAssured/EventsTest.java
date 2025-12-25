package RestAssured;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.CoreMatchers.anyOf;
import java.time.Instant;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class EventsTest extends BaseApiTest {

    @Test
    void getEvents_returnsArray() {
        given()
                .when()
                .get("/Events")
                .then()
                .statusCode(200)
                .body("$", not(empty()));
    }

    @Test
    void getEventById_returnsEventWithBasicInfo() {
        given()
                .when()
                .get("/Events/{id}", 1)
                .then()
                .statusCode(200)
                .body("id.toString()", equalTo("1"))
                .body("basicInfo.eventTitle", notNullValue());

    }

    @Test
    void createEvent_thenDelete_shouldWork() {
        String now = Instant.now().toString();

        Map<String, Object> payload = Map.of(
                "eventTypeId", 1,
                "basicInfo", Map.of(
                        "eventTitle", "API Created Event",
                        "eventDescription", "Created by RestAssured",
                        "eventCategory", "Test",
                        "eventSpeakers", List.of(
                                Map.of("speakerName", "John Doe", "speakerRole", "Speaker")
                        )
                ),
                "dateTime", Map.of(
                        "scheduleType", "single",
                        "startDateTime", now,
                        "endDateTime", now,
                        "registrationDeadlineAt", now
                ),
                "location", Map.of(
                        "locationType", "online",
                        "venueName", "Zoom"
                ),
                "capacityRegistration", Map.of(
                        "maxCapacity", 100,
                        "minCapacity", 1,
                        "enableWaitlist", true,
                        "waitlistCapacity", 10,
                        "autoApprove", true,
                        "registered", 0,
                        "activeWaitlist", 0
                ),
                "notifications", Map.of(
                        "registrationConfirmation", true,
                        "reminder24h", true,
                        "reminder1h", true,
                        "waitlistUpdates", true,
                        "eventUpdates", true
                ),
                "imageUrl", "https://placehold.co/600x400",
                "tagIds", List.of(1, 2)
        );

        String createdId =
                given()
                        .contentType(ContentType.JSON)
                        .body(payload)
                        .when()
                        .post("/Events")
                        .then()
                        .statusCode(anyOf(is(200), is(201)))
                        .body("id", notNullValue())
                        .extract()
                        .path("id")
                        .toString();


        // Cleanup
        given()
                .when()
                .delete("/Events/{id}", createdId)
                .then()
                .statusCode(anyOf(is(200), is(204)));

    }
}
