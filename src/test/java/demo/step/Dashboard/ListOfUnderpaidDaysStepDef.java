package demo.step.Dashboard;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.page.DashboardPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.fail;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.codeborne.selenide.Selenide.$$;
import java.math.BigDecimal;
import io.cucumber.datatable.DataTable;
import org.junit.jupiter.api.Assertions;


public class ListOfUnderpaidDaysStepDef {
    DashboardPage dashboard = new DashboardPage();
    SelenideElementActions actions = new SelenideElementActions();
    double totalShortPay;
    double totalPenalty;

    @When("User Click On Underpaid days Section")

    public void user_click_on_underpaid_days_section() throws InterruptedException {
        actions.click(dashboard.underpaidDaysButton.shouldBe(visible, Duration.ofSeconds(15)));
    }
    @Then("User should see the following employee data")
    public void User_should_see_the_following_employee_data(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> expectedRows = dataTable.asMaps(String.class, String.class);

        ElementsCollection rows = $$("div[data-testid='table-base-project-underpaid-table'] tbody tr");

        assertEquals(expectedRows.size(), rows.size(), "Row count mismatch");

        for (int i = 0; i < expectedRows.size(); i++) {
            Map<String, String> expected = expectedRows.get(i);
            SelenideElement row = rows.get(i);
            ElementsCollection cells = row.$$x(".//td");

            assertEquals(expected.get("Weekending Date"), cells.get(0).text().trim(), "Weekending Date mismatch at row " + (i + 1));
            assertEquals(expected.get("Contractor Name"), cells.get(1).text().trim(), "Contractor Name mismatch at row " + (i + 1));
            assertEquals(expected.get("Employee Name"), cells.get(2).text().trim(), "Employee Name mismatch at row " + (i + 1));
            assertEquals(expected.get("Job Title"), cells.get(3).text().trim(), "Job Title mismatch at row " + (i + 1));
            assertEquals(expected.get("Work Classification"), cells.get(4).text().trim(), "Work Classification mismatch at row " + (i + 1));
        }
    }

    @Then("User should see the following wage data")
    public void User_should_see_the_following_wage_data(DataTable dataTable) {
        List<Map<String, String>> expectedRows = dataTable.asMaps(String.class, String.class);
        ElementsCollection rows = $$x("//div[@data-testid='table-base-project-underpaid-table']//tbody//tr");

        assertEquals(expectedRows.size(), rows.size() , "Row count mismatch");

        for (int i = 0; i < expectedRows.size(); i++) {
            Map<String, String> expected = expectedRows.get(i);
            ElementsCollection cells = rows.get(i).$$("td");

            BigDecimal prevailingWageRate = parseMoney(expected.get("Prevailing Wage Rate"));
            BigDecimal wagePaid = parseMoney(expected.get("Wage Paid"));
            BigDecimal prevailingFringeRate = parseMoney(expected.get("Prevailing Fringe Rate"));
            BigDecimal fringePaid = parseMoney(expected.get("Fringe Paid"));
            String resolveByExpected = expected.get("Resolve By");
            BigDecimal penaltyExpected = parseMoney(expected.get("Penalty"));

            BigDecimal totalWage = prevailingWageRate.add(prevailingFringeRate);
            BigDecimal totalWagePaid = wagePaid.add(fringePaid);

            BigDecimal uiPrevailingWageRate = parseMoney(cells.get(5).text());
            BigDecimal uiWagePaid = parseMoney(cells.get(6).text());
            BigDecimal uiFringeRate = parseMoney(cells.get(7).text());
            BigDecimal uiFringePaid = parseMoney(cells.get(8).text());
            BigDecimal uiTotalWage = parseMoney(cells.get(9).text());
            BigDecimal uiTotalWagePaid = parseMoney(cells.get(10).text());
            BigDecimal uiShortPay = parseMoney(cells.get(11).text());
            String uiResolveBy = cells.get(12).text();
            BigDecimal uiPenalty = parseMoney(cells.get(13).text());

            assertEquals(prevailingWageRate, uiPrevailingWageRate, "Prevailing Wage Rate mismatch");
            assertEquals(wagePaid, uiWagePaid , "Wage Paid mismatch");
            assertEquals(prevailingFringeRate, uiFringeRate, "Fringe Rate mismatch");
            assertEquals(fringePaid, uiFringePaid, "Fringe Paid mismatch");
            assertEquals(resolveByExpected, uiResolveBy, "Resolve By mismatch");
            assertEquals(penaltyExpected, uiPenalty , "Penalty mismatch");

            assertEquals(totalWage, uiTotalWage, "Total Wage mismatch");
            assertEquals(totalWagePaid, uiTotalWagePaid, "Total Wage Paid mismatch");
            System.out.println(totalWage);
            System.out.println(uiTotalWage);
            System.out.println(uiTotalWagePaid);
            System.out.println(uiShortPay);
            System.out.println(totalWagePaid);

            BigDecimal shortPayCalc1 = totalWage.subtract(totalWagePaid).multiply(BigDecimal.valueOf(40));
            BigDecimal shortPayCalc2 = prevailingWageRate.subtract(wagePaid).multiply(BigDecimal.valueOf(40));

            System.out.println(shortPayCalc1);
            System.out.println(shortPayCalc2);

            if (shortPayCalc1.compareTo(uiShortPay) == 0) {
                System.out.println("Short Pay matched with (Total Wage - Total Wage Paid) * total hours");
                assertEquals(shortPayCalc1, uiShortPay , "Short Pay mismatch");
            } else if (shortPayCalc2.compareTo(uiShortPay) == 0) {
                System.out.println("Short Pay matched with (Prevailing Wage Rate - Wage Paid) * total hours");
                assertEquals(shortPayCalc2, uiShortPay , "Short Pay mismatch");
            } else {
                fail("Short Pay mismatch! UI shows: " + uiShortPay +
                        ", Calculated1: " + shortPayCalc1 +
                        ", Calculated2: " + shortPayCalc2);
            }

        }
    }
    private BigDecimal parseMoney(String text) {
        String clean = text.replace("$", "").replace(",", "").trim();
        if (!clean.matches("-?\\d+(\\.\\d{1,2})?")) {
            throw new IllegalArgumentException("Invalid money format: " + text);
        }
        return new BigDecimal(clean);
    }

    @When("User calculates total Short Pay and Penalty from the table")
    public void calculateTableTotals() {
        // Calculate Short Pay total
        totalShortPay = dashboard.shortPayColumn.texts().stream()
                .mapToDouble(val -> Double.parseDouble(val.replace("$", "").replace(",", "").trim()))
                .sum();
        System.out.println("Total Short Pay: " + totalShortPay);

        // Calculate Penalty total
        totalPenalty = dashboard.penaltyColumn.texts().stream()
                .mapToDouble(val -> Double.parseDouble(val.replace("$", "").replace(",", "").trim()))
                .sum();
        System.out.println("Total Penalty: " + totalPenalty);
    }

    @Then("User verifies the totals match the values in the Underpaid Days section")
    public void verifyUnderpaidDaysTotals() {
        double displayedShortPay = Double.parseDouble(dashboard.underpaidShortPay.get(0).getText()
                .replace("$", "").replace(",", "").trim());
        double displayedPenalty = Double.parseDouble(dashboard.underpaidPenalty.get(0).getText()
                .replace("$", "").replace(",", "").trim());
        double displayedIncurred = Double.parseDouble(dashboard.underpaidIncurred.get(1).getText()
                .replace("$", "").replace(",", "").trim());
        double displayedProjected = Double.parseDouble(dashboard.underpaidProjected.get(1).getText()
                .replace("$", "").replace(",", "").trim());
        int displayedDays = Integer.parseInt(dashboard.underpaidDays.get(1).getText()
                .replace("$", "").replace(",", "").trim());

        System.out.println("Displayed incurred: " + displayedIncurred);
        System.out.println("Displayed Short-Pay: " + displayedShortPay);
        System.out.println("Displayed Penalty: " + displayedPenalty);
        System.out.println("Displayed projected: " + displayedProjected);
        System.out.println("Displayed Days: " + displayedDays);

        // Verify short pay (allowing rounding difference if needed)
        Assertions.assertEquals(Math.round(totalShortPay), displayedShortPay,
                "Short Pay total does not match with Underpaid Days section");

        // Verify penalty
        Assertions.assertEquals(totalPenalty, displayedPenalty,
                "Penalty total does not match with Underpaid Days section");

        // Verify incurred
        Assertions.assertEquals(0, displayedIncurred,
                "Incurred value is not matching");

        // Verify Projected
        Assertions.assertEquals(totalPenalty, displayedProjected,
                "Projected value is not matching");

        // Verify underpaid days
        Assertions.assertEquals(1, displayedDays,
                "Incurred value is not matching");
    }


}
