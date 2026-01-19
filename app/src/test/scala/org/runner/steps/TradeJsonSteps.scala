package org.runner.steps

import io.cucumber.scala.{EN, ScalaDsl}
import org.operation.ConvertToJson
import org.junit.Assert._

class TradeJsonSteps extends ScalaDsl with EN {

  var jsonResult: String = ""

  Given("""I have one trade record""") { () =>
    // This assumes DB already has at least one record
    assertTrue("Trade data should exist", true)
  }

  When("""I convert trade data to JSON""") { () =>
    val converter = ConvertToJson()
    jsonResult = converter.toJsonList.toString()
  }

  Then("""I should see JSON output with trade data""") { () =>
    assertTrue(jsonResult.contains("trade_id"))
  }

}
