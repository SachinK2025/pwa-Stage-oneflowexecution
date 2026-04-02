package demo.step;

import static com.codeborne.selenide.Condition.clickable;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;

import demo.new_helper.SelenideElementActions;
import demo.new_page.common.PageElements;
import demo.page.CreateProjectPage;
import demo.page.CreateTaxPayerPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EditTaxpayerStepDef {

    CreateTaxPayerPage createTaxPayerPage = new CreateTaxPayerPage();
    PageElements pageElements = new PageElements();
    SelenideElementActions actions = new SelenideElementActions();
    CreateProjectPage createProjectPage = new CreateProjectPage();


    @When("Select on taxpayer")
    public void select_on_taxpayer() {
        actions.click(createTaxPayerPage.listOfTaxpayerID.get(0).shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on edit button on taxpayer details page")
    public void click_on_edit_button_on_project_details_page() {
        actions.click(createTaxPayerPage.editTaxpayerButton.shouldBe(clickable, Duration.ofSeconds(20)));
    }

    @Then("Verify taxpayer details page opened {string}")
    public void verify_taxpayer_details_page_opened(String string) {
        Assertions.assertTrue(createTaxPayerPage.headerOfTaxpayerDetails.isDisplayed());
    }

    @When("Click on Time zone dropdown of Edit Taxpayer")
    public void click_on_Time_zone_dropdown_of_Edit_Taxpayer() {
        actions.click(createTaxPayerPage.editTimeZone.shouldBe(clickable, Duration.ofSeconds(15)));

    }
    @When("Click on cancel button on edit taxpayer mode")
    public void click_on_cancel_button_on_edit_taxpayer_mode() {
        actions.click(createTaxPayerPage.editCancelButton.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on save button on edit taxpayers mode")
    public void click_on_save_button_on_edit_taxpayers_mode() {
        actions.click(createTaxPayerPage.editSaveButton.shouldBe(clickable, Duration.ofSeconds(10)));
    }

}
