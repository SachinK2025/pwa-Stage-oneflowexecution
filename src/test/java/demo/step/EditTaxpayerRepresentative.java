package demo.step;

import static com.codeborne.selenide.Condition.clickable;

import java.time.Duration;

import demo.new_helper.SelenideElementActions;
import demo.new_page.common.PageElements;
import demo.page.CreateProjectPage;
import demo.page.CreateTaxRepresentativePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class EditTaxpayerRepresentative {
	
	CreateTaxRepresentativePage createTaxRepresentativePage = new CreateTaxRepresentativePage();
    PageElements pageElements = new PageElements();
    SelenideElementActions actions = new SelenideElementActions();	
	
    @When("Select on taxpayer representative")
	 public void select_on_project() {
	        actions.click(createTaxRepresentativePage.listOfTaxpayerRepresentativeID.get(0).shouldBe(clickable, Duration.ofSeconds(10)));
    }
    @When("Click on edit button on taxpayer representative details page")
    public void click_on_edit_button_on_taxpayer_representative_details_page() {
        actions.click(createTaxRepresentativePage.editTaxpayerRepresentativeButton.shouldBe(clickable, Duration.ofSeconds(10)));
    }
    @When("Click on cancel button on edit taxpayer representative mode")
    public void click_on_cancel_button_on_edit_taxpayer_representative_mode() {
        actions.click(createTaxRepresentativePage.editRepresentativeCancelButton.shouldBe(clickable, Duration.ofSeconds(10)));
    }
    @When("Click on save button on edit taxpayer representative mode")
    public void click_on_save_button_on_edit_taxpayer_representative_mode() {
        actions.click(createTaxRepresentativePage.editRepresentativeSaveButton.shouldBe(clickable, Duration.ofSeconds(10)));
    }
    @Then("Verify taxpayer representative details page opened {string}")
    public void verify_taxpayer_representative_details_page_opened(String string) {
        Assertions.assertTrue(createTaxRepresentativePage.headerOfTaxpayerRepresentativeDetails.isDisplayed());
    }
    @When("Click on taxpayer representative Time zone dropdown")
    public void click_on_taxpayer_representative_Time_zone_dropdown() {
        actions.click(createTaxRepresentativePage.timeZoneTaxpayerRepresentativeDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }
	
	
	
}
