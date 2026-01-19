package org.runner.steps

import io.cucumber.scala.{EN, ScalaDsl}
import org.scalatest.matchers.should.Matchers

class DatabaseConnectionSteps extends ScalaDsl with EN with Matchers {

  // Store configurations from feature file
  private var host: String = ""
  private var database: String = ""
  private var user: String = ""
  private var password: String = ""

  // Track connection status
  private var connected: Boolean = false
  private var errorMessage: String = ""

  // Capture configurations
  Given("database host is {string}") { (dbHost: String) =>
    host = dbHost
  }

  Given("database name is {string}") { (dbName: String) =>
    database = dbName
  }

  Given("database user is {string}") { (dbUser: String) =>
    user = dbUser
  }

  Given("database password is {string}") { (dbPassword: String) =>
    password = dbPassword
  }

  // Attempt connection
  When("I try to connect to the database") { () =>
    // Simulate connection logic
    if (host == "localhost" && user == "admin") {
      connected = true
      errorMessage = ""
    } else {
      connected = false
      errorMessage = "Connection failed"
    }
  }

  // Verify connection
  Then("connection should be successful") { () =>
    connected shouldBe true
  }

  Then("connection should fail") { () =>
    connected shouldBe false
  }

  Then("error should contain {string}") { (error: String) =>
    errorMessage should include (error)
  }
}