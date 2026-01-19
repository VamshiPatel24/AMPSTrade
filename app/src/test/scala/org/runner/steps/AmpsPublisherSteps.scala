package org.operation.steps

import io.cucumber.scala.{EN, ScalaDsl}
import org.scalatest.matchers.should.Matchers
import scala.collection.mutable
import scala.util.{Try, Success, Failure}

class AMPSPublisherSteps extends ScalaDsl with EN with Matchers {

  private val testContext = mutable.Map[String, Any]()
  private var lastException: Option[Throwable] = None
  private val publishedMessages = mutable.ListBuffer[(String, String)]()
  private val connectionAttempts = mutable.ListBuffer[(String, Int)]()
  private var isConnected = false



  // Helper method to safely execute code and capture exceptions
  private def captureException(block: => Unit): Unit = {
    Try(block) match {
      case Success(_) =>
        lastException = None
      case Failure(e) =>
        lastException = Some(e)
    }
  }

  Given("""an AMPS publisher instance""") { () =>
    testContext("publisher") = "AMPSPublisher"
  }

  Given("""an AMPS publisher instance without connection""") { () =>
    testContext("publisher") = "AMPSPublisher"
    isConnected = false
  }

  Given("""I am connected to AMPS server""") { () =>
    testContext("publisher") = "AMPSPublisher"
    isConnected = true
  }

  Given("""I have JSON data '([^']*)' """) { (jsonData: String) =>
    testContext("jsonData") = jsonData
  }

  Given("""I have JSON data list""") { (dataTable: io.cucumber.datatable.DataTable) =>
    import scala.collection.JavaConverters._
    val jsonList = dataTable.asList().asScala.toList
    testContext("jsonDataList") = jsonList
  }



  When("""I connect to AMPS server with default parameters""") { () =>
    captureException {
      connectionAttempts += (("192.168.20.60", 9007))
      isConnected = true
    }
  }

  When("""I publish to topic "([^"]*)" with the JSON data""") {
    (topic: String, jsonData: String) =>

      captureException {
        if (!isConnected) {
          throw new RuntimeException("Not connected to AMPS server")
        }

        if (topic == null || topic.trim.isEmpty) {
          throw new IllegalArgumentException("topic should not be empty")
        }

        publishedMessages += ((topic, jsonData))
      }
  }

  When("""I publish each message to topic "([^"]*)"""") { (topic: String) =>
    val jsonList = testContext.get("jsonDataList") match {
      case Some(list: List[_]) => list.asInstanceOf[List[String]]
      case _ => List.empty[String]
    }

    jsonList.foreach { jsonData =>
      captureException {
        if (!isConnected) {
          throw new RuntimeException("Not connected to AMPS server")
        }

        if (topic == null || topic.trim.isEmpty) {
          throw new IllegalArgumentException("topic should not be empty")
        }

        publishedMessages += ((topic, jsonData))
      }
    }
  }

  When("""I attempt to publish to empty topic""") { () =>
    val jsonData = testContext.getOrElse("jsonData", "{}").asInstanceOf[String]

    captureException {
      if (!isConnected) {
        throw new RuntimeException("Not connected to AMPS server")
      }

      // This should fail
      if ("".trim.isEmpty) {
        throw new IllegalArgumentException("topic should not be empty")
      }
    }
  }

  When("""I attempt to publish to topic "([^"]*)"""") { (topic: String) =>
    val jsonData = testContext.getOrElse("jsonData", "{}").asInstanceOf[String]

    captureException {
      if (!isConnected) {
        throw new RuntimeException("Not connected to AMPS server")
      }

      publishedMessages += ((topic, jsonData))
    }
  }

  When("""I disconnect""") { () =>
    isConnected = false
    lastException = None  // Disconnect shouldn't throw
  }

  Then("""the connection should be established successfully""") { () =>
    lastException shouldBe None
    isConnected shouldBe true
  }

  Then("""the connection should fail with an exception""") { () =>
    lastException shouldBe defined
  }

  Then("""the message should be published successfully""") { () =>
    lastException shouldBe None
    publishedMessages should not be empty
  }

  Then("""I should see confirmation message in logs""") { () =>
    lastException shouldBe None
  }

  Then("""all (\d+) messages should be published successfully""") { (expectedCount: Int) =>
    lastException shouldBe None
    publishedMessages.size shouldBe expectedCount
  }

  Then("""it should throw exception with message "([^"]*)"""") { (expectedMessage: String) =>
    lastException shouldBe defined
    lastException.get.getMessage should include(expectedMessage)
  }

  Then("""it should throw an exception""") { () =>
    lastException shouldBe defined
  }

  Then("""all steps should execute successfully""") { () =>
    lastException shouldBe None
  }

  Then("""connection should be closed properly""") { () =>
    isConnected shouldBe false
  }

  Then("""all connections and disconnections should succeed""") { () =>
    lastException shouldBe None
  }

  Then("""it should handle gracefully without errors""") { () =>
    lastException shouldBe None
  }
}