# src/test/resources/features/DatabaseConnection.feature
Feature: Database Connection Tests

  Scenario: Successful connection
    Given database host is "localhost"
    And database name is "TestDB"
    And database user is "admin"
    And database password is "password123"
    When I try to connect to the database
    Then connection should be successful

  Scenario: Failed connection with wrong host
    Given database host is "wrong-host"
    And database name is "TestDB"
    And database user is "admin"
    And database password is "password123"
    When I try to connect to the database
    Then connection should fail
    And error should contain "Connection failed"