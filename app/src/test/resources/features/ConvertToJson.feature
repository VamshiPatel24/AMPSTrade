Feature: Convert sample trades to JSON

  Scenario: Convert given trades to JSON
    Given following trade data
      | trade_id | order_id | execution_id | symbol | side | quantity | price | trade_time | venue | currency | account_id | broker_id | commission | tax | gross_amount | net_amount | received_time | status |
      | 101      | ORD1     | EXE1         | AAPL   | BUY  | 10       | 150.5 | 10:00      | NYSE  | USD      | ACC1       | BRK1      | 1.5        | 0.5 | 1505.0       | 1503.0     | 10:01         | DONE   |
      | 102      | ORD2     | EXE2         | MSFT   | SELL | 5        | 200.0 | 11:00      | NASDAQ| USD      | ACC2       | BRK2      | 2.0        | 1.0 | 1000.0       | 997.0      | 11:02         | DONE   |
    When I convert provided trades to JSON
    Then JSON result should contain 2 trades

  Scenario: Convert empty trade list to JSON
    Given following trade data
      | trade_id | order_id | symbol | side | quantity | price |
    When I convert provided trades to JSON
    Then JSON result should contain 0 trades

  Scenario: Fail scenario with invalid trade values
    Given following trade data
      | trade_id | order_id | symbol | side | quantity | price |
      | ABC      | ORD1     | AAPL   | BUY  | XYZ      | ABC   |
    When I convert provided trades to JSON
    Then JSON result should contain 1 trades
