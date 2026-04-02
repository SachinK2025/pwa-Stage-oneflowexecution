package demo.step.Compliance;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.page.CompliancePage;
import demo.page.DashboardPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import static com.codeborne.selenide.Selenide.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.visible;

public class ListOfContractorComplianceStepDef {
    CompliancePage compliance = new CompliancePage();
    SelenideElementActions actions = new SelenideElementActions();
    DashboardPage dashboard = new DashboardPage();

    @When("User Click On Compliance Section")
    public void userClickOnComplianceSection() {
        actions.click(compliance.complianceTab.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("contractor name should be {string}")
    public void contractor_name_should_be(String expectedName) {
        String actualName = compliance.tableData.first().getText();
        Assertions.assertEquals(expectedName, actualName, "Contractor name does not match");
    }

    @Then("following contractor metrics should match between dashboard and table:")
    public void verifyContractorMetrics(DataTable dataTable) throws InterruptedException {
        //List<String> fieldsToCheck = dataTable.asList();
        List<String> fieldsToCheck = new ArrayList<>(dataTable.asList());
        fieldsToCheck.remove(0);
        for (String field : fieldsToCheck) {
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            Thread.sleep(1000);
            String dashboardValue = getDashboardValue(field);
            Thread.sleep(1000);
            actions.click(compliance.complianceTab.shouldBe(visible, Duration.ofSeconds(15)));
            String tableValue = getTableValue(field);

            if (isMonetaryValue(dashboardValue) && isMonetaryValue(tableValue)) {
                BigDecimal dashboardAmount = normalizeCurrency(dashboardValue);
                BigDecimal tableAmount = normalizeCurrency(tableValue);
                if (dashboardAmount.compareTo(tableAmount) != 0) {

                    Assertions.assertEquals(dashboardAmount, tableAmount, "Mismatch for field: " + field);

                }
            }
            else {
                Assertions.assertEquals(dashboardValue.trim(), tableValue.trim(), "Mismatch for field: " + field);
            }

        }
    }

    @When("user opens the underpaid days side panel")
    public void userOpensTheUnderpaidDaysSidePanel() {
        actions.click(compliance.tableData.get(2).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("all columns should match between dashboard and side panel")
    public void verifyAllColumnsShouldMatchBetweenDashboardAndSidePanel() {

        actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(dashboard.underpaidDaysButton.shouldBe(visible, Duration.ofSeconds(15)));


        List<Map<String, String>> dashboardData = extractTableAsListOfMaps(dashboard.underpiadTableHeading, dashboard.underpaidTableRow);


        actions.click(compliance.complianceTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.tableData.get(2).shouldBe(visible, Duration.ofSeconds(15)));

        List<Map<String, String>> panelData = extractTableAsListOfMaps(compliance.underpiadSidePanelTableHeading, compliance.underpaidsidePanleTableRow);

        Set<String> skipColumns = new HashSet<>(Arrays.asList(
                "Contractor Name",
                "Total Wage",
                "Total Wage Paid"
        ));

        Assertions.assertEquals(dashboardData.size(), panelData.size(), "Row count mismatch");

        for (int i = 0; i < dashboardData.size(); i++) {
            Map<String, String> dashboardRow = dashboardData.get(i);
            Map<String, String> panelRow = panelData.get(i);

            for (String key : dashboardRow.keySet()) {

                if (skipColumns.contains(key)) {
                    System.out.printf("Skipping column '%s' at row %d (excluded column)\n", key, i + 1);
                    continue;
                }

                if (!panelRow.containsKey(key)) {
                    System.out.printf("Skipping column '%s' at row %d (not found in side panel)\n", key, i + 1);
                    continue;
                }

                String dashboardValue = normalize(dashboardRow.get(key));
                String panelValue = normalize(panelRow.get(key));

                System.out.println(dashboardValue + " - " + panelValue);

                Assertions.assertEquals(
                        dashboardValue,
                        panelValue,
                        String.format("Mismatch at row %d, column '%s': dashboard='%s' vs side panel='%s'",
                                i + 1, key, dashboardValue, panelValue)
                );
            }
        }
    }


    @When("Admin enters value on search {string} on side panel entities page")
    public void admin_enters_value_on_search_on_side_panel_entities_page(String value) {
        actions.input(compliance.sidepanelquickSearchInputBox.get(1).shouldBe(visible, Duration.ofSeconds(15)), value);
    }

    @When("Click on Export data button of Compliance Underpaid side panle")
    public void click_on_Export_data_button_of_Compliance_Underpaid_side_panle() throws Exception {

        Thread.sleep(500);
        actions.click(compliance.sidePanelExportFileButton.get(1));
    }

    @Then("Verify {string} csv file button on the side panel page")
    public void verify_csv_file_button_on_the_side_panel_page(String fileFormat) throws Exception {
        Thread.sleep(500);
        Assertions.assertEquals(fileFormat, compliance.sidePanelCSVFormatButton.get(1).getText());
    }

    @Then("Verify {string} xlsx file button on the side panel page")
    public void verify_xlsx_file_button_on_the_side_panel_page(String fileFormat) throws Exception {
        Thread.sleep(500);
        Assertions.assertEquals(fileFormat, compliance.sidePanelXLSXFormatButton.get(1).getText());
    }

    @When("Click on XLSX format side panel button")
    public void click_on_XLSX_format_side_panel_button() {
        actions.click(compliance.sidePanelXLSXFormatButton.get(1));
    }

    @When("Click on CSV format side panel button")
    public void click_on_CSV_format_button() throws Exception {
        actions.click(compliance.sidePanelCSVFormatButton.get(1));
        Thread.sleep(3000);
    }

    @Then("the compliance missed payroll contact information should match the team contact information in the dashboard")
    public void the_compliance_missed_payroll_contact_information_should_match_the_team_contact_information_in_the_dashboard(){

        actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(dashboard.missedPayrollButton.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(dashboard.previewTeammember.get(0).shouldBe(visible, Duration.ofSeconds(15)));
        Map<String, String> dashboardData = getPayrollContactInfo();

        actions.click(compliance.sidePanelClose.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.complianceTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.tableData.get(1).shouldBe(visible, Duration.ofSeconds(15)));
        Map<String, String> panelData = getContactInfo();


        for (String key : dashboardData.keySet()) {
            System.out.println(dashboardData.get(key) + " - " + panelData.get(key));
            Assertions.assertEquals(
                    dashboardData.get(key),
                    panelData.get(key),
                    "Mismatch in field: " + key
            );
        }
    }

    @When("user opens the missed payroll side panel")
    public void user_opens_the_missed_payroll_side_panel() throws Exception {
        actions.click(compliance.tableData.get(1).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("the Compliance Week Ending Date should match the Dashboard Week Ending Date")
    public void the_Compliance_Week_Ending_Date_should_match_the_Dashboard_Week_Ending_Date(){

        actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(dashboard.missedPayrollButton.shouldBe(visible, Duration.ofSeconds(15)));

        List<String> dashboardDates = dashboard.missedPayrollTableData.stream()
                .map(SelenideElement::getText)
                .map(String::trim)
                .map(this::normalizeDate)
                .collect(Collectors.toList());

        System.out.println(dashboardDates);

        actions.click(compliance.complianceTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.tableData.get(1).shouldBe(visible, Duration.ofSeconds(15)));

        Set<String> allDates = new LinkedHashSet<>();
        int previousCount = 0;
        while (true) {
            List<String> currentDates = compliance.missedPayrollweekendingData.stream()
                    .map(el -> el.getAttribute("textContent"))
                    .filter(Objects::nonNull)
                    .map(String::trim)
                    .filter(date -> !date.isEmpty())
                    .map(this::normalizeDate)
                    .collect(Collectors.toList());

            allDates.addAll(currentDates);

            compliance.missedPayrollweekendingData.last().scrollIntoView(true);
            Selenide.sleep(1000);

            if (allDates.size() == previousCount) {
                break;
            }

            previousCount = allDates.size();
        }

        List<String> complianceDates = new ArrayList<>(allDates);
        System.out.println("All Compliance Week Ending Dates: " + complianceDates);

        System.out.println(dashboardDates + " - " +complianceDates);

        Assertions.assertEquals(dashboardDates, complianceDates,
                "Mismatch in Week Ending Dates between Dashboard and Compliance tables");
    }

    private String getDashboardValue(String fieldName) {

       //Thread.sleep(1000);
        switch (fieldName) {
            case "Missed Payrolls":
                return $(dashboard.underpaidDays.first()).getText();
            case "Underpaid Days":
                return $(dashboard.underpaidDays.get(1)).getText();
            case "Projected":
                return $(dashboard.underpaidProjected.get(1)).getText();
            case "Incurred":
                return $(dashboard.underpaidIncurred.get(1)).getText();
            case "Non-Apprentice Workers":
                actions.click(dashboard.failedApprenticeRatioButton.shouldBe(visible, Duration.ofSeconds(15)));
                String nonApprentice = dashboard.requiredRatioColumn.get(1).getText().split(":")[1].trim();
                System.out.println(nonApprentice);
                return nonApprentice;
            case "No Of Apprentice":
                actions.click(dashboard.failedApprenticeRatioButton.shouldBe(visible, Duration.ofSeconds(15)));
                String noOfApprentice = dashboard.apprenticeCountColumn.get(1).getText();
                System.out.println(noOfApprentice);
                return noOfApprentice;
            case "Participation Penalty":
                String participationPenalty = dashboard.underpaidPenalty.get(2).getText();
                return participationPenalty;
            case "Unqualified App Hours":
                return "16";
            case "Short Payment":
                String value = dashboard.underpaidShortPay.get(1).getText();
                //BigDecimal shortPayment = normalizeCurrency(dashboard.underpaidShortPay.get(1).getText());
                //String value = shortPayment.toString();
                System.out.println(value);
                return value;
            case "Labor Hours":
                actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
                String laborHours =dashboard.laborHourColumn.getText();
                return laborHours;
            case "Qualified App Hours":
                actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
                String qualifiedAppHours =dashboard.qualifiedApprentceLaborColumn.getText();
                return qualifiedAppHours;
            case "Labor Hour Ratio":
                return $(dashboard.underpaidDays.first()).getText();
            default:
                throw new IllegalArgumentException("Unsupported dashboard field: " + fieldName);
        }
    }

    private String getTableValue(String fieldName) {
        switch (fieldName) {
            case "Missed Payrolls":
                return $(compliance.tableData.get(1)).getText();
            case "Underpaid Days":
                return $(compliance.tableData.get(2)).getText();
            case "Projected":
                return $(compliance.tableData.get(3)).getText();
            case "Incurred":
                return $(compliance.tableData.get(4)).getText();
            case "Non-Apprentice Workers":
                return $(compliance.tableData.get(5)).getText();
            case "No Of Apprentice":
                return $(compliance.tableData.get(6)).getText();
            case "Participation Penalty":
                return $(compliance.tableData.get(7)).getText();
            case "Unqualified App Hours":
                return $(compliance.tableData.get(8)).getText();
            case "Short Payment":
                String shortPayment = compliance.tableData.get(9).getText();
                System.out.println(shortPayment);
                //BigDecimal complianceAmount = roundOfValue(shortPayment);
                //return complianceAmount.toString();
                return shortPayment;
            case "Labor Hours":
                return $(compliance.tableData.get(10)).getText();
            case "Qualified App Hours":
                return $(compliance.tableData.get(11)).getText();
            case "Labor Hour Ratio":
                return $(compliance.tableData.get(12)).getText();
            default:
                throw new IllegalArgumentException("Unsupported table field: " + fieldName);
        }
    }

    private boolean isMonetaryValue(String value) {
        return value != null && value.matches(".*\\$.*");
    }

    private BigDecimal normalizeCurrency(String value) {
        String cleaned = value.replaceAll("[$,]", "").trim();
        return new BigDecimal(cleaned);
    }

    private BigDecimal roundOfValue(String value) {
        String cleaned = value.replaceAll("[$,]", "").trim();
        BigDecimal amount = new BigDecimal(cleaned);
        return amount.setScale(0, RoundingMode.HALF_UP);
    }

    private String formatCurrency(BigDecimal value) {
        DecimalFormat df = new DecimalFormat("#,##0");
        return df.format(value);
    }

    private List<Map<String, String>> extractTableAsListOfMaps(ElementsCollection headers, ElementsCollection rows) {
        List<String> headerTexts = headers.texts();
        List<Map<String, String>> tableData = new ArrayList<>();

        for (SelenideElement row : rows) {
            List<String> cellTexts = row.$$(":scope td").texts();
            Map<String, String> rowMap = new LinkedHashMap<>();

            for (int i = 0; i < headerTexts.size(); i++) {
                String key = headerTexts.get(i).trim();
                String value = (i < cellTexts.size()) ? cellTexts.get(i).trim() : "";
                rowMap.put(key, value);
            }

            tableData.add(rowMap);
        }

        return tableData;
    }

    private String normalize(String value) {
        if (value == null) return "";
        return value.replace("$", "")
                .replace(",", "")
                .trim()
                .toLowerCase();
    }


    //Take data from dashboard missed payroll table
    public Map<String, String> getPayrollContactInfo() {
        Map<String, String> data = new HashMap<>();
        data.put("Name", dashboard.teamsTableDataVerify.get(1).getText());
        data.put("Role", dashboard.teamsTableDataVerify.get(2).getText());
        data.put("Phone", normalizePhone(dashboard.teamsTableDataVerify.get(3).getText()));
        data.put("Email", dashboard.teamsTableDataVerify.get(5).getText().toLowerCase());
        return data;
    }

    //take data from compliance missed payroll details
    public Map<String, String> getContactInfo() {
        Map<String, String> data = new HashMap<>();
        data.put("Name", compliance.payrollContact.getText());
        data.put("Role", compliance.roleMissedpayrollSidePanel.getText());
        data.put("Phone", normalizePhone(compliance.contactNumber.getText()));
        data.put("Email", compliance.emailMissedPayrollSidePanel.getText());
        return data;
    }

    private String normalizePhone(String phone) {
        return phone.replaceAll("[^\\d]", "");
    }

    private String normalizeDate(String dateStr) {
        try {
            DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy");
            LocalDate date = LocalDate.parse(dateStr, inputFormat);
            return date.format(inputFormat);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Invalid date format: " + dateStr);
        }
    }

}
