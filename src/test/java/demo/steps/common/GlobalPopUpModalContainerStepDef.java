package demo.steps.common;


import io.cucumber.java.en.Then;
import demo.new_page.common.GlobalPopUpModalContainer;
import org.junit.jupiter.api.Assertions;
import java.time.Duration;

import static com.codeborne.selenide.Condition.*;

public class GlobalPopUpModalContainerStepDef {

    GlobalPopUpModalContainer globalPopUpModalContainer = new GlobalPopUpModalContainer();

    @Then("Verify pop up {string} header is {string}")
    public void verifyCorrespondingPopUpHeader(String popUpName, String popUpHeader) {
        Assertions.assertEquals(popUpHeader,
                globalPopUpModalContainer.popUpModalContainerHeader(popUpName).shouldBe(
                        visible, Duration.ofSeconds(15)).getText()
        );
    }
}
