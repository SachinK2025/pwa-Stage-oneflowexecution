package demo.steps.common;
import io.cucumber.java.en.When;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.UnsavedDataPopUp;
import java.time.Duration;
import static com.codeborne.selenide.Condition.visible;

public class UnsavedDataPopUpStepDef {

    UnsavedDataPopUp unsavedDataPopUp = new UnsavedDataPopUp();

    SelenideElementActions actions = new SelenideElementActions();

    @When("Clicks Yes Button on Unsaved Data Pop Up")
    public void clickYesUnsavedDataPopUp() {
        actions.click(unsavedDataPopUp.popUpUnsavedDataContinueButton.shouldBe(
                visible,Duration.ofSeconds(10)
        ));
    }
}
