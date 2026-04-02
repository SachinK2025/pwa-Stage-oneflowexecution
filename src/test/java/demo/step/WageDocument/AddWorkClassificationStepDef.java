package demo.step.WageDocument;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.new_util.Locator;
import demo.page.AccountsPage;
import demo.page.WageDocumentsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;

public class AddWorkClassificationStepDef {
    WageDocumentsPage wage = new WageDocumentsPage();
    SelenideElementActions actions = new SelenideElementActions();
    AccountsPage accountsPage = new AccountsPage();
    Faker faker = new Faker();
    String wageRate;
    String fringeRate;
    String workClassificationValue;

    @When("User clicks on Add Work Classification")
    public void User_clicks_on_Add_Work_Classification(){
        actions.click(wage.addWorkClassificationButton.shouldBe(visible,Duration.ofSeconds(15)));
    }

    @Then("the {string} form should be displayed")
    public void the_form_should_be_displayed(String heading){
        Assertions.assertEquals(wage.addWorkClassificationTitle.getText(), heading);
    }

    @Then("Work Classification details page has label")
    public void Work_Classification_details_page_has_label(io.cucumber.datatable.DataTable dataTable){
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            if(Locator.locators(columns.get("locator")).exists()) {
                Assertions.assertEquals(columns.get("value"), Locator.locators(columns.get("locator")).getText());
            }else {
                Assertions.assertEquals(columns.get("value"), Locator.locator(columns.get("locator")).getText());
            }
        }
    }

    @Then("Verify Create button is on Add Work Classification page")
    public void Verify_Create_button_is_on_Add_Work_Classification_page(){
            Assertions.assertTrue(wage.createButton.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("Verify Cancel button is on Add Work Classification page")
    public void Verify_Cancel_button_is_on_Add_Work_Classification_page(){
        Assertions.assertTrue(wage.createCancelButton.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @When("Click on {string} dropdown")
    public void Click_on_dropdown(String string) {
        SelenideElement  dropdown = Selenide.$x("//span[text()='"+ string +"']/../../div/div/div");
        actions.click(dropdown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select {int} value from {string}")
    public void select_value_from(Integer int1, String string) {
        if (wage.dropDownValue.get(0).exists()) {
            workClassificationValue = wage.dropDownValue.get(int1).getText();
            actions.click(wage.dropDownValue.get(int1).shouldBe(clickable, Duration.ofSeconds(20)));
            Selenide.sleep(1000);
        } else {
            actions.click(wage.addWorkClassificationCheckBox.get(int1).shouldBe(clickable, Duration.ofSeconds(20)));
            Selenide.sleep(1000);
            System.out.println("Job title input not present. Skipping this step.");
        }
    }

    @When("Enter wage rate")
    public void Enter_wage_rate(){
        int number = faker.number().numberBetween(10, 99);
        int decimal = faker.number().numberBetween(0, 99);
        wageRate = String.format("%d.%02d", number, decimal);
        wage.wageInput.clear();
        actions.sendKeyboardActions(wage.wageInput, wageRate);
    }

    @When("Enter fringe rate")
    public void Enter_fringe_rate() {
        int number = faker.number().numberBetween(10, 99);
        int decimal = faker.number().numberBetween(0, 99);
        fringeRate = String.format("%d.%02d", number, decimal);
        wage.fringeBenefitCreateInputBox.clear();
        actions.sendKeyboardActions(wage.fringeBenefitCreateInputBox, fringeRate);
    }

    @When("Enter note")
    public void Enter_note(){
        actions.input(wage.noteInputBox.shouldBe(visible, Duration.ofSeconds(15)), "Test Add Work Classification");
    }

    @When("Verify Work Classification is created")
    public void Verify_Work_Classification_is_created(){
        System.out.println(workClassificationValue);
        actions.input(wage.workClassificationSearch.shouldBe(visible, Duration.ofSeconds(15)), workClassificationValue);
        ElementsCollection elements = Selenide.$$x("//div[contains(@data-testid, '_workClassification')]");
        String value = wage.workClassificationSearch.getValue();
        for (SelenideElement element : elements) {
            String text = element.getText().trim();
            Assertions.assertEquals(text, value);
        }
    }

    @Then("Verify unsave data popup")
    public void Verify_unsave_data_popup() {
        wage.unsaveDataPopupHeading.shouldBe(Condition.visible);
        Assertions.assertTrue(wage.unsaveDataPopupHeading.isDisplayed());

    }

    @Then("Form should be close without save")
    public void Form_should_be_close_without_save() {
        Selenide.sleep(2000);
        wage.addWorkClassificationButton.shouldBe(Condition.visible, Duration.ofSeconds(15));
        Assertions.assertTrue(wage.addWorkClassificationButton.isDisplayed());
    }


    @And("Click on cancel button")
    public void clickOnCancelButton() {
        actions.click(wage.createCancelButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    /*@Then("Verify empty required field")
    public void verify_empty_required(DataTable dataTable) {
        Selenide.sleep(1200);
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), wage.listOfRequiredField
                    .get(Integer.parseInt(columns.get("index"))).shouldBe(visible, Duration.ofSeconds(15)).getText());
        }
    }*/
}


