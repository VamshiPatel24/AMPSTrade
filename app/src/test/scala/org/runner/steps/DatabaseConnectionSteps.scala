package org.runner.steps

import io.cucumber.scala.{EN, ScalaDsl}
import org.DBConnection.DBConnections
import org.junit.Assert._
import org.mockito.ArgumentMatchers.any
import org.mockito.Mockito._

import java.sql.{Connection, DriverManager}

class MockDBConnectionSteps extends ScalaDsl with EN {

  var connection: Connection = _

  Given("""database configuration is available""") { () =>
    assertTrue(true)
  }

  When("""I request a database connection""") { () =>

    // MOCK JDBC CONNECTION
    val mockConnection = mock(classOf[Connection])

    // MOCK DRIVER MANAGER
    mockStatic(classOf[DriverManager])
    when(DriverManager.getConnection(any[String])).thenReturn(mockConnection)

    connection = DBConnections.getConnection
  }

  Then("""connection should be established successfully""") { () =>
    assertNotNull(connection)
  }

  Then("""connection object should not be null""") { () =>
    assertNotNull(connection)
  }

}
