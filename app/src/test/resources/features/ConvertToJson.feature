# src/test/resources/features/trade_json_simple.feature
Feature: Trade to JSON Conversion - Simple Test
  Simple test to verify basic JSON conversion works

  Scenario: Convert single trade to JSON
    Given I have one trade record
    When I convert trade data to JSON
    Then I should see JSON output with trade data