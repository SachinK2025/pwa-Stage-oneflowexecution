package demo.step.Dashboard;

import com.codeborne.selenide.*;
import demo.new_helper.SelenideElementActions;
import demo.page.CreateTaxPayerPage;
import demo.page.DashboardPage;
import demo.page.UsersPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ListOfMissedPayrollStepDef {
    DashboardPage dashboard = new DashboardPage();
    SelenideElementActions actions = new SelenideElementActions();
    UsersPage usersPage = new UsersPage();
    CreateTaxPayerPage page = new CreateTaxPayerPage();

    @When("User Click On missed payroll Section")
    public void User_click_on_missed_payroll_section() throws InterruptedException {
        actions.click(dashboard.missedPayrollButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("User should see the missed payroll table")
    public void User_should_see_the_missed_payroll_table(){
        Assertions.assertTrue(dashboard.missedPayrollTableDisplay.isDisplayed());
    }

    @Then("User verifies missed payroll table data")
    public void User_verifies_missed_payroll_table_data () {
        List<List<String>> allRows = new ArrayList<>();
        boolean hasNextPage = true;

        while (hasNextPage) {

            ElementsCollection rows = $$x("//table/tbody/tr");

            for (SelenideElement row : rows) {
                List<String> rowData = row.$$x(".//td")
                        .stream()
                        .map(cell -> cell.getText().trim())
                        .collect(Collectors.toList());
                allRows.add(rowData);
            }
            hasNextPage = false;
        }
        Assertions.assertEquals(20, allRows.size(), "Row count mismatch!");

        for (int i = 0; i < allRows.size(); i++) {
                Assertions.assertTrue(allRows.get(i).get(0).contains("A1 Building Solutions"), "First row contractor name not matching");
                Assertions.assertTrue(allRows.get(i).get(2).contains("Riley Adams"), "payroll contact name not matching");
                Assertions.assertTrue(allRows.get(i).get(3).contains("Mobile: (546) 464-6464"), "payroll phone number not matching");
                Assertions.assertTrue(allRows.get(i).get(5).contains("1"), "payroll contact not matching");

        }
        System.out.println("Collected table data:");
        allRows.forEach(System.out::println);
    }

    @When("click operator")
    public void click_operator() {
        actions.clickByAction(usersPage.operatorDropDownOfAddFilter);
    }

    @When("click value")
    public void click_value() {
        actions.clickByAction(usersPage.filterValues);
    }

    @Then("User verifies preview team member button")
    public void User_verifies_preview_team_member_button() {
        Assertions.assertTrue(dashboard.previewTeammember.first().isDisplayed());
        actions.click(dashboard.previewTeammember.first());
    }

    @When("User click on preview team member button")
    public void User_click_on_preview_team_member_button() throws InterruptedException {
        actions.click(dashboard.previewTeammember.first().shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("User verifies Team member side panel open")
    public void User_verifies_Team_member_side_panel_open() {
        Assertions.assertEquals(dashboard.teamMemberHeading.getText(), "A1 Building Solutions, Inc. team contact");
        Assertions.assertEquals(dashboard.teamMemberSubHeading.getText(), "Team Members");
    }

    @When("Admin clicks on team member Add filter button")
    public void admin_clicks_on_team_member_Add_filter_button() {
        ElementsCollection elements = Selenide.$$x("//*[contains(text(),'add filter')]");
        actions.click(elements.last().shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify table {string} data:")
    public void verifyTableData(String tableXPath, DataTable expectedData) {
        List<Map<String, String>> expectedRows = expectedData.asMaps(String.class, String.class);

        // Get all rows
        ElementsCollection rows = $$x("//div[@data-testid='table-base-team-member-list']//tbody/tr");

        Assertions.assertEquals(expectedRows.size(), rows.size(), "Row count does not match!");

        for (int i = 0; i < rows.size(); i++) {
            SelenideElement row = rows.get(i);
            Map<String, String> expectedRow = expectedRows.get(i);

            int columnIndex = 2;
            for (String column : expectedRow.keySet()) {
                String actualText = row.$x("./td[" + columnIndex + "]").getText().trim();
                String expectedText = expectedRow.get(column);

                Assertions.assertEquals(expectedText, actualText,
                        "Mismatch at row " + (i + 1) + ", column '" + column + "'");
                columnIndex++;
            }
        }
    }

    @When("User Select team member")
    public void User_Select_team_member() {
        actions.click(dashboard.teamMemberCheckbox.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Send Mail popup should be visible")
    public void verify_send_mail_popup() {
        $x("//div[contains(@class,'send-mail-modal')]").shouldBe(Condition.visible);
    }

    @When("Click on Send Mail button")
    public void click_on_send_mail_button() {
        actions.click(page.sendMailButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("the user views the missing payroll section")
    public void theUserViewsTheMissingPayrollSection() {
        actions.click(dashboard.missedPayrollButton.shouldBe(visible,Duration.ofSeconds(15)));
    }

    @Then("The correct missing payroll count should be displayed")
    public void theCorrectMissingPayrollCountShouldBeDisplayed() throws InterruptedException {
        Assertions.assertEquals(dashboard.underpaidDays.get(0).getText(),"37");
    }

}
