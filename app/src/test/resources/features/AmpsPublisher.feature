# src/test/resources/features/publishing/amps_publishing.feature
Feature: AMPS Message Publishing

  Background:
    Given an AMPS publisher instance
    And I am connected to AMPS server

  Scenario: Single message publish
    Given I have JSON data '{"id": 1, "status": "active"}'
    When I publish to topic "status.updates" with the JSON data
    Then the message should be published successfully
    And I should see confirmation message in logs

  Scenario: Bulk message publishing
    Given I have JSON data list
      | {"batch": 1, "count": 100} |
      | {"batch": 2, "count": 200} |
      | {"batch": 3, "count": 300} |
    When I publish each message to topic "batch.process"
    Then all 3 messages should be published successfully

  @negative
  Scenario: Publish without connection
    Given an AMPS publisher instance without connection
    And I have JSON data '{"test": "data"}'
    When I attempt to publish to topic "test.topic"
    Then it should throw an exception

  @negative
  Scenario: Publish with invalid topic
    Given I have JSON data '{"value": 42}'
    When I attempt to publish to empty topic
    Then it should throw an exception