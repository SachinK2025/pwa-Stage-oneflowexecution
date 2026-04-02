# tb-qa
qa team
# TaxBeacon QA Automation

A Behavior Driven Development framework which uses Page Object Model and Singleton design pattern
These instructions will get you a copy of the project up and running on your local machine for development and testing purposes.

--Prerequisites

# BDD Testing Framework tools

1. Github.com
2. Maven	 
3. Java	                 version 11.0.12
4. Selenium	             version 3.141.59
5. Rest Assured	         version 4.2.0
6. Jackson	             version      2.10.0
7. Cucumber version      4.2.0
8. WebdriverManager      version 3.8.0
9. Extend Report	     version 4.0.9
10. JDBC
	 
 You need to have following software(s)/tools installed in your machine
# Installing Local Testing tools:
№ 	Name					Links 
1. 	Postman	                       		https://www.postman.com/downloads/
2. 	SQL Service Management Studio		https://learn.microsoft.com/en-us/sql/ssms/download-sql-server-management-studio-ssms?view=sql-server-ver16
3. 	Intellij IDE	               		https://www.jetbrains.com/idea/download/?ysclid=ld3rtb8o31550716014#section=windows
4. 	Java (JDK)	               		https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html

 
# List of tags and US:
-- @smoke test executes every morning on QA env.

1. Login
2. LogOut
3. ListOfUsers

-- @regression: Will run every deployment

1. 	Create New User
2. 	Filtering user list – custom filter creation
3. 	List of Users
4. 	Login
5. 	Log Out
6. 	View User details

-- @fullRegression test will be executed on QA and Stage env after every deployment.
All test cases


# Running the tests
Once you pull the project. Navigate to folder src/test/java->TestRunner_Smokes->Run as Junit Test
Break down into tests
The above test when run as junit, initially it will read the annotation @RunWith(Cucumber.class), then will read the options that re provided in @CucumberOptions annotation. Options defined @CucumberOptions annotation are very important as these options will define

1. what features to choose
2. location of the stepdefintion(s)
3. what tags to include
4. report generation plug-ins if any


--For example: All I'm doing here is asking junit to run the test with below mentioned annotations and options


# Runner class example:

1. @RunWith(Cucumber.class)
2. @CucumberOptions(
3.        plugin = {"html:target/cucumber-reports",
4.                 "json:target/cukesreport.json"},
5.         features = {"src/test/resources/features"},
6.         glue = "step_def",
7.         dryRun = false,
8.         tags = "@fullRegression"
9.         )
10.         public class  Runner {
11.         @AfterClass
12.         public static void fail()
13.          {
14.          ExtentReport.endReport();
15.          }
16.          }


1. Now JVM will look for a feature file compesing features located at "src/test/resources/functionalTests"
2. Every step in a feature requires a corresponding step definition file. That's what glue in the above "CucumberOptions" define. It is telling that all step definitions are located at "stepDefinitions"(which is a package located in src/test/java)

#  Feature File Example: 
3. @login @regression @smoke @fullRegression
4. Feature: Login to website
5. @LogIntoTaxBeaconLabel
6. Scenario: Log In to Tax Beacon Label
7. Given user is on the login page of Tax Beacon system
8. Then Verify "Log In to Tax Beacon" label is available

# Step Definition Example:

1. package step_def;
2. import cucumber.api.java.en.Given;
3. import cucumber.api.java.en.Then;
4. import cucumber.api.java.en.When;
5. import org.junit.Assert;
6. import org.openqa.selenium.WebElement;
7. import pages.LoginPage;
8. import pages.UsersPage;
9. import pages.ViewUserDetailsPage;
10. import utilities.Config;
11. import utilities.Driver;
12. import utilities.Wait;
13. import java.time.LocalDate;
14. import java.time.LocalTime;
15. import java.time.format.DateTimeFormatter;
16. 
16. public class LoginStepDef {
17.  LoginPage loginPage = new LoginPage();
18.  UsersPage usersPage = new UsersPage();
19. 
19.   @Given("user is on the login page of Tax Beacon system")
20.   public void user_is_on_the_login_page_of_Tax_Beacon_system() {
21.   Driver.getDriver().get(Config.getProperty("url"));
22.    }
23.     @Then("Verify {string} label is available")
24.     public void verify_label_is_available(String loginLabel) {
25.     Assert.assertEquals(loginLabel, loginPage.logInToTaxBeaconLabel.getText() );
26.     }



# Author: 
Zhazgul Omurbekova


