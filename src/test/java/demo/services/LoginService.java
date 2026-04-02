package demo.services;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import demo.new_helper.SelenideElementActions;
import demo.page.LoginPage;
import java.time.Duration;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;

public class LoginService {
    private final String baseUrl;

    LoginPage loginPage;

    SelenideElementActions actions;

    public LoginService() {
        this.baseUrl = "https://pwatcp.ctitechnology.com/";
        this.loginPage = new LoginPage();
        this.actions = new SelenideElementActions();
    }

    public void login() {
//      Selenide.open(baseUrl + "login");
        Selenide.open("https://pwatcp.ctitechnology.com/login");
        WebDriverRunner.getWebDriver().manage().window().maximize();
        System.out.println("Opened URL for environment: " + baseUrl);
        actions.click(loginPage.logInButton.shouldBe(
                clickable, Duration.ofSeconds(15))
        );
//        actions.input(loginPage.emailInputBox.shouldBe(
//                visible,Duration.ofSeconds(20)),
//                EnvReader.getEnv("USERNAME_FOR_TAX_BEACON_2")
//        );
        
        actions.click(loginPage.signInButton.shouldBe(clickable, Duration.ofSeconds(15)));

   	    actions.input(loginPage.mCusernameInputBox.shouldBe(visible, Duration.ofSeconds(15)), "NAkojwar@tax-beacon.com");
        actions.click(loginPage.mCusernameNextButton.shouldBe(clickable, Duration.ofSeconds(15)));

    	actions.input(loginPage.mCpasswordInputBox.shouldBe(visible, Duration.ofSeconds(15)), "Taxbeacon@12");
    	
        actions.click(loginPage.mCSignInButton.shouldBe(clickable, Duration.ofSeconds(15)));
        
        actions.click(loginPage.mCYesButton.shouldBe(clickable, Duration.ofSeconds(15)));

//        actions.input(loginPage.passwordInputBox.shouldBe(
//                visible, Duration.ofSeconds(20)),
//                EnvReader.getEnv("PASSWORD_FOR_TAX_BEACON_2")
//        );
//        actions.click(loginPage.signInButtonTenant.shouldBe(
//                clickable, Duration.ofSeconds(20))
//        );
    }
}

