
package demo.step;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import java.time.Duration;
import java.util.Random;

import demo.page.CreateTaxPayerPage;
import io.cucumber.java.en.Given;
import org.junit.jupiter.api.Assertions;
import demo.new_helper.SelenideElementActions;
import demo.page.SupportingSitePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;

public class CreateSupportingFacilityStepDef {

    CreateTaxPayerPage createTaxpayerPage = new CreateTaxPayerPage();
    SupportingSitePage supportingSitePage = new SupportingSitePage();
    SelenideElementActions actions = new SelenideElementActions();
    Random random = new Random();
    Faker faker = new Faker();

    @Then("Admin is able to see {string} button on facility page for supporting site")
    public void admin_is_able_to_see_button_on_facility_page_for_supporting_site(String value) {
        Assertions.assertEquals(value, supportingSitePage.addSupportingSiteButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Admin clicks on add a new Supporting facility button")
    public void admin_clicks_on_add_a_new_supporting_site_button() {
        actions.click(supportingSitePage.addSupportingSiteButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify new Supporting facility page opened {string}")
    public void verify_new_supporting_site_page_opened(String value) {
        Assertions.assertEquals(value, supportingSitePage.headerOfSupportingDetails.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify Facility Name label is displayed")
    public void verify_facility_name_label_is_displayed() {
        Assertions.assertTrue(supportingSitePage.facilityNameLabel.isDisplayed());
    }

    @When("User clicks on qualified facility name dropdown")
    public void user_clicks_on_qualified_facility_name_dropdown() {
        actions.click(supportingSitePage.qualifiedFacilityField.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify constuction date is fetched after selecting the facility name")
    public void verify_constuction_date_is_fetched_after_selecting_the_facility_name() {
        Assertions.assertTrue(supportingSitePage.constructionFieldValue.isDisplayed(),
                "Construction date value should be visible");

        String dateValue = supportingSitePage.constructionFieldValue.getText();
        Assertions.assertTrue(SupportingSitePage.isDate(dateValue), "Construction date value should be visible");
    }

    @Then("Verify county is fetched after selecting the address")
    public void verify_county_is_fetched_after_selecting_the_address() {

        Assertions.assertTrue(supportingSitePage.countyFieldValue.isDisplayed(),
                "county value should be visible");

        String countyValue = supportingSitePage.countyFieldValue.getText();
        Assertions.assertTrue(SupportingSitePage.isString(countyValue), "county value should be visible");

    }

    @Given("Click on cancel button on supporting facility page")
    public void click_cancel_button_is_on_add_supporting_facility_page() {
        actions.click(createTaxpayerPage.cancelButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("User enters the supporting facility name {string}")
    public void user_enters_the_supporting_facility_name(String value) {
        String[] suffixes = {
                "Supporting Manufacturing Facility",
                "Supporting Energy Facility",
                "Supporting Industrial Plant",
                "Supporting Renewable Facility",
                "Supporting Production Facility"
        };

        String supportingFacilityName = faker.address().cityName() + " " +
                suffixes[random.nextInt(suffixes.length)];

        if (value != null && !value.trim().isEmpty()) {
            supportingFacilityName = value + " " + suffixes[random.nextInt(suffixes.length)];
        }

        actions.input(
                supportingSitePage.facilityNameField.shouldBe(visible, Duration.ofSeconds(15)),
                supportingFacilityName
        );
    }

    @Then("Verify add supporting facility page is appeared")
    public void verify_add_supporting_facility_page_is_appeared() {
        Assertions.assertTrue(supportingSitePage.addSupportingSiteButton.isDisplayed());
    }
    @Then("Verify created supporting facility ID starts with {string}")
    public void verify_created_project_id_starts_with(String string) {
        Assertions.assertTrue(supportingSitePage.supportingFacilityIDValue.getText().startsWith(string));
    }


}
