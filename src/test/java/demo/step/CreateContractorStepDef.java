package demo.step;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import java.time.Duration;
import java.util.Random;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import demo.new_page.common.GlobalPopUpModalContainer;
import demo.page.CreateTaxPayerPage;
import demo.services.TaxpayerService;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.junit.jupiter.api.Assertions;
import demo.new_helper.SelenideElementActions;
import demo.page.ContractorPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;

public class CreateContractorStepDef {

    ContractorPage contractorPage = new ContractorPage();
    SelenideElementActions actions = new SelenideElementActions();
    CreateTaxPayerPage createTaxpayerPage = new CreateTaxPayerPage();
    GlobalPopUpModalContainer globalPopUpModalContainer = new GlobalPopUpModalContainer();
    private final TaxpayerService taxpayerService;
    Random random = new Random();
    Faker faker = new Faker();
    String contractorName;
    String website;

    public CreateContractorStepDef(TaxpayerService taxpayerService) {
        this.taxpayerService = taxpayerService;
    }

    @When("Admin clicks on contractor submenu option")
    public void admin_clicks_on_add_contractor_submenu_option() {
        actions.click(contractorPage.contractorsTab.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin is able to see {string} button on contractors page")
    public void admin_is_able_to_see_button_on_contractors_page(String value) {
        Assertions.assertEquals(value, contractorPage.addContractorsButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Admin clicks on add contractor button")
    public void admin_clicks_on_add_contractor_button() {
            actions.click(contractorPage.addContractorsButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify new contractor page opened {string}")
    public void verify_new_contractor_page_opened(String value) {
        Assertions.assertEquals(value, contractorPage.headerOfContractorDetails.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }



    @Then("Verify new subcontractor page opened {string}")
    public void verify_new_subcontractor_page_opened(String value) {
        Assertions.assertEquals(value, contractorPage.headerOfSubcontractorDetails.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }




    @Then("Verify Taxpayer Name label is displayed")
    public void verify_taxpayer_name_label_is_displayed() {
        Assertions.assertTrue(contractorPage.TaxpayerNameLabel.isDisplayed());
    }

    @Then("Verify Contractor Name label is displayed")
    public void verify_contractor_name_label_is_displayed() {
        Assertions.assertTrue(contractorPage.contractorNameLabel.isDisplayed());
    }

    @Then("Verify Weekending Day label is displayed")
    public void verify_weekending_day_label_is_displayed() {
        Assertions.assertTrue(contractorPage.weekendingDateLabel.isDisplayed());
    }

    @Then("Verify contract Date label is displayed")
    public void verify_contract_date_label_is_displayed() {
        Assertions.assertTrue(contractorPage.contractDateLabel.isDisplayed());
    }

    @Then("Verify start date label is displayed")
    public void verify_start_date_label_is_displayed() {
        Assertions.assertTrue(contractorPage.startDateLabel.isDisplayed());
    }

    @Then("Verify status label is displayed")
    public void verify_status_label_is_displayed() {
        Assertions.assertTrue(contractorPage.statusLabel.isDisplayed());
    }

    @When("User click on status dropdown")
    public void user_clicks_on_status_dropdown() {
        actions.click(contractorPage.statusDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("User clicks on taxpayer name dropdown")
    public void user_clicks_on_taxpayer_name_dropdown() {
        if (contractorPage.taxpayerNameDropdown.isDisplayed()) {
            actions.click(contractorPage.taxpayerNameDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
        }
        else{
            Selenide.sleep(1000);
        }
    }

    @When("User enters the contractor name {string}")
    public void  user_enters_the_contractor_name(String string) {
        String fakeContractorName = faker.name().firstName();
        actions.input(contractorPage.contractorNameField.shouldBe(visible, Duration.ofSeconds(15)), string); //fakeContractorName);
        contractorName = contractorPage.contractorNameField.getAttribute("value");
    }

    @When("Click on weekending day dropdown")
    public void click_on_weekending_day_dropdown() {
        actions.click(contractorPage.weekendinDayDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
    }


 /*   @When("Click on weekending day dropdown")
    public void click_on_weekending_day_dropdown() {
        Selenide.executeJavaScript("arguments[0].click();", contractorPage.weekendinDayDropdown);
    }*/


    @When("Enter {string} website input box")
    public void enter_website_input_box(String value) {
        String urlValue = "";
        if(value.equalsIgnoreCase("https://www.linkedin.com/")){
            urlValue = value;
        }else {
            urlValue = "https://" + faker.company().url();
        }
        actions.input(contractorPage.websiteInputBox.shouldBe(visible, Duration.ofSeconds(15)), urlValue);
        website = contractorPage.websiteInputBox.getAttribute("value");
    }

    @When("Enter month of date for contract date {string}")
    public void enter_month_of_date_for_contract_date(String month) {
        actions.input(contractorPage.contractDateMonth.shouldBe(visible, Duration.ofSeconds(15)), month );//faker.number().numberBetween(1, 12) + "");
    }

    @When("Enter day of date for contract date {string}")
    public void enter_day_of_date_for_contract_date(String date) {
        actions.input(contractorPage.contractDateDay.shouldBe(visible, Duration.ofSeconds(15)), date);//faker.number().numberBetween(1, 28) + "");
    }

    @When("Enter year of date for contract date {string}")
    public void enter_year_of_date_for_contract_date(String year) {
        actions.input(contractorPage.contractDateYear.shouldBe(visible, Duration.ofSeconds(15)), year);
    }

    @When("Enter month of date for start date {string}")
    public void enter_month_of_date_for_start_date(String month) {
        actions.input(contractorPage.startDateMonth.shouldBe(visible, Duration.ofSeconds(15)),month);//faker.number().numberBetween(1, 12) + "");
    }

    @When("Enter day of date for start date {string}")
    public void enter_day_of_date_for_start_date(String date) {
        actions.input(contractorPage.startDateDay.shouldBe(visible, Duration.ofSeconds(15)), date);//faker.number().numberBetween(1, 28) + "");
    }

    @When("Enter year of date for start date {string}")
    public void enter_year_of_date_for_start_date(String year) {
        actions.input(contractorPage.startDateYear.shouldBe(visible, Duration.ofSeconds(15)), year);
    }

    @Then("Verify created contractor ID starts with {string}")
    public void verify_created_contractor_id_starts_with(String string) {
        String contractorId = contractorPage.contractorIDValue
                .shouldBe(Condition.visible)                     // element must be visible
                .shouldHave(Condition.matchText("^" + string + ".*$"))  // wait until starts with prefix
                .getText();
        Assertions.assertTrue(contractorId.startsWith(string));
        //Assertions.assertTrue(contractorPage.contractorIDValue.getText().startsWith(string));
    }

    @Then("Verify add contractor page is appeared")
    public void verify_add_contractor_page_is_appeared() {
        Assertions.assertTrue(contractorPage.addContractorsButton.isDisplayed());
    }

    @Then("Verify Create button is on add contractor page")
    public void verify_create_button_is_on_add_contractor_page() {
        Assertions.assertTrue(createTaxpayerPage.createButton.isDisplayed());
    }

    @Then("Verify Cancel button is on add contractor page")
    public void verify_cancel_button_is_on_add_contractor_page() {
        Assertions.assertTrue(createTaxpayerPage.cancelButton.isDisplayed());
    }

    @Given("Click on create button on contractor page")
    public void click_create_button_is_on_contractor_page() {
        actions.click(createTaxpayerPage.createButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Given("Click on cancel button on contractor page")
    public void click_cancel_button_is_on_contractor_page() {
        actions.click(createTaxpayerPage.cancelButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @And("Select weekending value")
    public void select_weekending_value() {
        ElementsCollection dropdownValues = globalPopUpModalContainer.allDropdownValuesRandom;
        actions.click(dropdownValues.get(1).shouldBe(clickable, Duration.ofSeconds(15)));
    }

}