package org.operation

import com.crankuptheamps.client.Client

object AMPSPublisher {
  private var client: Option[Client] = None

  def connect(host: String = "192.168.0.104", port: Int = 9007): Unit = {
    disconnect() // Clean up first
    val newClient = new Client("ScalaPublisher")
    newClient.connect(s"tcp://$host:$port/amps/json")
    newClient.logon()
    client = Some(newClient)
  }

  def publish(topic: String, jsonData: String): Unit = {
    if (topic.trim.isEmpty) {
      throw new IllegalArgumentException("topic should not be empty")
    }
    client match {
      case Some(c) => c.publish(topic, jsonData)
      case None => throw new IllegalStateException("Not connected to AMPS")
    }
  }

  def disconnect(): Unit = {
    client.foreach { c =>
      try { c.disconnect() } catch { case _: Exception => }
      try { c.close() } catch { case _: Exception => }
    }
    client = None
  }
}