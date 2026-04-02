package demo.step;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;

import demo.page.ProgramsPages;
import demo.page.UsersPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;

public class FilteringUserListAddFilterStepDef {
    UsersPage usersPage = new UsersPage();
    ProgramsPages programsPage = new ProgramsPages();
    SelenideElementActions actions = new SelenideElementActions();
    Faker faker = new Faker();
    String fakeNameText;

//    @Then("Admin is able see {string} button")
//    public void admin_is_able_see_button(String value) {
//        Assertions.assertEquals(value, usersPage.addFilterButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
//    }

//    @When("Admin clicks on Add filter button")
//    public void admin_clicks_on_Add_filter_button() {
//        actions.click(usersPage.addFilterButton.shouldBe(clickable, Duration.ofSeconds(15)));
//    }

//    @Then("Admin should able to see {string} pop up")
//    public void admin_should_able_to_see_pop_up(String header) {
//        Assertions.assertEquals(header, usersPage.headerOfAddFilterPage.shouldBe(visible, Duration.ofSeconds(15)).getText());
//    }

//    @Then("Admin should able to see {string} label")
//    public void admin_should_able_to_see_label(String label) {
//        if (label.equalsIgnoreCase("Filter")) {
//            Assertions.assertEquals(label, usersPage.filterLabelOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)).getText());
//        } else if (label.equalsIgnoreCase("Operator")) {
//            Assertions.assertEquals(label, usersPage.operatorsLabelOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)).getText());
//        } else if (label.equalsIgnoreCase("Value")) {
//            Assertions.assertEquals(label, usersPage.valueLabelOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)).getText());
//        }
//    }

    @When("Click filter dropdown")
    public void click_filter_dropdown() {
        actions.click(usersPage.filterDropDownOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select {int} on add filter")
    public void select_on_add_filter(Integer int1) {
        actions.click(usersPage.listOfDropdownAddFilter.get(int1).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin should able to see filter options")
    public void admin_should_able_to_see_filter_options(DataTable dataTable) throws Exception {
        Thread.sleep(1000);
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), usersPage.listOfDropdownAddFilter.get(Integer.parseInt(columns.get("column"))).getText());
        }
    }

    @When("Select Job Title on filter dropdown")
    public void select_Job_Title_on_filter_dropdown() {
        actions.click(usersPage.jobTitleDropdownAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select team")
    public void select_team() {
        actions.click(usersPage.teamDropdownAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select Incentives area")
    public void select_Incentives_area() {
        actions.click(programsPage.listOfFiltersOnAddFilter.get(2).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select Incentives type")
    public void select_Incentives_type() {
        actions.click(programsPage.listOfFiltersOnAddFilter.get(3).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select Jurisdiction")
    public void select_Jurisdiction() {
        actions.click(programsPage.listOfFiltersOnAddFilter.get(4).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select email")
    public void select_email() {
        actions.click(usersPage.emailDropDownOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select name")
    public void select_name() {
        actions.click(usersPage.nameDropDownOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select role")
    public void select_role() {
        actions.click(usersPage.roleDropDownOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select status")
    public void select_status() {
        actions.click(usersPage.statusDropDownOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }
    @When("Click status sort")
    public void select_status_sort() {
        actions.click(usersPage.refProspStatusColumn.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click operator dropdown")
    public void click_operator_dropdown() {
        actions.click(usersPage.operatorDropDownOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    //new function
    @When("Click value dropdown")
    public void click_value_dropdown() {
        actions.click(usersPage.filterValues.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin should able to see operators options")
    public void admin_should_able_to_see_operators_options(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), usersPage.listOfDropdownAddFilter.get(Integer.parseInt(columns.get("column"))).getText());
        }
    }

    //new function
    @Then("Admin should able to see value options")
    public void admin_should_able_to_see_value_options(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), usersPage.listOfDropdownAddFilter.get(Integer.parseInt(columns.get("column"))).getText());
        }
    }


    @Then("Select {string} on add filter")
    public void select_on_add_filter(String str) {
        for (SelenideElement e : usersPage.listOfDropdownAddFilter) {
            if (e.getText().equalsIgnoreCase(str)) {
                actions.click(e);
                break;
            }
        }
    }

    @Then("Admin should able to see Cancel button")
    public void admin_should_able_to_see_Cancel_button() {
        Assertions.assertTrue(usersPage.cancelButtonOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("Admin should able to see Apply button")
    public void admin_should_able_to_see_Apply_button() {
        Assertions.assertTrue(usersPage.applyButtonOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @When("Select Equals operator")
    public void select_Equals_operator() {
        actions.click(usersPage.equalsOperator.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Enter value {string}")
    public void enter_value(String value) {
        actions.input(usersPage.valueInputBoxOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)), value);
    }
    @When("Enter random name value")
    public void enter_random_name_value() {
        fakeNameText = faker.name().firstName() + " " + faker.name().lastName();
        actions.input(usersPage.valueInputBoxOfAddFilter.shouldBe(visible, Duration.ofSeconds(15)), fakeNameText);
    }
    @When("Select saved filter by name")
    public void select_saved_filter_by_name() {
        actions.click(usersPage.findFilterByName("Peter Parker"));
    }
    @Then("Delete saved filter by name")
    public void delete_saved_filter_by_name() {
        SelenideElement deleteButton = usersPage.findFilterDeleteBtnByName("Peter Parker");
        deleteButton.scrollTo();
        actions.click(deleteButton);
    }


    @When("Enter filter name value {string}")
    public void enter_filter_name_value(String value) {
        actions.input(usersPage.filterNameInputBox.shouldBe(visible, Duration.ofSeconds(15)), value);
    }

    @When("Click cancel button")
    public void click_cancel_button() {
        actions.click(usersPage.cancelButtonOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin should able to disable filter")
    public void admin_should_able_to_disable_filter() {
        // Implementation needed
    }

    @When("Click apply button")
    public void click_apply_button() {
        actions.click(usersPage.applyButtonOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click apply button two")
    public void click_apply_button_two() {
        actions.click(usersPage.applyButtonOfAddFilterTwo.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin should able to enable filter")
    public void admin_should_able_to_enable_filter() {
        Assertions.assertTrue(usersPage.addFilterEnable.shouldBe(visible, Duration.ofSeconds(15)).isEnabled());
    }

    @Then("Admin able to find entered user {string}")
    public void admin_able_to_find_entered_user(String user) {
        Assertions.assertEquals(user, usersPage.addFilterEnable.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Admin able to find entered user filter {string}")
    public void admin_able_to_find_entered_filter_user(String user) {
        Assertions.assertEquals(user, usersPage.filterValue.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Select Starts With operator")
    public void select_Starts_With_operator() {
        actions.click(usersPage.startsWithOperator.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Admin should able to see second enable filter {string}")
    public void admin_should_able_to_see_second_enable_filter(String user) {
        Assertions.assertEquals(user, usersPage.addFilterEnableSecond.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Click on cancel")
    public void click_on_cancel() {
        actions.click(usersPage.cancelButtonOfAddFilter.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify menu is closed without any updates on the grid")
    public void verify_menu_is_closed_without_any_updates_on_the_grid() {
        Assertions.assertEquals(20, usersPage.listOfEmails.size());
    }

    @When("Click on add filter cross icon")
    public void click_on_add_filter_cross_icon() {
        actions.click(usersPage.addFilterCrossButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select Added By")
    public void select_Added_By() {
        actions.click(usersPage.listOfDropdownAddFilter.get(0).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select Creation Date")
    public void select_Creation_Date() {
        actions.click(usersPage.listOfDropdownAddFilter.get(1).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on filter values")
    public void clickOnFilterValues(){
        actions.click(usersPage.filterValues.shouldBe(
                visible, Duration.ofSeconds(10))
        );
    }

    @Then("Only records with status {string} should be displayed")
    public void Only_records_with_status_should_be_displayed(String statusColumnIndex) {
        ElementsCollection rows = Selenide.$$x("//table//tbody/tr/td[10]");

        if (rows.isEmpty()) {
            SelenideElement noDataMsg = Selenide.$x("//p[contains(text(), 'no items to display')]");
            noDataMsg.shouldBe(visible);
            System.out.println("No data message displayed as expected.");
        } else {
            // Records are shown — check all statuses are "Pending"
            //ElementsCollection statuses =Selenide.$$x("//table//tbody/tr/td[" + statusColumnIndex + "]");
            List<String> statusTexts = rows.texts();

            Assertions.assertTrue(
                    statusTexts.stream().allMatch(s -> s.equalsIgnoreCase("Pending")),
                    "Not all rows have status 'Pending': " + statusTexts
            );
            System.out.println("All rows have status 'Pending'.");
        }

    }
}
