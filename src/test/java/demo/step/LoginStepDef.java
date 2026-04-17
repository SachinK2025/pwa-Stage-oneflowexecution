package demo.step;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import demo.new_helper.SelenideElementActions;
import demo.new_util.EnvReader;
import demo.page.LoginPage;
import demo.page.UsersPage;
import demo.page.ViewUserDetailsPage;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;

public class LoginStepDef {
    LoginPage loginPage = new LoginPage();
    UsersPage usersPage = new UsersPage();
    ViewUserDetailsPage viewUserDetailsPage = new ViewUserDetailsPage();
    SelenideElementActions actions = new SelenideElementActions();

    public LoginStepDef() {}

 /*   @Given("user is on the login page of Tax Beacon system")
    public void userIsOnTheLoginPageOfTaxBeaconSystem() {

        String url = "https://qa.ctitechnology.com/login";
        String url = "https://stage.ctitechnology.com/login";
        Selenide.open(url);
        System.out.println(url);
    }
*/
    @Given("user is on the login page of Tax Beacon system")
    public void userIsOnTheLoginPageOfTaxBeaconSystem() {
//        String baseUrl = EnvReader.getEnv("LOCAL_APPLICATION_BASE_URL");
     //   Selenide.open(baseUrl + "login");
         // Selenide.open("https://qa.ctitechnology.com/login");// QA envirnment
        Selenide.open("https://stage.ctitechnology.com/login");
     //   System.out.println("Opened URL for environment: " + baseUrl);
    }


    @Then("Verify {string} label is available")
    public void verify_label_is_available(String loginLabel) {
        Assertions.assertEquals(loginLabel, loginPage.logInToTaxBeaconLabel.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify {string} button is on the page")
    public void verify_button_is_on_the_page(String string) {
        Assertions.assertTrue(loginPage.logInButton.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("Verify {string} button text is on the page")
    public void verify_button_text_is_on_the_page(String loginText) {
        System.out.println(loginPage.logInButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
        Assertions.assertEquals(loginText, loginPage.logInButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Click on login button")
    public void click_on_login_button(){
        actions.click(loginPage.logInButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Microsoft login page appeared")
    public void microsoft_login_page_appeared() {
        Assertions.assertTrue(loginPage.microsoftLabel.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("Enter correct username")
    public void enter_correct_username() {
       // actions.input(loginPage.mCusernameInputBox.shouldBe(visible, Duration.ofSeconds(15)), EnvReader.getEnv("USERNAME"));
    	// actions.input(loginPage.mCusernameInputBox.shouldBe(visible, Duration.ofSeconds(15)), "nakojwar@tax-beacon.com");//QA
        actions.input(loginPage.mCusernameInputBox.shouldBe(visible, Duration.ofSeconds(15)), "nshah@tax-beacon.com");//stage
        actions.click(loginPage.mCusernameNextButton.shouldBe(clickable, Duration.ofSeconds(15)));

    }

    @Then("Enter correct password")
    public void enter_correct_password() {
     //   actions.input(loginPage.mCpasswordInputBox.shouldBe(visible, Duration.ofSeconds(15)), EnvReader.getEnv("PASSWORD"));
    	actions.input(loginPage.mCpasswordInputBox.shouldBe(visible, Duration.ofSeconds(15)), "Taxbeacon@12");//QA
        actions.input(loginPage.mCpasswordInputBox.shouldBe(visible, Duration.ofSeconds(15)), "Intel@2o259999");
    }

    @Then("Click on submit button")
    public void click_on_submit_button() {
        actions.click(loginPage.mCSignInButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Click on yes button")
    public void click_on_yes_button() {
        actions.click(loginPage.mCYesButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Click on secure Next button")
    public void click_on_secure_Next_button() {
        actions.click(loginPage.secureNextButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("click on MS authenticator next button")
    public void click_on_MS_authenticator_next_button() {
        actions.click(loginPage.authNextButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on Next")
    public void click_on_Next() {
        if (loginPage.mCNextButton.isDisplayed()) {
            actions.click(loginPage.mCNextButton);
        }
    }

    @When("Click on skip for 14 days link")
    public void Click_on_skip_for_14_days_link() {
        actions.click(loginPage.skipForForTeenDays.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("user enters incorrect username")
    public void user_enters_incorrect_username() {
//        actions.input(loginPage.mCusernameInputBox.shouldBe(visible, Duration.ofSeconds(15)), EnvReader.getEnv("INCORRECT_USERNAME"));
    	
    	actions.input(loginPage.mCusernameInputBox.shouldBe(visible, Duration.ofSeconds(15)),"test@gmail.com");
    }

    @Then("the warning message {string} about not correct username is shown")
    public void the_warning_message_about_not_correct_username_is_shown(String errorMessage) {
        System.out.println(loginPage.mCUsernameErrorMessage.shouldBe(visible, Duration.ofSeconds(15)).getText());
        Assertions.assertEquals(errorMessage, loginPage.mCUsernameErrorMessage.getText());
    }

    @Then("the warning message {string} about not correct password is shown")
    public void the_warning_message_about_not_correct_password_is_shown(String errorMessage) {
        System.out.println(loginPage.mCPasswordErrorMessage.shouldBe(visible, Duration.ofSeconds(15)).getText());
        Assertions.assertEquals(errorMessage, loginPage.mCPasswordErrorMessage.getText());
    }

    @When("user enters incorrect password")
    public void user_enters_incorrect_password() {
   //   actions.input(loginPage.mCpasswordInputBox.shouldBe(visible, Duration.ofSeconds(15)), EnvReader.getEnv("INCORRECT_PASSWORD"));
        actions.input(loginPage.mCpasswordInputBox.shouldBe(visible, Duration.ofSeconds(15)), "dhjghdhhdygh");

    }

    @Then("Verify user on Tax Beacon Page")
    public void verifyUserOnTaxBeaconPage() {
        Assertions.assertEquals("Tax Beacon", WebDriverRunner.getWebDriver().getTitle());
    }


    @Then("capture login date and timestamp in logs in UTC format")
    public void capture_login_date_and_timestamp_in_logs_in_UTC_format() {
        String expectedTime = "";
        String actualTime = "";
        for (SelenideElement user : usersPage.listOfRows)
            if (user.getText().contains("cucumber")) {
                actions.click(user);
                WebElement time = viewUserDetailsPage.time;
                String expectedDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                String actualDate = time.getText();
                expectedTime = LocalTime.now().minusHours(2).format(DateTimeFormatter.ofPattern("h:mm:ss a"));
                actualTime = time.getText();
                String expected = expectedDate.trim();
                String actual = time.getText().trim();
                System.out.println("expected " + expected);
                System.out.println("actual " + actual.substring(12, 22));
                Assertions.assertEquals(expected, actual.substring(12, 22));
            } else {
                System.out.println(actualTime);
            }
    }

    @Given("user tries to open some Tax Beacon page via direct link")
    public void userTriesToOpenSomeTaxBeaconPageViaDirectLink() {
       // Selenide.open(EnvReader.getEnv("DIRECT_URL"));
        Selenide.open("https://pwaqa.ctitechnology.com/profile");
        }


    @Then("Verify user on {string} Page")
    public void verifyUserOnPage(String taxBeacon) {
        Assertions.assertEquals(taxBeacon, WebDriverRunner.getWebDriver().getTitle());
    }

    @When("Enter username")
    public void enter_username() {
        actions.input(loginPage.emailInputBox.shouldBe(visible, Duration.ofSeconds(15)), EnvReader.getEnv("USERNAME"));
    }

    @When("Enter password")
    public void enter_password() {
        actions.input(loginPage.passwordInputBox.shouldBe(visible, Duration.ofSeconds(15)), EnvReader.getEnv("PASSWORD"));
    }

    @When("Click on Tax beacon login button")
    public void click_on_Tax_beacon_login_button() {
        actions.click(loginPage.signInButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("User logins with limited permissions")
    public void loginUserWithLimitedPermissions() {
        userIsOnTheLoginPageOfTaxBeaconSystem();
        click_on_login_button();

        // Enter Email And Password
        actions.input(loginPage.emailInputBox.shouldBe(
                        visible, Duration.ofSeconds(15)),
                EnvReader.getEnv("USERNAME_WITH_LIMITED_PERMISSIONS")
        );
        actions.input(loginPage.passwordInputBox.shouldBe(
                        visible, Duration.ofSeconds(15)),
                EnvReader.getEnv("PASSWORD_WITH_LIMITED_PERMISSIONS")
        );

        // Click on Tax beacon sign in button
        actions.click(loginPage.signInButtonTenant.shouldBe(
                clickable, Duration.ofSeconds(15))
        );



    }
}
