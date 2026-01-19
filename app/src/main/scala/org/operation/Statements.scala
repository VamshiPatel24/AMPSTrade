package org.operation

import org.DBConnection.DBConnections

object Statements {

  def getData(): Boolean = {
    val stmt = DBConnections.getConnection.createStatement()
    val rs = stmt.executeQuery(SelectQuery.records)
    if (rs.next()) true else false

  }

  def getTradeData: List[List[String]] = {
    val stmt = DBConnections.getConnection.createStatement()
    val rs = stmt.executeQuery(SelectQuery.records)
    var list: List[List[String]] = List()
    while (rs.next) {
      var l: List[String] = List()
      for (i <- 1 to 18) {
        l = l :+ rs.getString(i)
      }
      list = list :+ l
    }
    list
  }
  def insertTrade(order_id: String, execution_id: String, symbol: String, quantity: Int,
                  venue: String, currency: String, account: String, side: String): Unit = {
    val con =  DBConnections.getConnection
   val ps =con.prepareStatement(SelectQuery.insert)
    ps.setString(1,order_id)
    ps.setString(2,execution_id)
    ps.setString(3,symbol)
    ps.setInt(4,quantity)
    ps.setString(5,venue)
    ps.setString(6,currency)
    ps.setString(7,account)
    ps.setString(8,side)
    ps.executeUpdate()
    con.commit()
    println("Trade inserted")
  }

}