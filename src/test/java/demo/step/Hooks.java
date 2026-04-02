package demo.step;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.qameta.allure.selenide.AllureSelenide;

public class Hooks {

    @Before(order = 1)
    public void setUpAllureSelenide() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false)
                .includeSelenideSteps(true)
        );
    }

    @Before(order = 0)
    public void setUp() {
        // Ensure each thread uses its own WebDriver instance
        Configuration.headless = false;
        Configuration.browserSize = "1920x1080"; // Set browser size before browser is launched
    }

    @After(order = 0)
    public void tearDownAllure() {
        // Close WebDriver for the current thread
        Selenide.closeWebDriver();
    }

    @Then("Window maximize")
    public void window_maximize() {
        WebDriverRunner.getWebDriver().manage().window().maximize();
    }
}
