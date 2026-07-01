Feature: Todo items
  As an API consumer
  I want to read todo items and their state
  So that I can track what work is outstanding per user

  Background:
    Given the JSONPlaceholder API is available

  Scenario: Retrieve the full todo list
    When I send a GET request to "/todos"
    Then the response status code is 200
    And the response is a JSON array with 200 items
    And every item in the response has the field "completed"

  Scenario: Retrieve a single todo
    When I send a GET request to "/todos/1"
    Then the response status code is 200
    And the response field "id" equals the number 1
    And the response field "userId" equals the number 1
    And the response field "title" is not empty

  Scenario: List a single user's todos
    When I add the query parameter "userId" with value "1"
    And I send a GET request to "/todos"
    Then the response status code is 200
    And the response is a non-empty JSON array
    And every item in the response has "userId" equal to the number 1

  Scenario: List only completed todos
    When I add the query parameter "completed" with value "true"
    And I send a GET request to "/todos"
    Then the response status code is 200
    And the response is a non-empty JSON array
