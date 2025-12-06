import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;

public class ApiTest {
    private static final TestBase testBase = new TestBase();

    @BeforeAll
    static void setUp() {
        testBase.setupEnvironment();
    }

    @Test
    void checkTotalUsers() {
                given()
                .when()
                .get("/users?page=2")
                .then()
                .log().status()
                .log().body()
                .body("total", is(12));
    }

    @Test
    void createUser201()  {
        String createData = "{\"name\": \"tony\", \"job\": \"skater\"}";
                given()
                .body(createData)
                .contentType(JSON)
                .log().uri()
                .when()
                .post("/users")
                .then()
                .log().status()
                .log().body()
                .statusCode(201)
                .body("name", is("tony"))
                .body("job", is("skater"));
    }

    @Test
    void updateUser200()  {
        String updateData = "{\"name\": \"test\", \"job\": \"qa\"}";
                given()
                .body(updateData)
                .contentType(JSON)
                .log().uri()
                .when()
                .put("/users/2")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("name", is("test"))
                .body("job", is("qa"));
    }

    @Test
    void deleteUser204() {
                given()
                .when()
                .delete("/users/2")
                .then()
                .log().status()
                .statusCode(204);
    }

    @Test
    void unsuccessfulRegister400 () {
        String registerData = "{\"email\": \"test@test.com\"}";
                given()
                .body(registerData)
                .contentType(JSON)
                .when()
                .post("/register")
                .then()
                .log().status()
                .log().body()
                .statusCode(400)
                .body("error", is("Missing password"));
    }
}
