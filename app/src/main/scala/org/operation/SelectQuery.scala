package org.operation

object SelectQuery {
  val records = "select * from trades where rtrim(lower(status)) = 'new' "
  val insert = "insert into trades(order_id, execution_id, symbol, quantity, venue, currency," +
                                    "account_id,side) values (?,?,?,?,?,?,?,?)"
}