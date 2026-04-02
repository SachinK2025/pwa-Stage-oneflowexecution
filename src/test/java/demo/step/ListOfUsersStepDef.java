package demo.step;

import com.codeborne.selenide.Condition;
import io.cucumber.java.en.When;
import demo.new_helper.SelenideElementActions;
import demo.page.AdministrationPage;
import java.time.Duration;
import static com.codeborne.selenide.Condition.clickable;

public class ListOfUsersStepDef {
    AdministrationPage administrationPage = new AdministrationPage();
    SelenideElementActions actions = new SelenideElementActions();

    public ListOfUsersStepDef() {}

    @When("Click on Administration button")
    public void click_on_Administration_button() {
        administrationPage.administrationButton.shouldBe(clickable, Duration.ofSeconds(25));
        actions.click(administrationPage.administrationButton);
    }

    @When("Click on Users button")
    public void click_on_Users_button(){
        actions.click(administrationPage.userButton.shouldBe(Condition.clickable, Duration.ofSeconds(15)));
    }
}
