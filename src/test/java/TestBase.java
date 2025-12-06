import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

public class TestBase {
    public void setupEnvironment() {
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.basePath="/api";
        RestAssured.requestSpecification = given().header("x-api-key", "reqres_5dc6050206484003aa6a6c6df4eee54a");
    }
}
