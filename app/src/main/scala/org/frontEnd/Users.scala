package org.frontEnd

import akka.actor.ActorSystem
import akka.http.scaladsl.Http
import akka.http.scaladsl.server.Directives._
import org.operation.Statements
import scala.concurrent.Await
import scala.concurrent.duration._
import scala.util.Random

object Users extends App {

  private val random = new Random()
  implicit val system = ActorSystem("trade-collector")

  import system.dispatcher

private  val orderid = "ORD" + (random.nextInt(90000) + 1000)
  private val executionid = "EXE" + (random.nextInt(90000) + 1000)
  private val route =  path("submit-trade") {
      post {
        formFields("symbol", "quantity".as[Int], "venue", "currency", "account", "side") {
          (symbol, quantity, venue, currency, account, side) =>

            dataReceived = true

            println(s"Symbol: $symbol")
            println(s"Quantity: $quantity")
            println(s"Venue: $venue")
            println(s"Currency: $currency")
            system.scheduler.scheduleOnce(1.second) {
              Statements.insertTrade(orderid, executionid, symbol, quantity, venue, currency, account, side)

              system.terminate()
              println(" Server stopped.")
              sys.exit(0)
            }
            complete("Data received. Server stopping...")

        }

      }

    }
private var dataReceived = false

  Http().newServerAt("localhost", 8080).bind(route)

  println("⏳ Server running. Submit form to: http://localhost:8080/submit-trade")
  Await.result(system.whenTerminated, Duration.Inf)
}