package stepdefinitions;

import api.ApiClient;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;

public class CommonSteps {

    private Response response;

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) {
        response = ApiClient
                .getRequestSpecification()
                .when()
                .get(endpoint);
    }

    @When("I send a POST request to {string} with body {string}")
    public void sendPostRequest(String endpoint, String body) {
        response = ApiClient
                .getRequestSpecification()
                .body(body)
                .when()
                .post(endpoint);
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int statusCode) {
        assertEquals(response.getStatusCode(), statusCode);
    }
}