Feature: Sample API Test

  Scenario: Verify Get users API
    When I send a GET request to "/events"
    Then the response status code should be 200