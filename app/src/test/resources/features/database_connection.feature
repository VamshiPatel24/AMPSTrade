Feature: Database Connection

  Scenario: Verify database connection is successful
    Given database configuration is available
    When I request a database connection
    Then connection should be established successfully

#  Scenario: Verify connection is not null
#    Given database configuration is available
#    When I request a database connection
#    Then connection object should not be null
