package demo.step;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import java.time.Duration;
import java.util.Random;
import demo.page.ContractorPage;
import demo.page.CreateTaxPayerPage;
import demo.page.SubcontractorPage;
import io.cucumber.java.en.Given;
import org.junit.jupiter.api.Assertions;
import demo.new_helper.SelenideElementActions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;

public class CreateSubContractorStepDef {

    ContractorPage contractorPage = new ContractorPage();
    SubcontractorPage subcontractorpage = new SubcontractorPage();
    SelenideElementActions actions = new SelenideElementActions();
    Random random = new Random();
    Faker faker = new Faker();
    String subContractorName;
    CreateTaxPayerPage createTaxpayerPage = new CreateTaxPayerPage();

    @Then("Admin is able to see {string} button on contractor page")
    public void admin_is_able_to_see_button_on_contractors_page(String string) {
        Assertions.assertEquals(string, subcontractorpage.addSubContractorsButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify Sub Contractor Name label is displayed")
    public void verify_Sub_contractor_name_label_is_displayed() {
        Assertions.assertTrue(subcontractorpage.subContractorNameLabel.isDisplayed());
    }

    @When("Admin clicks on add sub contractor button")
    public void admin_clicks_on_add_subcontractor_button() {
        actions.click(subcontractorpage.addSubContractorsButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("User enters the sub contractor name {string}")
    public void user_enters_the_sub_contractor_name(String string) {
        String fakeContractorName = faker.name().firstName();
        actions.input(contractorPage.contractorNameField.shouldBe(visible, Duration.ofSeconds(15)), fakeContractorName);
        subContractorName = contractorPage.contractorNameField.getAttribute("value");
    }

    @Then("Verify add subcontractor page is appeared")
    public void verify_add_subcontractor_page_is_appeared() {
        Assertions.assertTrue(subcontractorpage.addSubContractorsButton.isDisplayed());
    }

    @When("User clicks on contractor name dropdown")
    public void user_clicks_on_contractor_name_dropdown() {
        actions.click(subcontractorpage.contractorNameDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify Create button is on add sub contractor page")
    public void verify_create_button_is_on_add_contractor_page() {
        Assertions.assertTrue(createTaxpayerPage.createButton.isDisplayed());
    }

    @Then("Verify Cancel button is on add sub contractor page")
    public void verify_cancel_button_is_on_add_contractor_page() {
        Assertions.assertTrue(createTaxpayerPage.cancelButton.isDisplayed());
    }

    @Given("Click on create button on sub contractor page")
    public void click_create_button_is_on_contractor_page() {
        actions.click(createTaxpayerPage.createButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Given("Click on cancel button on sub contractor page")
    public void click_cancel_button_is_on_contractor_page() {
        actions.click(createTaxpayerPage.cancelButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }



}