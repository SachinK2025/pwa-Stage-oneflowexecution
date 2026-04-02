package demo.step.WageDocument;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.new_util.Locator;
import demo.page.AccountsPage;
import demo.page.CreateProjectPage;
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

public class EditWorkClassificationStepDef {
    WageDocumentsPage wage = new WageDocumentsPage();
    CreateProjectPage createProjectPage = new CreateProjectPage();
    SelenideElementActions actions = new SelenideElementActions();
    AccountsPage accountsPage = new AccountsPage();
    Faker faker = new Faker();
    String wageRate;
    String fringeRate;
    String oldWageValue;
    String oldFringeValue;

    @When("Select any work classification")
    public void Select_any_work_classification() {
        actions.click(wage.firstnameOfWorkClassification.get(0).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("Click on edit button on work classification page")
    public void Click_on_edit_button_on_work_classification_page() {
        oldWageValue = wage.wageValue.getText();
        System.out.println("old Wage value from UI: " + oldWageValue);
        oldFringeValue = wage.fringeValue.getText();
        actions.click(wage.editWorkClassificationButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("Edit wage rate")
    public void Edit_wage_rate() {
        int number = faker.number().numberBetween(10, 99);
        int decimal = faker.number().numberBetween(0, 99);
        wageRate = String.format("%d.%02d", number, decimal);
        wage.wageInput.clear();
        actions.sendKeyboardActions(wage.wageInput, wageRate);
    }

    @When("Edit fring rate")
    public void Edit_fring_rate() {
        int number = faker.number().numberBetween(10, 99);
        int decimal = faker.number().numberBetween(0, 99);
        fringeRate = String.format("%d.%02d", number, decimal);
        wage.fringeInput.clear();
        actions.sendKeyboardActions(wage.fringeInput, fringeRate);
    }

    @When("Click on save button of work classification edit page")
    public void Click_on_save_button_of_work_classification_edit_page() {
        Assertions.assertTrue(wage.saveEditButton.shouldBe(clickable, Duration.ofSeconds(15)).isDisplayed());
        actions.click(wage.saveEditButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on cancel button of work classification edit page")
    public void Click_on_cancel_button_of_work_classification_edit_page() {
        Assertions.assertTrue(wage.cancelEditButton.shouldBe(clickable, Duration.ofSeconds(15)).isDisplayed());
        actions.click(wage.cancelEditButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify wage rate is updated")
    public void Verify_wage_rate_is_updated() {
        String value = wage.wageValue.getText().replace("$", "").trim();
        Assertions.assertEquals(wageRate, value);
        Assertions.assertTrue(wage.workClassificationWageOldvalue.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("Verify fringe rate is updated")
    public void Verify_fringe_rate_is_updated() {
        String value = wage.fringeValue.getText().replace("$", "").trim();
        Assertions.assertEquals(fringeRate, value);
        Assertions.assertTrue(wage.workClassificationFringeOldValue.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("the edit mode should be disabled")
    public void the_edit_mode_should_be_disabled() {
        Assertions.assertTrue(wage.editWorkClassificationButton.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @When("Click on No button")
    public void Click_on_No_button() {
        actions.click(createProjectPage.discardNoButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("Click on Yes button")
    public void Click_on_Yes_button() {
        actions.click(createProjectPage.confirmationYesButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Verify work classification edit page should be opened")
    public void Verify_work_classification_edit_page_should_be_opened() {
        Assertions.assertTrue(wage.saveEditButton.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(wage.cancelEditButton.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(wage.wageInput.isDisplayed());
        Assertions.assertTrue(wage.fringeInput.isDisplayed());
    }

    @Then("The work classification value should remain unchanged")
    public void The_work_classification_value_should_remain_unchanged() {
        String value = wage.wageValue.getText().replace("$", "").trim();
        Assertions.assertNotEquals(wageRate, value);
    }

    @Then("the activity log should show Wage rate modified")
    public void the_activity_log_should_show_Wage_rate_modified() {
        String newValue = wage.wageValue.getText();
        String newWage = newValue.replace("$ ", "$");
        String oldWage = oldWageValue.replace("$ ", "$");
        System.out.println("new Wage value from UI: " + newValue);
        SelenideElement event = Selenide.$x("//p[contains(text(),'Wage rate modified to " + newWage + " from " + oldWage + "')]");
        Assertions.assertTrue(event.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("the activity log should show Fringe rate modified")
    public void the_activity_log_should_show_Fringe_rate_modified() {
        String newValue = wage.fringeValue.getText();
        String newFringe = newValue.replace("$ ", "$");
        String oldFringe = oldFringeValue.replace("$ ", "$").replace(",","");
        SelenideElement event = Selenide.$x("//p[contains(text(),'Fringe rate modified to " + newFringe + " from " + oldFringe + "')]");
        Assertions.assertTrue(event.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @And("the activity log should NOT contain any new entries")
    public void the_activity_log_should_NOT_contain_any_new_entries() {
        String fringeEventText = wage.fringeEvent.getText();
        String wageEventText = wage.wageEvent.getText();
        String oldvalue = wage.fringeValue.getText();
        String value = oldvalue.replace("$ ", "$");
        String oldvalueWage = wage.wageValue.getText();
        String valueWage = oldvalueWage.replace("$ ", "$");
        Assertions.assertTrue(fringeEventText.contains(value), "Expected value not found in log: ");
        Assertions.assertTrue(wageEventText.contains(valueWage), "Expected value not found in log: ");
    }

    @Then("Edit work classification page has label")
    public void Edit_work_classification_page_has_label(io.cucumber.datatable.DataTable dataTable) {

        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), Locator.wageDetailslocator(columns.get("locator")).getText());
        }
    }

    @When("Click on edit work classification page")
    public void Click_on_edit_work_classification_page(){
        actions.click(wage.activityTitle.shouldBe(visible,Duration.ofSeconds(15)));
    }

    @Then("the activity log should contain entry by any user")
    public void the_activity_log_should_contain_entry_by_any_user(){
        System.out.println(wage.createdByActivityhistoryList.getText());
        Assertions.assertTrue(wage.createdByActivityhistoryList.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }
}
