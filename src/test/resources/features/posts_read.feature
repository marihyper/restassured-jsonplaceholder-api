Feature: Reading posts
  As an API consumer
  I want to read posts from JSONPlaceholder
  So that I can display blog content to my users

  Background:
    Given the JSONPlaceholder API is available

  Scenario: Retrieve the full collection of posts
    When I send a GET request to "/posts"
    Then the response status code is 200
    And the response is a JSON array with 100 items
    And every item in the response has the field "id"
    And every item in the response has the field "title"

  Scenario: Retrieve a single post by id
    When I send a GET request to "/posts/1"
    Then the response status code is 200
    And the response field "id" equals the number 1
    And the response field "userId" equals the number 1
    And the response field "title" is not empty
    And the response matches the JSON schema "post-schema.json"

  Scenario: Requesting a post that does not exist returns 404
    When I send a GET request to "/posts/9999"
    Then the response status code is 404
    And the response is an empty JSON object

  Scenario: Filter posts by their author
    When I add the query parameter "userId" with value "1"
    And I send a GET request to "/posts"
    Then the response status code is 200
    And the response is a non-empty JSON array
    And every item in the response has "userId" equal to the number 1

  Scenario: Read the comments nested under a post
    When I send a GET request to "/posts/1/comments"
    Then the response status code is 200
    And the response is a non-empty JSON array
    And every item in the response has "postId" equal to the number 1
