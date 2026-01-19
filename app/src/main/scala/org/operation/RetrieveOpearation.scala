package org.operation

import org.DBConnection.DBConnections
import org.slf4j.LoggerFactory
import play.api.libs.json.{JsValue, Json}
import java.sql.SQLException

object RetrieveOperation extends App {

  private val logger = LoggerFactory.getLogger(getClass)
   if (DBConnections.getConnection != null) {

    logger.info("Connection Established")

    AMPSPublisher.connect()
     while(true) {
       if (Statements.getData) {
         Thread.sleep(20000)
         val js: JsValue = ConvertToJson().toJsonList
         val prettyJson = Json.prettyPrint(js)
         AMPSPublisher.publish("trades.raw", prettyJson)
       }
     }
  }
   else throw new SQLException("Connection not established")
}