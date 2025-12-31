package org.configuration

import com.typesafe.config.{Config, ConfigFactory}

object ConfigImplementation extends Configurations {

  override def loader: Config = ConfigFactory.load("app")

  override def config: Config = loader.getConfig("adapters")

  override def url: String = config.getString("url")

  override def databaseName: String = config.getString("databaseName")

  override def userName: String = config.getString("username")

  override def password: String = config.getString("password")

  override def encrypt: Boolean = config.getBoolean("encrypt")

  override def  loginTimeout: Int = config.getInt(" loginTimeout")

  override def trustServerCertificate: Boolean = config.getBoolean("trustServerCertificate")
}