package demo.step;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import java.time.Duration;
import java.util.Random;
import java.util.UUID;
import demo.page.SubcontractorPage;
import org.junit.jupiter.api.Assertions;
import demo.new_helper.SelenideElementActions;
import demo.page.CreateProjectPage;
import demo.page.CreateTaxRepresentativePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;

public class CreateTaxPayerRepresentativeStepDef {

    CreateTaxRepresentativePage createTaxpayerRepresenatativePage = new CreateTaxRepresentativePage();
    CreateProjectPage createProjectPage = new CreateProjectPage();
    SubcontractorPage subcontractorPage= new SubcontractorPage();
    Random random = new Random();
    SelenideElementActions actions = new SelenideElementActions();
    Faker faker = new Faker();
    String firstName;
    String lastName;
    String website;

    @Given("Add Taxpayer Representative button should be display")
    public void add_Taxpayer_button_should_be_display() {
        Assertions.assertTrue(createTaxpayerRepresenatativePage.addTaxpayerRepresentativebutton.isDisplayed());
    }

    @Given("Click on taxpayer drop down")
    public void click_on_taxpayer_dropdown() {
        Assertions.assertTrue(createTaxpayerRepresenatativePage.addTaxpayerRepresentativebutton.isDisplayed());
    }


    @Then("Verify taxpayer label is displayed")
    public void verify_taxpayer_label_is_displayed() {
        //Assertions.assertTrue(createTaxpayerRepresenatativePage.taxPayerLabel.isDisplayed());
        Assertions.assertTrue(createTaxpayerRepresenatativePage.taxPayerLabelName.isDisplayed());
    }

    @Then("Verify phone label is displayed")
    public void verify_phone_label_is_displayed() {
        Assertions.assertTrue(subcontractorPage.phoneLabel.isDisplayed());
    }

    @When("Admin clicks on create a new taxpayer representative button")
    public void click_on_create_taxpayer_representative_button() {
        actions.click(createTaxpayerRepresenatativePage.addTaxpayerRepresentativebutton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on Time zone dropdown of representative")
    public void click_on_Time_zone_dropdown() {
        actions.click(createTaxpayerRepresenatativePage.timeZoneDropDown.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on Add TaxPayer Representative")
    public void click_on_Add_Tax_Payer_Representative() {
        actions.click(createTaxpayerRepresenatativePage.addTaxpayerRepresentativebutton.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Enter correct firstname {string}")
    public void enter_First_name(String string) throws Exception{
        //actions.input(createTaxpayerRepresenatativePage.firstName.shouldBe(visible, Duration.ofSeconds(15)), faker.name().firstName());
        actions.input(createTaxpayerRepresenatativePage.firstName.shouldBe(visible, Duration.ofSeconds(15)), string);
        firstName = createTaxpayerRepresenatativePage.firstName.getAttribute("value");
    }

    @When("Enter correct website {string}")
    public void enter_website(String string) throws Exception{
        String fakeWebsite = "https://www." + faker.internet().domainName();
        actions.input(createTaxpayerRepresenatativePage.website.shouldBe(visible, Duration.ofSeconds(15)), fakeWebsite);
        website = createTaxpayerRepresenatativePage.website.getAttribute("value");
    }

    @When("Enter correct lastname {string}")
    public void enter_last_name(String string) throws Exception{
        //actions.input(createTaxpayerRepresenatativePage.lastName.shouldBe(visible, Duration.ofSeconds(15)), faker.name().lastName());
        actions.input(createTaxpayerRepresenatativePage.lastName.shouldBe(visible, Duration.ofSeconds(15)), string);
        lastName = createTaxpayerRepresenatativePage.lastName.getAttribute("value");
    }

    @When("Click on State dropdown of Representative")
    public void click_on_Stat_dropdown() {
        actions.click(createTaxpayerRepresenatativePage.state.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on phone drop down of representative")
    public void click_on_phone_drop_down() {
        actions.click(createTaxpayerRepresenatativePage.phoneType.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @Then("Verify Taxpayer representative is created and it should starts with {string}")
    public void verify_created_project_id_starts_with(String string) {
        Assertions.assertTrue(createTaxpayerRepresenatativePage.taxpayerRepresentativeId.getText().startsWith(string));
    }

    @When("Click on cancel button on taxpayer representative page")
    public void click_on_cancel_button_on_project_page() {
        actions.click(createProjectPage.cancelCreateProjectButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Enter correct email")
    public void enter_correct_email() {
        String randomEmail = "user+" + UUID.randomUUID().toString().substring(0, 6) + "@testmail.com";
        actions.input(createTaxpayerRepresenatativePage.primaryEmail.shouldBe(visible, Duration.ofSeconds(15)),randomEmail);
    }

    @Then("Verify taxpayer representative timezone value is updated {string}")
    public void verify_taxpayer_representative_timezone_value_is_updated(String timezone) {
        Assertions.assertEquals(timezone, createTaxpayerRepresenatativePage.taxpayerRepresentativeTimezoneValue.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

}
