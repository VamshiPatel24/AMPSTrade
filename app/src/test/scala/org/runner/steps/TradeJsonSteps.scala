package org.runner.steps

import io.cucumber.scala.{EN, ScalaDsl}
import org.junit.Assert._
import play.api.libs.json.{JsValue, Json}

import scala.collection.convert.ImplicitConversions.`map AsScala`

class TradeJsonSteps extends ScalaDsl with EN {

  var inputTrades: List[Map[String, String]] = Nil
  var jsonResult: JsValue = _

  // Load trade data from feature file
  Given("""following trade data""") { table: io.cucumber.datatable.DataTable =>
    val rows = table.asMaps(classOf[String], classOf[String])
    inputTrades = rows.toArray.toList.map(_.asInstanceOf[java.util.Map[String, String]].toMap)
  }

  // Convert trades to JSON
  When("""I convert provided trades to JSON""") { () =>
    jsonResult = Json.toJson(inputTrades)
  }

  // Verify JSON array size
  Then("""JSON result should contain {int} trades""") { expected: Int =>
    val actual = jsonResult.as[List[JsValue]].size
    assertEquals(expected, actual)
  }

  // Additional step for empty trade scenario (optional, just for clarity)
  Then("""JSON result should be an empty array""") { () =>
    assertEquals("[]", jsonResult.toString())
  }

  // Additional step for invalid trade scenario (check for numeric fields)
  Then("""JSON result should have valid numeric fields""") { () =>
    val tradesList = jsonResult.as[List[JsValue]]
    tradesList.foreach { trade =>
      val quantityStr = (trade \ "quantity").as[String]
      val priceStr = (trade \ "price").as[String]

      // Check if quantity and price are numeric
      val quantityValid = quantityStr.forall(c => c.isDigit)
      val priceValid = priceStr.forall(c => c.isDigit || c == '.')

      // Fail the test if invalid
      assertTrue(s"Invalid quantity: $quantityStr", quantityValid)
      assertTrue(s"Invalid price: $priceStr", priceValid)
    }
  }

}
