package demo.step;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static demo.steps.common.CommonStepDef.waitForLoadingSpinnerToDisappear;

import java.time.Duration;
import java.util.Map;

import demo.page.CreateTaxPayerPage;
import org.junit.jupiter.api.Assertions;

import demo.new_helper.SelenideElementActions;
import demo.new_util.TableActions;
import demo.page.UsersPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ListOfTaxpayerStepDef {

    UsersPage usersPage = new UsersPage();
    SelenideElementActions actions = new SelenideElementActions();
    CreateTaxPayerPage createTaxPayerPage = new CreateTaxPayerPage();



    @Then("Verify column header {string}")
    public void verify_column_header(String string, io.cucumber.datatable.DataTable dataTable) {
        waitForLoadingSpinnerToDisappear();
        Map<String, String> map = dataTable.asMap(String.class, String.class);
        TableActions.tableHeader(map, string);
    }

    @When("Admin select the checkbox")
    public void select_the_checkbox() {
        actions.click(createTaxPayerPage.checkBox.shouldBe(clickable, Duration.ofSeconds(15)));
    }
    @When("Admin clicks on send mail button")
    public void clicks_on_send_mail_button() {
        actions.click(createTaxPayerPage.sendMailButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }


    @When("Click {int} table header to sort element {string}")
    public void click_table_header_to_sort_element(Integer int1, String string) {
        TableActions.tableHeaderClickToSort(int1, string);
    }

    @Then("Verify {int} column {string} sort")
    public void verify_column_sort(Integer int1, String string) {
        TableActions.sort(string, int1);
    }

    @Then("Admin is able see {string} button")
    public void admin_is_able_see_button(String value) {
        Assertions.assertEquals(value, usersPage.addFilterButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Admin clicks on Add filter button")
    public void admin_clicks_on_Add_filter_button() {
        actions.click(usersPage.addFilterButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin should able to see {string} pop up")
    public void admin_should_able_to_see_pop_up(String header) {
        Assertions.assertEquals(header, usersPage.headerOfAddFilterPage.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Admin should able to see {string} label")
    public void admin_should_able_to_see_label(String label) {
        if (label.equalsIgnoreCase("Filter")) {
            Assertions.assertEquals(label, usersPage.filterLabelOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)).getText());
        } else if (label.equalsIgnoreCase("Operator")) {
            Assertions.assertEquals(label, usersPage.operatorsLabelOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)).getText());
        } else if (label.equalsIgnoreCase("Value")) {
            Assertions.assertEquals(label, usersPage.valueLabelOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)).getText());
        }
    }

}
