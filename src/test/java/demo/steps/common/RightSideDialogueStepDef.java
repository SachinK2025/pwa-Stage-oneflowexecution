package demo.steps.common;

import io.cucumber.java.en.Then;
import demo.new_page.common.RightSideDialogue;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

public class RightSideDialogueStepDef {

    RightSideDialogue rightSideDialogue = new RightSideDialogue();

    @Then("Verify that right-side dialogue header is {string}")
    public void verifyHeader(String header) {
        Assertions.assertEquals(header,
                rightSideDialogue.header.shouldBe(
                        visible, Duration.ofSeconds(15)).getText()
        );
    }
}
