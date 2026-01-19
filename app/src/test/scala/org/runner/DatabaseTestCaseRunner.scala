package org.runner

import io.cucumber.junit.{Cucumber, CucumberOptions}
import org.junit.runner.RunWith

@RunWith(classOf[Cucumber])
@CucumberOptions(
  features = Array("src/test/resources/features/AmpsPublisher.feature"),
  glue = Array("org.runner.steps"),  // Fixed: Changed from org.example.bdd.steps
  plugin = Array(
    "pretty",
    "html:target/cucumber-report.html",
    "json:target/cucumber-report.json"
  ),
  monochrome = true
)
class DatabaseTestCaseRunner