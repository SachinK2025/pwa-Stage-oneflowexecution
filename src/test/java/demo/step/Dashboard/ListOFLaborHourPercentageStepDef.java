package demo.step.Dashboard;

import demo.new_helper.SelenideElementActions;
import demo.page.DashboardPage;
import io.cucumber.java.en.When;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

import io.cucumber.java.en.Then;

import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Selenide.$$;
import static org.junit.jupiter.api.Assertions.*;

import io.cucumber.datatable.DataTable;
import org.junit.jupiter.api.Assertions;

public class ListOFLaborHourPercentageStepDef {
    DashboardPage dashboard = new DashboardPage();
    SelenideElementActions actions = new SelenideElementActions();

    @When("User Click On Labor Hour Percentage Section")
    public void user_click_on_Labor_Hour_Percentage_section() throws InterruptedException {
        actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("User Click on qualified facility tab")
    public void User_Click_on_qualified_facility_tab() throws InterruptedException {
        actions.click(dashboard.qualifiedFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("User is on the Labor Hour Percentage table section")
    public void User_is_on_the_Labor_Hour_Percentage_table_section(){
        Assertions.assertTrue(dashboard.labourHoursPercentageTableTitle.isDisplayed());
        Assertions.assertTrue(dashboard.labourHoursPercentageDate.isDisplayed());
    }

    @Then("User should see the following Contractor Labor Hour Percentage data")
    public void User_should_see_the_following_Contractor_Labor_Hour_Percentage_data(DataTable dataTable) {
        List<Map<String, String>> expectedRows = dataTable.asMaps(String.class, String.class);

        for (int i = 0; i < expectedRows.size(); i++) {
            Map<String, String> row = expectedRows.get(i);

            String actualContractorName = dashboard.contractorNameColumn.getText().trim();
            String actualLaborHour = dashboard.laborHourColumn.getText().trim();
            String actualApprenticeLaborHours = dashboard.apprenticeLaborHoursColumn.getText().trim();
            String actualQualifiedApprenticeLaborHours = dashboard.qualifiedApprentceLaborColumn.getText().trim();
            String actualLaborHourPercentage = dashboard.labourHourPercentageColumn.getText().trim();
            String actualShortHours = dashboard.shortHoursExtraHoursColumn.getText().trim();

            assertEquals(row.get("Contractor Name"), actualContractorName, "Contractor Name at row " + (i + 1));
            assertEquals(row.get("Labour Hours"), actualLaborHour, "Labour mismatch at row " + (i + 1));
            assertEquals(row.get("Apprentice Labor Hours"), actualApprenticeLaborHours, "Apprentice labor hours mismatch at row " + (i + 1));
            assertEquals(row.get("Qualified Apprentice Labor Hours"), actualQualifiedApprenticeLaborHours, "Qualified apprentice labor hours mismatch at row " + (i + 1));
            assertEquals(row.get("Labor Hours Percentage"), actualLaborHourPercentage, "Labor hours percentage mismatch at row " + (i + 1));
            assertEquals(row.get("Short Hours/Extra Hours"), actualShortHours, "Short hours mismatch at row " + (i + 1));
        }
    }

    @Then("User should see the following Qualified Facilities Labor Hour Percentage data")
    public void User_should_see_the_following_Qualified_Facilities_Labor_Hour_Percentage_data(DataTable dataTable) {
        List<Map<String, String>> expectedRows = dataTable.asMaps(String.class, String.class);

        for (int i = 0; i < expectedRows.size(); i++) {
            Map<String, String> row = expectedRows.get(i);

            String actualContractorName = dashboard.contractorNameColumn.getText().trim();
            String actualLaborHour = dashboard.laborHourColumn.getText().trim();
            String actualApprenticeLaborHours = dashboard.apprenticeLaborHoursColumn.getText().trim();
            String actualQualifiedApprenticeLaborHours = dashboard.qualifiedApprentceLaborColumn.getText().trim();
            String actualLaborHourPercentage = dashboard.labourHourPercentageColumn.getText().trim();
            String actualShortHours = dashboard.shortHoursExtraHoursColumn.getText().trim();
            String actualPenalty = dashboard.labourPercentagePenaltyColumn.getText().trim();


            assertEquals(row.get("Facility"), actualContractorName, "Contractor Name at row " + (i + 1));
            assertEquals(row.get("Labour Hours"), actualLaborHour, "Labour mismatch at row " + (i + 1));
            assertEquals(row.get("Apprentice Labor Hours"), actualApprenticeLaborHours, "Apprentice labor hours mismatch at row " + (i + 1));
            assertEquals(row.get("Qualified Apprentice Labor Hours"), actualQualifiedApprenticeLaborHours, "Qualified apprentice labor hours mismatch at row " + (i + 1));
            assertEquals(row.get("Labor Hours Percentage"), actualLaborHourPercentage, "Labor hours percentage mismatch at row " + (i + 1));
            assertEquals(row.get("Short Hours/Extra Hours"), actualShortHours, "Short hours mismatch at row " + (i + 1));
            assertEquals(row.get("Penalty"), actualPenalty, "Penalty mismatch at row " + (i + 1));
        }
    }

    @When("User on the Labor Hour Percentage dashboard")
    public void UserOnLaborHourDashboard() {
        Assertions.assertTrue(dashboard.laborHoursPercentageButton.isDisplayed());
    }

    @Then("User verify the following values match between card and table")
    public void User_verify_the_following_values_match_between_card_and_table(DataTable dataTable){
        List<String> metrics = dataTable.asList();

        for (int i = 1; i < metrics.size(); i++) {
            String metric = metrics.get(i);
            switch (metric) {
                case "Labor Hour %":
                    double cardLaborHourPercentage = Double.parseDouble(dashboard.cardLaborHourPercentageValue.getText().replace("%", "").trim());

                    double tableLaborHourPercentage = Double.parseDouble(dashboard.labourHourPercentageColumn.getText().replace("%", "").trim());

                    Assertions.assertEquals(tableLaborHourPercentage, cardLaborHourPercentage, 0.01,
                            "Mismatch: Labor Hour %");
                    break;

                case "Short Hours":
                    double cardShortHours = Double.parseDouble(dashboard.cardShortHoursValue.getText().trim());

                    double tableShortHours = Double.parseDouble(dashboard.shortHoursExtraHoursColumn.getText().trim());

                    Assertions.assertEquals(tableShortHours, cardShortHours,
                            "Mismatch: Short Hours");
                    break;

                case "Penalty":
                    double cardPenalty = Double.parseDouble(dashboard.underpaidPenalty.get(1).getText().replace("$", "").trim());

                    actions.click(dashboard.qualifiedFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));

                    double tablePenalty = Double.parseDouble(dashboard.labourPercentagePenaltyColumn.getText().replace("$", "").trim());

                    Assertions.assertEquals(tablePenalty, cardPenalty,
                            "Mismatch: Penalty");
                    break;

                default:
                    throw new IllegalArgumentException("Unsupported metric: " + metric);
            }
        }
    }


}
