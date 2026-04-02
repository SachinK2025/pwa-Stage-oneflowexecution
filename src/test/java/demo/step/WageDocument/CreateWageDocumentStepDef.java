package demo.step.WageDocument;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import java.time.Duration;
import java.util.Random;
import demo.page.AccountsPage;
import demo.page.ContractorPage;
import org.junit.jupiter.api.Assertions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.page.WageDocumentsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;

public class CreateWageDocumentStepDef {
    WageDocumentsPage wageDocumentsPage = new WageDocumentsPage();
    ContractorPage contractorPage = new ContractorPage();
    SelenideElementActions actions = new SelenideElementActions();
    Random random = new Random();
    Faker faker = new Faker();
    AccountsPage accountsPage = new AccountsPage();
    String dropdownValue;

    @When("Admin clicks on Wage Document submenu option")
    public void admin_clicks_on_add_wagedocument_submenu_option() {
        actions.click(wageDocumentsPage.WageDeterminationsTab.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin is able to see {string} button on Wage document page")
    public void admin_is_able_to_see_button_on_contractors_page(String string) {
        Assertions.assertEquals(string, wageDocumentsPage.addWageDocumentButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Admin clicks on add wage document button")
    public void admin_clicks_on_add_wagedocument_button() {
        actions.click(wageDocumentsPage.addWageDocumentButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify facility label is displayed")
    public void verify_facility_label_is_displayed() {
        Assertions.assertTrue(wageDocumentsPage.facilityLabel.isDisplayed());
    }

    @When("User clicks on facility dropdown")
    public void click_on_facility_dropdown() {
        if(wageDocumentsPage.facilityDropdownCross.isDisplayed()==true)
        {
            actions.click(wageDocumentsPage.facilityDropdownCross.shouldBe(clickable, Duration.ofSeconds(15)));
            actions.click(wageDocumentsPage.facilityDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
        }
        else
        {
            actions.click(wageDocumentsPage.facilityDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
        }
    }

    @When("User clicks on the contractor name dropdown")
    public void user_clicks_on_contractor_name_dropdown() {
        actions.click(contractorPage.contractorNameField.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("User clicks on Construction Type dropdown")
    public void click_on_construction_type_dropdown() {
        if(wageDocumentsPage.constructionTypeDropdownCross.isDisplayed()==true)
            actions.click(wageDocumentsPage.constructionTypeDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("User clicks on Contractor Name dropdown")
    public void click_on_contractor_name_dropdown() {
        actions.click(wageDocumentsPage.contractorNameDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify that County and Construction Date values are displayed after selecting Facility")
    public void verifyCountyAndConstructionDateDisplayed() {

        wageDocumentsPage.countyValue.shouldNotBe(Condition.empty).shouldBe(Condition.visible);
        wageDocumentsPage.ContructionDateField.shouldNotBe(Condition.empty).shouldBe(Condition.visible);

        String countyValue = wageDocumentsPage.countyValue.getText().trim();
        String dateValue = wageDocumentsPage.ContructionDateField.getText().trim();

        Assertions.assertFalse(countyValue.isEmpty(), "County value is not displayed!");
        Assertions.assertFalse(dateValue.isEmpty(), "Construction Date value is not displayed!");

        System.out.println("County: " + countyValue);
        System.out.println("Construction Date: " + dateValue);
    }

    @When("User select the radio button to fetch data from sam website")
    public void select_fetch_data_checkbox() {
        actions.click(wageDocumentsPage.fetchDataCheckBox.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify {string} button on the wage page")
    public void verify_button_on_the_wage_page(String exportWorkClassification) throws Exception {
        Thread.sleep(500);
        Assertions.assertEquals(exportWorkClassification, wageDocumentsPage.exportWorkClassificationButton.getText());
    }

    @When("Click on Export work classification button")
    public void click_on_Export_work_classification_button() throws Exception {
        Thread.sleep(500);
        actions.click(wageDocumentsPage.exportWorkClassificationButton);
    }


    @When("User selects all visible checkboxes")
    public void user_selects_all_visible_checkboxes() {
        wageDocumentsPage.CheckBoxes.filter(Condition.visible);
        System.out.println("Total visible checkboxes found: " + wageDocumentsPage.CheckBoxes.size());

        for (SelenideElement checkbox : wageDocumentsPage.CheckBoxes) {
            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        }
    }

    @Then("Verify that Contract date and Wage Determination Date values are displayed after selecting Facility")
    public void verifyContractAndWageDeterminationDateDisplayed() {

        wageDocumentsPage.contractDateValue.shouldNotBe(Condition.empty).shouldBe(Condition.visible);
        wageDocumentsPage.WageDeterminationValue.shouldNotBe(Condition.empty).shouldBe(Condition.visible);

        String contractDateValue = wageDocumentsPage.contractDateValue.getText().trim();
        String wageDeterminationDateValue = wageDocumentsPage.WageDeterminationValue.getText().trim();

        Assertions.assertFalse(contractDateValue.isEmpty(), "Contract date value is not displayed!");
        Assertions.assertFalse(wageDeterminationDateValue.isEmpty(), "Wage Determination Date value is not displayed!");

        System.out.println("Contract Date: " + contractDateValue);
        System.out.println("Wage Determination Date: " + wageDeterminationDateValue);
    }

    @When("User clicks on add button")
    public void click_on_add_button() {
        actions.click(wageDocumentsPage.addButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify new Wage Document page opened {string}")
    public void verify_new_wage_document_page_opened(String value) {
        Assertions.assertEquals(value, wageDocumentsPage.headerOfWDDocumentDetails.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify wage document is created")
    public void verify_created_wage_document() {
        Assertions.assertFalse(wageDocumentsPage.headerOfWDDocumentDetails.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @When("Enters value on search {string} on wage document page")
    public void admin_enters_value_on_search_on_wage_document_page(String value) {
        actions.input(accountsPage.quickSearchInputBox.shouldBe(visible, Duration.ofSeconds(15)), value);
    }

    @When("Admin clicks on change status button")
    public void click_on_change_status_button() {
        actions.click(wageDocumentsPage.changeStatusButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }
    @When("Select {int} value from change status dropdown")
    public void select_value_from_change_status_dropdown(Integer int1) {
        String dropdownValue = wageDocumentsPage.changeStatusdropdown.get(int1).shouldBe(visible, Duration.ofSeconds(15)).getText();
        actions.click(wageDocumentsPage.changeStatusdropdown.get(int1).shouldBe(clickable, Duration.ofSeconds(15)));

    }


}