@api
Feature: Tag API
  As an API consumer
  I want to get the list of tags from DummyAPI
  So that I can use them to filter posts

  @smoke @tag
  Scenario: Get list of tags
    When I request the list of tags
    Then the response status code should be 200
    And the response should match the "tag" schema
    And the tag list should not be empty
    And the response time should be less than 10000 ms

  @negative @tag @auth
  Scenario: Get list of tags without an app-id header
    When I request the list of tags without an app-id header
    Then the response status code should be 403
    And the response error should be "APP_ID_MISSING"
