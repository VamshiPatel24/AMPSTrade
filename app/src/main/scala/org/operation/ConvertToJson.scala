package org.operation

import play.api.libs.json.{JsValue, Json, Writes}

case class Trade(
                  trade_id: Int, order_id: String, execution_id: String, symbol: String,
                  side: String, quantity: Int, price: Double, trade_time: String, venue: String,
                  currency: String, account_id: String, broker_id: String, commission: Float,
                  tax: Float, gross_amount: Double, net_amount: Double, received_time: String,
                  status: String
                )

case class ConvertToJson() {
  private val trades: List[Trade] = Statements.getTradeData.map {
    row =>
      Trade(
        trade_id = if (row.head.toInt != null) row.head.toInt else 0, order_id = if (row(1) != null) row(1) else "",
        execution_id = if (row(2) != null) row(2) else "", symbol = if (row(3) != null) row(3) else "",
        side = if (row(4) != null) row(4) else "", quantity = if (row(5) != null) row(5).toDouble.toInt else 0,
        price = if (row(6) != null) row(6).toDouble else 0.0, trade_time = if (row(7) != null) row(7) else "",
        venue = if (row(8) != null) row(8) else "", currency = if (row(9) != null) row(9) else "",
        account_id = if (row(10) != null) row(10) else "", broker_id = if (row(11) != null) row(11) else "",
        commission = if (row(12) != null) row(12).toFloat else 0, tax = if (row(13) != null) row(13).toFloat else 0,
        gross_amount = if (row(14) != null) row(14).toDouble else 0.0, net_amount = if (row(15) != null) row(15).toDouble else 0.0,
        received_time = if (row(16) != null) row(16) else "", status = if (row(17) != null) row(17) else ""
      )
  }
  implicit val tradeWrites: Writes[Trade] = Json.writes[Trade]

  def toJsonList: JsValue = Json.toJson(trades)
}