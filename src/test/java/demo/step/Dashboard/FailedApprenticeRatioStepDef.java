package demo.step.Dashboard;

import demo.new_helper.SelenideElementActions;
import demo.page.DashboardPage;
import com.codeborne.selenide.ElementsCollection;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.fail;

import static com.codeborne.selenide.Condition.visible;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.codeborne.selenide.Selenide.$$;

import java.math.BigDecimal;

import io.cucumber.datatable.DataTable;

public class FailedApprenticeRatioStepDef {
    DashboardPage dashboard = new DashboardPage();
    SelenideElementActions actions = new SelenideElementActions();

    @When("User Click On Failed Apprentice Ratio Section")
    public void user_click_on_Failed_Apprentice_Ratio_section() throws InterruptedException {
        actions.click(dashboard.failedApprenticeRatioButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("User should see the following Failed Apprentice Ratio data")
    public void verify_failed_apprentice_ratio_table(DataTable dataTable) {
        List<Map<String, String>> expectedRows = dataTable.asMaps(String.class, String.class);

        for (int i = 0; i < expectedRows.size(); i++) {
            Map<String, String> row = expectedRows.get(i);

            String actualDate = dashboard.dateColumn.get(i).getText().trim();
            String actualFacility = dashboard.facilityColumn.get(i).getText().trim();
            String actualWorkgroup = dashboard.workgroupColumn.get(i).getText().trim();
            String actualApprenticeProgram = dashboard.apprenticeProgramColumn.get(i).getText().trim();
            String actualRequiredRatio = dashboard.requiredRatioColumn.get(i).getText().trim();
            String actualApprenticeCount = dashboard.apprenticeCountColumn.get(i).getText().trim();
            String actualjourneymanCount = dashboard.journeymanCountColumn.get(i).getText().trim();
            String actualApprenticeRatio = dashboard.apprenticeRatioColumn.get(i).getText().trim();
            String actualApprenticehours = dashboard.apprenticeHoursColumn.get(i).getText().trim();
            String actualJournymanHours = dashboard.journeymanHoursColumn.get(i).getText().trim();
            String actualApprenticeRatioHours = dashboard.apprenticeRatioHoursColumn.get(i).getText().trim();
            String actualunqualifiedApprenticehours = dashboard.unqualifiedApprenticeHoursColumn.get(i).getText().trim();
            String actualShortPayment = dashboard.apprebticeFailedShortPayColumn.get(i).getText().trim();

            assertEquals(row.get("Date"), actualDate, "Date mismatch at row " + (i + 1));
            assertEquals(row.get("Facility"), actualFacility, "Facility mismatch at row " + (i + 1));
            assertEquals(row.get("Workgroup"), actualWorkgroup, "Workgroup mismatch at row " + (i + 1));
            assertEquals(row.get("Apprentice Program"), actualApprenticeProgram, "Apprentice Program mismatch at row " + (i + 1));
            assertEquals(row.get("Required Ratio"), actualRequiredRatio, "Required Ratio mismatch at row " + (i + 1));
            assertEquals(row.get("Apprentice Count"), actualApprenticeCount, "Apprentice Count mismatch at row " + (i + 1));
            assertEquals(row.get("Journeyman Count"), actualjourneymanCount, "Journeyman Count mismatch at row " + (i + 1));
            assertEquals(row.get("Apprentice Ratio"), actualApprenticeRatio, "Apprentice Ratio mismatch at row " + (i + 1));
            assertEquals(row.get("Apprentice Hours"), actualApprenticehours, "Apprentice Hours mismatch at row " + (i + 1));
            assertEquals(row.get("Journeyman Hours"), actualJournymanHours, "Journeyman Hours mismatch at row " + (i + 1));
            assertEquals(row.get("Apprentice Ratio Hours"), actualApprenticeRatioHours, "Apprentice Ratio Hours mismatch at row " + (i + 1));
            assertEquals(row.get("Unqualified Apprentice Hours"), actualunqualifiedApprenticehours, "Unqualified Apprentice Hours mismatch at row " + (i + 1));
            assertEquals(row.get("Short Payment"), actualShortPayment, "Short Payment mismatch at row " + (i + 1));
        }
    }

    @Then("User should see {int} rows in the table")
    public void verifyRowCount(int expectedCount) {
        ElementsCollection rows = $$("table tbody tr");
        assertEquals(expectedCount, rows.size(), "Row count mismatch");
    }

    @Then("The short pay value should match the total from the table")
    public void verifyShortPayTotal() {


        String displayedShortPayText = dashboard.underpaidShortPay.get(1).getText();
        BigDecimal displayedShortPay = new BigDecimal(displayedShortPayText.replace("$", "").replace(",", "").trim());


        BigDecimal totalShortPay = dashboard.apprebticeFailedShortPayColumn.stream()
                .map(cell -> new BigDecimal(cell.getText().replace("$", "").replace(",", "").trim()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal roundedTotal = totalShortPay ; //.setScale(0, RoundingMode.HALF_UP);

        assertEquals(roundedTotal, displayedShortPay,
                "Short Pay mismatch! Expected " + roundedTotal + " but found " + displayedShortPay);
    }
}
