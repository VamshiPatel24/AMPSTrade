package org.operation

import com.crankuptheamps.client.Client

object AMPSPublisher {

  private val client = new Client("ScalaPublisher")

  def connect(host: String = "192.168.20.111", port: Int = 9007): Unit = {
    client.connect(s"tcp://$host:$port/amps/json")
    client.logon()
  }

  def publish(topic: String, jsonData: String): Unit = {
    if(!topic.trim.isEmpty) {
      client.publish(topic, jsonData)
      println(s"✔ Published JSON to AMPS topic '$topic'")
    }
    else throw new Exception("topic should not be empty")
  }

  def disconnect(): Unit = {
    client.disconnect()
    client.close()
  }
}