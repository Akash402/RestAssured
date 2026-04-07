package auth;

import config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class AuthService {
    public static String generateToken() {
        String baseUrl = ConfigReader.get("baseUrl");
        String tokenEndpoint = ConfigReader.get("tokenEndpoint");

        RestAssured.baseURI = baseUrl;

        Response response = RestAssured
                .given().header("Content-Type", "application/json")
                .body(getTokenRequestBody())
                .when()
                .post(tokenEndpoint);

        return response.jsonPath().getString("token");
    }

    public static String getTokenRequestBody() {
        return "{\n" +
                "  \"email\": \"" + CredentialsManager.getEmail() + "\",\n" +
                "  \"password\": \"" + CredentialsManager.getPassword() + "\"\n" +
                "}";
    }
}
