@api
Feature: User management API
  As an API consumer
  I want to create, read, update and delete users through DummyAPI
  So that I can make sure the user endpoints behave as documented

  @smoke @create
  Scenario: Create a new user with valid data
    When I create a user with a unique email
    Then the response status code should be 200
    And the response should match the "user" schema
    And the user in the response should match the request data

  @smoke @read
  Scenario: Get user by ID
    Given a user exists
    When I request the user by ID
    Then the response status code should be 200
    And the response should match the "user" schema
    And the response should contain the same user ID
    And the user in the response should match the request data
    And the response time should be less than 10000 ms

  @update
  Scenario: Update the name of an existing user
    Given a user exists
    When I update the user's first name to "Budi" and last name to "Santoso"
    Then the response status code should be 200
    And the response should match the "user" schema
    And the response should contain the same user ID
    And the response should contain the updated name "Budi" and "Santoso"

  @delete
  Scenario: Delete an existing user
    Given a user exists
    When I delete the user
    Then the response status code should be 200
    And the response should match the "deleted-user" schema
    And the response should contain the same user ID
    When I request the user by ID
    Then the response status code should be 404
    And the response error should be "RESOURCE_NOT_FOUND"

  @negative @create
  Scenario Outline: Create a user with a missing required field
    When I create a user without the "<field>" field
    Then the response status code should be 400
    And the response should match the "error" schema
    And the response error should be "BODY_NOT_VALID"

    Examples:
      | field     |
      | firstName |
      | lastName  |
      | email     |

  @negative @create
  Scenario: Create a user with an email that is already used
    Given a user exists
    When I create another user with the same email
    Then the response status code should be 400
    And the response error should be "BODY_NOT_VALID"

  @negative @read
  Scenario Outline: Get a user with an ID that cannot be used
    When I request a user with ID "<id>"
    Then the response status code should be <status>
    And the response should match the "error" schema
    And the response error should be "<error>"

    Examples:
      | id                       | status | error              |
      | abc                      | 400    | PARAMS_NOT_VALID   |
      | 000000000000000000000000 | 404    | RESOURCE_NOT_FOUND |

  @negative @auth
  Scenario: Request without an app-id header
    When I request the user with ID "60d0fe4f5311236168a109ca" without an app-id header
    Then the response status code should be 403
    And the response error should be "APP_ID_MISSING"

  @negative @auth
  Scenario: Request with an invalid app-id
    When I request the user with ID "60d0fe4f5311236168a109ca" using the app-id "invalid-app-id"
    Then the response status code should be 403
    And the response error should be "APP_ID_NOT_EXIST"
