package org.configuration

import com.typesafe.config.Config

trait Configurations {

  def loader: Config

  def config: Config

  def url: String

  def databaseName: String

  def userName: String

  def password: String

  def encrypt: Boolean

  def trustServerCertificate: Boolean

  def loginTimeout: Int
}
