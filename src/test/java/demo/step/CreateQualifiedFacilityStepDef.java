package demo.step;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import java.time.Duration;
import java.util.Random;
import io.cucumber.java.en.Given;
import org.junit.jupiter.api.Assertions;
import demo.new_helper.SelenideElementActions;
import demo.page.CreateTaxPayerPage;
import demo.page.QualifiedFacilityPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;

public class CreateQualifiedFacilityStepDef {

    QualifiedFacilityPage qualifiedFacilityPage = new QualifiedFacilityPage();
    CreateTaxPayerPage createTaxpayerPage = new CreateTaxPayerPage();
    SelenideElementActions actions = new SelenideElementActions();
    Random random = new Random();
    Faker faker = new Faker();

    @When("Admin clicks on Facilities submenu option")
    public void Click_on_facilities_submenu() {
        actions.click(qualifiedFacilityPage.facilityTab.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin is able to see {string} button on facility page")
    public void admin_is_able_to_see_button_on_facility_page(String string) {
        Assertions.assertEquals(string, qualifiedFacilityPage.addQualifiedFacilitiesButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Admin clicks on add a new qualified facility button")
    public void admin_clicks_on_add_a_new_qualified_facility_button() {
        actions.click(qualifiedFacilityPage.addQualifiedFacilitiesButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify new qualified facility page opened {string}")
    public void verify_new_qualified_facility_page_opened(String value) {
        Assertions.assertEquals(value, qualifiedFacilityPage.headerOfQualifiedDetails.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify Qualified Facility Name label is displayed")
    public void verify_qualified_facility_name_label_is_displayed() {
        Assertions.assertTrue(qualifiedFacilityPage.qualifiedFacilityNameLabel.isDisplayed());
    }

    @Then("Verify Energy Program label is displayed")
    public void verify_energy_program_label_is_displayed() {
        Assertions.assertTrue(qualifiedFacilityPage.energyProgramLabel.isDisplayed());
    }

    @Then("Verify IRA Energy Credit label is displayed")
    public void verify_ira_energy_credit_label_is_displayed() {
        Assertions.assertTrue(qualifiedFacilityPage.iRAEnergyCreditLabel.isDisplayed());
    }

    @Then("Verify Construction Type label is displayed")
    public void verify_construction_type_label_is_displayed() {
        Assertions.assertTrue(qualifiedFacilityPage.constructionTypeLabel.isDisplayed());

    }

    @Then("Verify Construction Date label is displayed")
    public void verify_construction_date_label_is_displayed() {
        Assertions.assertTrue(qualifiedFacilityPage.constructionDateLabel.isDisplayed());
    }

    @When("User enters value {string} on Qualified Facility Name")
    public void user_enters_value_on_qualified_facility_name(String value) {
        actions.input(qualifiedFacilityPage.qualifiedFacilityNameField.shouldBe(visible, Duration.ofSeconds(15)), value);
    }
    @Given("Click on create button on facility create page")
    public void click_create_button_is_on_add_qualified_facility_page() {
        actions.click(createTaxpayerPage.createButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Given("Click on cancel button on qualified facility page")
    public void click_cancel_button_is_on_add_qualified_facility_page() {
        actions.click(createTaxpayerPage.cancelButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify Create button is on add qualified facility page")
    public void verify_create_button_is_on_add_qualified_facility_page() {
        Assertions.assertTrue(createTaxpayerPage.createButton.isDisplayed());
    }

    @Then("Verify Cancel button is on add qualified facility page")
    public void verify_cancel_button_is_on_add_qualified_facility_page() {
        Assertions.assertTrue(createTaxpayerPage.cancelButton.isDisplayed());
    }

    @When("Enter Qualified Facility Name {string}")
    public void enter_qualified_facility_name(String value) {
        String[] suffixes = {
                "Qualified Manufacturing Facility",
                "Qualified Energy Facility",
                "Qualified Industrial Plant",
                "Qualified Renewable Facility",
                "Qualified Production Facility"
        };

        String facilityName = faker.address().cityName() + " " + suffixes[random.nextInt(suffixes.length)];
        actions.input(qualifiedFacilityPage.qualifiedFacilityNameField.shouldBe(visible, Duration.ofSeconds(15)), facilityName);
    }

    @When("Click on Energy Program dropdown")
    public void click_on_energy_program_dropdown() {
        actions.click(qualifiedFacilityPage.EnergyProgramDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on Construction type dropdown")
    public void click_on_construction_type_dropdown() {
        actions.click(qualifiedFacilityPage.ConstructionTypeDropdown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify created qualified facility ID starts with {string}")
    public void verify_created_project_id_starts_with(String string) {
        Assertions.assertTrue(qualifiedFacilityPage.qualifiedFacilityIDValue.getText().startsWith(string));
    }

    @Then("Verify add qualified facility page is appeared")
    public void verify_add_qualified_facility_page_is_appeared() {
        Assertions.assertTrue(qualifiedFacilityPage.addQualifiedFacilitiesButton.isDisplayed());
    }

    @When("Enter construction month of date from period {string}")
    public void enter_construction_day_of_date_from_period(String string) {
        actions.input(qualifiedFacilityPage.ConstructionMonth.shouldBe(visible, Duration.ofSeconds(15)), faker.number().numberBetween(1, 3) + "");
    }

    @When("Enter construction day of date from period {string}")
    public void enter_construction_year_of_date_from_period(String string) {
        actions.input(qualifiedFacilityPage.ConstructionDay.shouldBe(visible, Duration.ofSeconds(15)), string);
    }

    @When("Enter construction year of date from period {string}")
    public void enter_construction_moth_of_date_to_period(String value) {
        actions.input(qualifiedFacilityPage.ConstructionYear.shouldBe(visible, Duration.ofSeconds(15)), value);
    }


}