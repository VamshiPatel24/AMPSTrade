Feature: Database Connection
  As an application
  I need to connect to the database
  So that I can perform database operations

  Scenario: Successful database connection
    Given database configuration is valid
    When application requests a database connection
    Then database connection should be established

  Scenario: Failed database connection
    Given database configuration is invalid
    When application requests a database connection
    Then database connection should fail with exception