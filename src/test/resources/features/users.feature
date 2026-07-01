Feature: Users directory
  As an API consumer
  I want to read the users directory
  So that I can attribute posts and todos to real accounts

  Background:
    Given the JSONPlaceholder API is available

  Scenario: List every user
    When I send a GET request to "/users"
    Then the response status code is 200
    And the response is a JSON array with 10 items
    And every item in the response has the field "email"

  Scenario: Retrieve a single user and validate the contract
    When I send a GET request to "/users/1"
    Then the response status code is 200
    And the response field "id" equals the number 1
    And the response field "username" equals "Bret"
    And the response field "address.geo.lat" is not empty
    And the response matches the JSON schema "user-schema.json"

  Scenario: Find a user by their username
    When I add the query parameter "username" with value "Bret"
    And I send a GET request to "/users"
    Then the response status code is 200
    And the response is a JSON array with 1 items
    And the response field "[0].email" equals "Sincere@april.biz"
