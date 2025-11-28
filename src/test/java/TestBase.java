import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

public class TestBase {
    public void setupEnvironment() {
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.basePath="/api";
        RestAssured.requestSpecification = given().header("x-api-key", "reqres-free-v1");
    }
}
