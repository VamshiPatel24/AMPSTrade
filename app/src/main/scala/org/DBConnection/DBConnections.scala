package org.DBConnection

import org.configuration.ConfigImplementation
import java.sql.{Connection, DriverManager}

object DBConnections {
  private val url = s"${ConfigImplementation.url}; databaseName=${ConfigImplementation.databaseName}; " +
                    s"user = ${ConfigImplementation.userName}; password= ${ConfigImplementation.password}; " +
                     s"encrypt=${ConfigImplementation.encrypt}; trustServerCertificate=${ConfigImplementation.trustServerCertificate};" +
                      s"loginTimeout=${ConfigImplementation.loginTimeout}; "

  def getConnection: Connection = DriverManager.getConnection(url)
}
