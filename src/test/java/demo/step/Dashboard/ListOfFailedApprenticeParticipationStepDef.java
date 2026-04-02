package demo.step.Dashboard;

import demo.new_helper.SelenideElementActions;
import demo.page.DashboardPage;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.codeborne.selenide.Selenide.$$;



public class ListOfFailedApprenticeParticipationStepDef {
    DashboardPage dashboard = new DashboardPage();
    SelenideElementActions actions = new SelenideElementActions();

    private String contractorName;
    private int nonApprenticeWorkers;
    private int apprentice;
    private int totalLaborHours;
    private double penaltyFromUI;

    @When("User Click On failed apprentice participation Section")
    public void user_click_on_failed_apprentice_participation_section() throws InterruptedException {
        actions.click(dashboard.failedApprenticeParticipationButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("User should see the Failed Apprentice Participation table")
    public void User_should_see_the_Failed_Apprentice_Participation_table(){
        Assertions.assertTrue(dashboard.tableDisplay.isDisplayed());
    }

    @Then("User verify the table contains the following data:")
    public void userVerifyTheTableContainsTheFollowingData(io.cucumber.datatable.DataTable dataTable) {
        // Read table row data (assuming single row as per your screenshot)
        SelenideElement row = $$("//div[@data-testid='table-base-project-failed-apprentice-table']//tbody//tr").first();

        contractorName = dashboard.contractorName.getText().trim();
        nonApprenticeWorkers = Integer.parseInt(dashboard.nonApprenticeWorkers.getText().trim());
        apprentice = Integer.parseInt(dashboard.apprentice.getText().trim());
        totalLaborHours = Integer.parseInt(dashboard.totalLaborHours.getText().trim());

        // Assertions against expected data
        String expectedContractorName = dataTable.cell(1, 0);
        int expectedNonApprenticeWorkers = Integer.parseInt(dataTable.cell(1, 1));
        int expectedApprentice = Integer.parseInt(dataTable.cell(1, 2));
        int expectedTotalLaborHours = Integer.parseInt(dataTable.cell(1, 3));

        assertEquals(expectedContractorName, contractorName, "Contractor name mismatch");
        assertEquals(expectedNonApprenticeWorkers, nonApprenticeWorkers, "Non apprentice worker count mismatch");
        assertEquals(expectedApprentice, apprentice, "Apprentice count mismatch");
        assertEquals(expectedTotalLaborHours, totalLaborHours, "Total labor hours mismatch");

        // Verify calculated total hours = nonApprentice * 40
        int calculatedHours = nonApprenticeWorkers * 40;
        System.out.println(calculatedHours);
        assertEquals(calculatedHours, totalLaborHours, "Calculated total hours do not match");
    }

    @Then("User verify the penalty calculation is correct with rate {int}")
    public void userVerifyThePenaltyCalculationIsCorrectWithRate(int rate) {
        SelenideElement row = $$("//div[@data-testid='table-base-project-failed-apprentice-table']//tbody//tr").first();
        String penaltyText = dashboard.penaltyText.getText().replace("$", "").replace(",", "").trim();
        penaltyFromUI = Double.parseDouble(penaltyText);
        System.out.printf("Penalty from UI: %f\n", penaltyFromUI);

        double expectedPenalty = ((double) totalLaborHours / nonApprenticeWorkers) * rate;
        System.out.printf("Penalty from UI: %f\n", expectedPenalty);
        assertEquals(expectedPenalty, penaltyFromUI, 0.01, "Penalty calculation mismatch");
    }

    @Then("Contractor count should be {string}")
    public void Contractor_count_should_be(String count){
        String contractorCount = dashboard.failedApprenticeContractorCount.getText().trim(); //$("div:has-text('Contractor') + div").getText().trim();
        //assertThat(contractorCount).isEqualTo(expectedCount);
        assertEquals(contractorCount,count, "Contractor count mismatch");
    }

    @Then("Penalty value should match penalty in table")
    public void Penalty_value_should_match_penalty_in_table(){
        String failedApprenticePenalty = dashboard.underpaidPenalty.get(2).getText().replace("$", "").replace(",", "").trim(); //$("div:has-text('Penalty') + div").getText().replace("$", "").replace(",", "").trim();
        String tablePenalty = dashboard.penaltyText.getText().replace("$", "").replace(",", "").trim(); //$$("table tbody tr td").get(4).getText().replace("$", "").replace(",", "").trim();
        int penalty = Integer.parseInt(failedApprenticePenalty);
        int tablePenaltys = (int) Math.round(Double.parseDouble(tablePenalty));
        assertEquals(penalty,tablePenaltys, "failed Apprentice Participation Penalty value mismatch");

    }

}
