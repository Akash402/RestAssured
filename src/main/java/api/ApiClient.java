package api;

import auth.TokenManager;
import config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
    public static RequestSpecification getRequestSpecification() {
        RestAssured.baseURI = ConfigReader.get("baseUrl");

        return RestAssured
                .given()
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .header("Content-Type", "application/json");
    }
}
