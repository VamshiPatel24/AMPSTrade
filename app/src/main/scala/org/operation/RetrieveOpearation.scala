package org.operation

import org.DBConnection.DBConnections
import org.slf4j.LoggerFactory
import play.api.libs.json.{JsValue, Json}
import java.sql.SQLException

object RetrieveOperation extends App {

  val logger = LoggerFactory.getLogger(getClass)
   if (DBConnections.getConnection != null) {

    logger.info("Connection Established")
    val js: JsValue = ConvertToJson().toJsonList
    val prettyJson = Json.prettyPrint(js)
    AMPSPublisher.connect()
     while(true) {
       Thread.sleep(5000)
       AMPSPublisher.publish("trades.raw", prettyJson)
     }
  }
   else throw new SQLException("Connection not established")
}