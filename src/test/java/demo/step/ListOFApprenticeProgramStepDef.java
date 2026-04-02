package demo.step;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.GridElements;
import demo.new_util.TableActions;
import demo.page.UsersPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.Map;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class ListOFApprenticeProgramStepDef {
    SelenideElementActions action = new SelenideElementActions();
    UsersPage usersPage = new UsersPage();
    GridElements gridElements = new GridElements();
    Actions actions = new Actions(getWebDriver());

    public static void waitForLoadingSpinnerToDisappear() {
        try {
            SelenideElement loadingSpinner = Selenide
                    .$x("//div[@data-testid='loading-spinner']//*[local-name()='svg']");
            if (loadingSpinner.exists()) {
                loadingSpinner.shouldBe(appear, Duration.ofSeconds(3));
                loadingSpinner.shouldBe(disappear, Duration.ofSeconds(5)); // Wait for the loading indicator to
                // disappear
            }
        } catch (com.codeborne.selenide.ex.ElementNotFound e) {
            System.out.println("Loading spinner not found, proceeding...");
        } catch (Exception e) {
            System.out.println("Unexpected error while waiting for spinner: " + e.getMessage());
        }
    }


    @Then("Side scroll")
    public void Side_scroll() {
        Actions actions = new Actions(getWebDriver());
        actions.sendKeys(Keys.PAGE_DOWN).perform();
        Selenide.sleep(2000);
    }

    @When("Click on preview icon")
    public void click_on_preview_icon() {
        actions.click(gridElements.previewButtons.get(0).shouldBe(
                visible, Duration.ofSeconds(10)));
    }
}
