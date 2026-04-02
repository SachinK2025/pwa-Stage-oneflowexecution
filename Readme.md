**PW\&A Automation Framework:**

A robust Behavior-Driven Development (BDD) test automation framework using Java, Maven, Cucumber, JUnit, Selenium and Selenide. The framework leverages the Page Object Model (POM) and Singleton design pattern, and integrates tools for comprehensive reporting and test management.

**Directory Structure Overview**

**src/test/java**  
🔹 demo.context                         \# Context and test environment  
🔹 demo.hooks                           \# Cucumber hooks (setup/teardown)  
🔹 demo.helper                           \# Reusable utilities and helpers  
🔹 demo.page                             \# Page Object classes  
🔹 demo.steps                            \# Cucumber step definitions  
🔹 demo.services                        \# Preconditions/service layer  
🔹 demo.new\_runner                  \# JUnit test runners

**src/test/resources**  
📁 features                                \# Gherkin feature files  
📁 documents                           \# Test data and documentation  
📃 allure.properties                   \# Allure report configuration  
📃 junit-platform.properties       \# JUnit settings  
📃 logback.xml                          \# Logging configuration

**Prerequisites**

Ensure the following software and tools are installed on your system.

| Tool	  | Version |
| :---- | :---- |
| Java (JDK) | 17 |
| Maven | 3.2.1 |
| Selenium | 4.15.0 |
| Selenide | 7.5.1 |
| Cucumber | 7.20.1 |
| WebDriverManager | 5.9.2 |
| Allure Report	   | 2.30.0 |
| Extent Report | 4.0.9 |
| JUnit | 5.11.3 |

 **IDE Recommendations**

IntelliJ IDEA  
[https://www.jetbrains.com/idea/download/?ysclid=ld3rtb8o31550716014\&section=windows\#section=windows](https://www.jetbrains.com/idea/download/?ysclid=ld3rtb8o31550716014&section=windows#section=windows)

Eclipse IDE

[https://www.eclipse.org/downloads/packages/release](https://www.eclipse.org/downloads/packages/release)

Java (JDK) 

[https://www.oracle.com/in/java/technologies/downloads/\#java17](https://www.oracle.com/in/java/technologies/downloads/#java17)

**Setup Instructions**

1. Clone the Repository  
2. git clone “[https://your-repo-url.git](https://your-repo-url.git)”  //Project repository

          Command- cd “projectlocation”

3. Build & Execute Tests

          Command- mvn clean install     //Execute the project

4. Generate Allure Report

          Command- allure serve target/allure-results

**Supported Test Scenarios**

* UI Regression

* Smoke and Sanity tests

* Environment-based test execution (DEV/QA/PROD)

**Running Tests**

To execute the test suite:

Navigate to:  
src/test/java → demo.new\_runner → CucumberTest.java → Right Click → Run as JUnit Test

**Sample Runner Class example**

@Suite  
@IncludeEngines("cucumber")  
@SelectClasspathResource("features")  
@ConfigurationParameter(key \= Constants.GLUE\_PROPERTY\_NAME, value \= "demo/steps, demo/hooks")  
@ConfigurationParameter(key \= Constants.FILTER\_TAGS\_PROPERTY\_NAME, value \= "@TagsName")  
@ConfigurationParameter(key \= Constants.EXECUTION\_DRY\_RUN\_PROPERTY\_NAME, value \= "false")  
@ConfigurationParameter(key \= Constants.PLUGIN\_PROPERTY\_NAME, value \=   
  "pretty, io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm, json:target/cucumber-reports/CucumberTestReport.json")  
public class CucumberTest {}

**Example Feature File**

@login @regression @smoke @fullRegression  
Feature: Login to Tax Beacon

  @LogIntoTaxBeaconLabel  
  Scenario: Validate login label  
    Given user is on the login page of Tax Beacon system  
    Then Verify "Log In to Tax Beacon" label is available

**Step Definition Example**

public class LoginStepDef {  
  LoginPage loginPage \= new LoginPage();

  @Given("user is on the login page of Tax Beacon system")  
  public void navigateToLogin() {  
    Driver.getDriver().get(Config.getProperty("url"));  
  }

  @Then("Verify {string} label is available")  
  public void verifyLabel(String expectedLabel) {  
    Assert.assertEquals(expectedLabel, loginPage.logInToTaxBeaconLabel.getText());  
  }  
}

**Reporting**

Allure: Interactive HTML reports – target/allure-results

JUnit XML: Standard test reports – target/surefire-reports/

**Utilities & Configurations**

Logging: logback.xml

Test File and Data: CSV/Docs inside src/test/resources/documents

Environment configs: configuration.properties

**Contributors**

1. Nitin Katiyar  
2. Nayan Akojwar

