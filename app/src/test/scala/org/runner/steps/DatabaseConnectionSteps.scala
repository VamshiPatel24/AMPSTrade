package org.runner.steps

import io.cucumber.scala.{EN, ScalaDsl}
import org.DBConnection.DBConnections
import org.scalatest.matchers.should.Matchers

import java.sql.{Connection, SQLException}

class DatabaseConnectionSteps extends ScalaDsl with EN with Matchers {

  private var connection: Connection = _
  private var exception: Throwable = _

  Given("""database configuration is valid""") { () =>
    // assume valid configuration
  }

  Given("""database configuration is invalid""") { () =>
    // assume invalid configuration
  }

  When("""application requests a database connection""") { () =>
    try {
      connection = DBConnections.getConnection
    } catch {
      case ex: Throwable => exception = ex
    }
  }

  Then("""database connection should be established""") { () =>
    connection should not be null
    connection shouldBe a [Connection]
  }

  Then("""connection should be open""") { () =>
    connection should not be null
    connection.isClosed shouldBe false
  }

  Then("""database connection should fail with exception""") { () =>
    exception should not be null
    exception shouldBe a [SQLException]
  }

  After("@database") { _ =>
    if (connection != null && !connection.isClosed) {
      try {
        connection.close()
      } catch {
        case e: SQLException => println(s"Error closing connection: ${e.getMessage}")
      }
    }
  }

}