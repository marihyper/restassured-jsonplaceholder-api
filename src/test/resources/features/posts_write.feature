Feature: Writing posts
  As an API consumer
  I want to create, update and delete posts
  So that I can manage blog content through the API

  Note: JSONPlaceholder is a fake API. Writes are echoed back with a synthetic id
  but never persisted, so these scenarios assert the request/response contract only.

  Background:
    Given the JSONPlaceholder API is available

  Scenario: Create a new post
    When I send a POST request to "/posts" with body:
      """
      { "title": "foo", "body": "bar", "userId": 1 }
      """
    Then the response status code is 201
    And the response field "id" equals the number 101
    And the response field "title" equals "foo"
    And the response field "body" equals "bar"
    And the response field "userId" equals the number 1

  Scenario: Fully update an existing post with PUT
    When I send a PUT request to "/posts/1" with body:
      """
      { "id": 1, "title": "updated title", "body": "updated body", "userId": 1 }
      """
    Then the response status code is 200
    And the response field "id" equals the number 1
    And the response field "title" equals "updated title"

  Scenario: Partially update an existing post with PATCH
    When I send a PATCH request to "/posts/1" with body:
      """
      { "title": "patched title" }
      """
    Then the response status code is 200
    And the response field "id" equals the number 1
    And the response field "title" equals "patched title"

  Scenario: Delete a post
    When I send a DELETE request to "/posts/1"
    Then the response status code is 200
    And the response is an empty JSON object
