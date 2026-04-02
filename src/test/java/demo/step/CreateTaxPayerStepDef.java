package demo.step;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import demo.services.TaxpayerService;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import com.codeborne.selenide.ElementsCollection;
import demo.new_helper.SelenideElementActions;
import demo.page.CreateProjectPage;
import demo.page.CreateTaxPayerPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;
import demo.new_util.ProjectIdValue;

public class CreateTaxPayerStepDef {

    CreateTaxPayerPage createTaxpayerPage = new CreateTaxPayerPage();
    CreateProjectPage createProjectPage = new CreateProjectPage();
    SelenideElementActions actions = new SelenideElementActions();
    Random random = new Random();
    Faker faker = new Faker();
    String fullName;
    String contactNumber;
    String zipCode;
    String emailAddress;
    String timezone;


   @Given("Admin enters project value on search {string} on projects page")
    public void admin_enters_project_value_on_search_on_projects_page(String string) {
        actions.input(createTaxpayerPage.searchField.shouldBe(visible, Duration.ofSeconds(15)), string);
        //actions.input(createTaxpayerPage.searchField.shouldBe(visible, Duration.ofSeconds(15)),ProjectIdValue.getProjectId());
    }

    @Given("Admin enters project value on search on projects page")
    public void admin_enters_project_value_on_search_on_projects_page() {
        actions.input(createTaxpayerPage.searchField.shouldBe(visible, Duration.ofSeconds(15)), ProjectIdValue.getProjectId());
        //taxpayerService.getprojectDetails();
    }

    @Given("Click on the searched project")
    public void Click_on_the_searched_project() {
        actions.click(createTaxpayerPage.searchedProject.get(0).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Given("Click on Team tab")
    public void click_on_Team_tab() {
        actions.click(createTaxpayerPage.teamTab.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Given("Add Taxpayer button should be display")
    public void add_Taxpayer_button_should_be_display() {
        Assertions.assertTrue(createTaxpayerPage.addTaxpayerbutton.isDisplayed());
    }

    @When("Admin clicks on create a new taxpayer button")
    public void click_on_Add_Tax_Payer() {
        actions.click(createTaxpayerPage.addTaxpayerbutton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on Type drop down")
    public void click_on_Type_drop_down() {
        actions.click(createTaxpayerPage.typeDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on Time zone dropdown")
    public void click_on_Time_zone_dropdown() {
        actions.click(createTaxpayerPage.timeZoneDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Enter correct fullName {string}")
    public void enter_First_name(String string) throws Exception {
        //actions.input(createTaxpayerPage.fullName.shouldBe(visible, Duration.ofSeconds(15)),faker.name().firstName());
        actions.input(createTaxpayerPage.fullName.shouldBe(visible, Duration.ofSeconds(15)), "Prime Contractors Group");
        fullName = createTaxpayerPage.fullName.getAttribute("value");
    }


    @When("Click on phone drop down")
    public void click_on_phone_drop_down() {
        actions.click(createTaxpayerPage.phoneType.shouldBe(clickable, Duration.ofSeconds(15)));
        //actions.click(createTaxpayerPage.selectPhone.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Enter correct contact number {string}")
    public void enter_correct_contact_number(String string) throws InterruptedException {
        actions.input(createTaxpayerPage.number.shouldBe(visible, Duration.ofSeconds(15)), faker.phoneNumber().cellPhone());
        contactNumber = createTaxpayerPage.number.getAttribute("value");
    }

    @When("Enter correct Address {string}")
    public void enter_correct_Address(String string) {
        actions.input(createTaxpayerPage.address1.shouldBe(visible, Duration.ofSeconds(15)), string);
    }

    @When("Enter correct city")
    public void enter_correct_city() {
        List<String> californiaCities = Arrays.asList(
                "Los Angeles", "San Francisco", "San Diego", "Sacramento", "Oakland",
                "San Jose", "Fresno", "Long Beach", "Bakersfield", "Anaheim",
                "Santa Ana", "Riverside", "Stockton", "Chula Vista", "Irvine",
                "Fremont", "San Bernardino", "Modesto", "Glendale", "Huntington Beach"
        );
        String City = californiaCities.get(random.nextInt(californiaCities.size()));
        System.out.println("Selected California City: " + City);
        createTaxpayerPage.city.clear();
        createTaxpayerPage.city.sendKeys(City);
    }

    @When("Select value from dropdown {string}")
    public void select_value_from_dropdown(String string) {
        ElementsCollection list = createProjectPage.dropDownValues;
        for (WebElement value : list) {
            String option = value.getText();
            if (option.equals(string)) {
                value.click();
                break;
            }
        }
    }

    @When("Get updated timezone values")
    public void get_updated_timezone_values() {
        timezone = createTaxpayerPage.timezoneEditDropdown.shouldBe(visible, Duration.ofSeconds(10)).getText();
    }


    @When("Click on State dropdown")
    public void click_on_Stat_dropdown() {
        actions.click(createTaxpayerPage.state.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Enter correct email address {string}")
    public void enter_correct_email_address(String string) throws InterruptedException {
        actions.input(createTaxpayerPage.primaryEmail.shouldBe(visible, Duration.ofSeconds(15)), faker.internet().emailAddress());
        emailAddress = createTaxpayerPage.primaryEmail.getAttribute("value");
    }

    @When("Enter correct zip code {string}")
    public void enter_correct_zip_code(String string) {
        int zip = 90000 + new Random().nextInt(6163);
        String zipCode = String.format("%05d", zip);
        System.out.println("Generated CA ZIP: " + zipCode);
        createTaxpayerPage.zip.clear();
        createTaxpayerPage.zip.sendKeys(zipCode);
        zipCode = createTaxpayerPage.zip.getAttribute("value");
    }

    @When("Click on create button")
    public void click_on_create_button() {
        actions.click(createTaxpayerPage.createButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }


    @When("Select the recommended checkbox")
    public void Select_the_recommended_checkbox() {
        actions.click(createTaxpayerPage.recommendedCheckbox.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on continue button")
    public void Click_on_continue_button() {
        actions.click(createTaxpayerPage.continueButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify Taxpayer is created and it should starts with {string}")
    public void verify_created_project_id_starts_with(String string) {
        String taxpayerId = createTaxpayerPage.taxpayerId
                .shouldBe(Condition.visible)                     // element must be visible
                .shouldHave(Condition.matchText("^" + string + ".*$"))  // wait until starts with prefix
                .getText();                                       // finally get the text

        Assertions.assertTrue(taxpayerId.startsWith(string),
                "Expected Taxpayer ID to start with " + string + " but got: " + taxpayerId);
        //Assertions.assertTrue(createTaxpayerPage.taxpayerId.getText().startsWith(string));
    }


    @When("Admin clicks on tax payer submenu option")
    public void Click_on_taxpayer_submenu() {
        //taxpayerService.taxpayerMenu();
        actions.click(createTaxpayerPage.taxpayerTab.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify type label is displayed")
    public void verify_type_label_is_displayed() {
        Assertions.assertTrue(createTaxpayerPage.typeLabel.isDisplayed());
    }
  /*  @Then("Verify type label is displayed")
    public void verify_type_label_is_displayed() {
        Assertions.assertTrue(createTaxpayerPage.typeLabel.shouldBe(visible,Duration.ofSeconds(15)).isDisplayed());
    }
*/

    @Then("Verify first name label is displayed")
    public void verify_firstname_label_is_displayed() {
        Assertions.assertTrue(createTaxpayerPage.firstNameLabel.isDisplayed());
    }

    @Then("Verify last name label is displayed")
    public void verify_lastname_label_is_displayed() {
        Assertions.assertTrue(createTaxpayerPage.lastNameLabel.isDisplayed());
    }

    @Then("Verify address label is displayed")
    public void verify_address_label_is_displayed() {
        Assertions.assertTrue(createTaxpayerPage.addressLabel.isDisplayed());
    }

    @Then("Verify time zone label is displayed")
    public void verify_timezone_label_is_displayed() {
        Assertions.assertTrue(createTaxpayerPage.timezoneLabel.isDisplayed());
    }

    @Then("Verify website label is displayed")
    public void verify_website_label_is_displayed() {
        Assertions.assertTrue(createTaxpayerPage.websiteLabel.isDisplayed());
    }

    @Then("Verify Create button is on create taxpayer page")
    public void verify_create_button_should_be_display() {
        Assertions.assertTrue(createTaxpayerPage.createButton.isDisplayed());
    }

    @Then("Verify Cancel button is on create taxpayer page")
    public void verify_cancel_button_should_be_display() {
        Assertions.assertTrue(createTaxpayerPage.cancelButton.isDisplayed());
    }

    @Then("Verify taxpayer page is appeared")
    public void verify_taxpayer_should_be_display() {
        Assertions.assertTrue(createTaxpayerPage.addTaxpayerbutton.isDisplayed());
    }

    @When("Click on cancel button on taxpayer page")
    public void click_on_cancel_button_on_project_page() {
        actions.click(createProjectPage.cancelCreateProjectButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify taxpayer timezone value is updated {string}")
    public void verify_timezone_value_is_updated(String timezone) {
        String actualTimezone = createTaxpayerPage.timezoneValue
                .shouldBe(Condition.visible)                 // wait until element is visible
                .shouldHave(Condition.text(timezone)) // wait until correct timezone appears
                .getText();

        Assertions.assertEquals(timezone, actualTimezone,
                "Timezone value is incorrect. Expected: " + timezone + " but got: " + actualTimezone);
        //Assertions.assertEquals(timezone, createTaxpayerPage.timezoneValue.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Click on save button on edit taxpayer mode")
    public void click_on_save_button_on_edit_project_mode() {
        actions.click(createProjectPage.saveEditButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

}
