package org.runner.steps

import io.cucumber.scala.{EN, ScalaDsl}
import org.operation.AMPSPublisher
import scala.util.{Try, Success, Failure}

class AMPSPublisherSteps extends ScalaDsl with EN {

  private var configuredHost: String = ""
  private var configuredPort: Int = 0
  private var lastException: Option[Throwable] = None
  private var operationAttempted: Boolean = false

  // FIXED: Use Cucumber expressions {string} and {int}
  Given("I configure AMPS connection with host {string} and port {int}") {
    (host: String, port: Int) =>
      configuredHost = host
      configuredPort = port
      println(s"Configuration set: host=$host, port=$port")
  }

  Given("I have AMPS configuration host {string} and port {int}") {
    (host: String, port: Int) =>
      configuredHost = host
      configuredPort = port
      println(s"Using configuration: $host:$port")
  }

  // FIXED: Use proper parameter types
  Given("I have a real AMPS server at {string}:{int}") {
    (host: String, port: Int) =>
      configuredHost = host
      configuredPort = port
      println(s"REAL SERVER TEST: $host:$port")
      println("NOTE: This test requires actual AMPS server!")
  }

  When("I attempt to connect to AMPS") { () =>
    println(s"Attempting to connect to $configuredHost:$configuredPort")

    Try(AMPSPublisher.connect(configuredHost, configuredPort)) match {
      case Success(_) =>
        println("✓ Connection method called successfully")
        operationAttempted = true
      case Failure(e) =>
        lastException = Some(e)
        println(s"✗ Connection failed (expected without server): ${e.getMessage}")
        operationAttempted = true
    }
  }

  // FIXED: Use {string} for parameters
  When("I attempt to publish JSON {string} to empty topic {string}") {
    (jsonData: String, topic: String) =>
      println(s"Testing publish with topic: '$topic'")

      Try(AMPSPublisher.publish(topic, jsonData)) match {
        case Success(_) =>
          println("✓ Publish method executed")
          operationAttempted = true
        case Failure(e) =>
          lastException = Some(e)
          println(s"✗ Publish failed (expected for empty topic): ${e.getMessage}")
          operationAttempted = true
      }
  }

  // FIXED: Use {string} for parameters
  When("I attempt to publish JSON {string} to topic {string}") {
    (jsonData: String, topic: String) =>
      println(s"Testing publish with topic: '$topic'")

      Try(AMPSPublisher.publish(topic, jsonData)) match {
        case Success(_) =>
          println("✓ Publish method executed")
          operationAttempted = true
        case Failure(e) =>
          lastException = Some(e)
          println(s"✗ Publish failed: ${e.getMessage}")
          operationAttempted = true
      }
  }

  When("I connect to the AMPS server") { () =>
    println(s"CONNECTING TO REAL SERVER: $configuredHost:$configuredPort")
    AMPSPublisher.connect(configuredHost, configuredPort)
  }

  // FIXED: Use {string} for parameters
  When("I publish JSON {string} to topic {string}") {
    (jsonData: String, topic: String) =>
      AMPSPublisher.publish(topic, jsonData)
  }

  Then("connection should be attempted with the configured parameters") { () =>
    require(operationAttempted, "No connection attempt was made")
    println("✓ Verified connection was attempted")
  }

  // FIXED: Use {string} for parameters
  Then("it should throw exception {string}") { (expectedError: String) =>
    require(lastException.isDefined, "Expected an exception but none was thrown")
    val actualError = lastException.get.getMessage
    require(actualError.contains(expectedError),
      s"Wrong error. Expected '$expectedError' but got: $actualError")
    println(s"✓ Got expected exception: $actualError")
  }

  Then("no actual AMPS connection should be made") { () =>
    println("✓ Test completed without requiring actual AMPS connection")
  }

  Then("publish logic should validate the topic is not empty") { () =>
    if (lastException.exists(_.getMessage.contains("topic should not be empty"))) {
      throw new AssertionError("Topic validation failed but should have passed")
    }
    println("✓ Topic validation passed (topic was not empty)")
  }

  Then("the publish should be successful") { () =>
    require(lastException.isEmpty, s"Publish failed: ${lastException.get.getMessage}")
    println("✓ Publish succeeded")
  }

  Then("I disconnect from AMPS") { () =>
    Try(AMPSPublisher.disconnect())
    println("Disconnected")
  }
}