package RestAssured;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseApiTest {

    protected static String baseUrl() {
        // Default matches your zip environment: http://localhost:4200
        String env = System.getenv("EVENTHUB_API_URL");
        if (env != null && !env.isBlank()) return env;

        String prop = System.getProperty("eventhub.api.url");
        if (prop != null && !prop.isBlank()) return prop;

        return "http://localhost:4200";
    }

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = baseUrl();
    }
}
