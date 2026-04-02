package demo.step.Compliance;

import demo.new_helper.SelenideElementActions;
import demo.page.CompliancePage;
import demo.page.DashboardPage;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public class ListOfFacilityComplianceStepDef {
    CompliancePage compliance = new CompliancePage();
    SelenideElementActions actions = new SelenideElementActions();
    DashboardPage dashboard = new DashboardPage();

    @When("User Click On Compliance facility tab Section")
    public void User_Click_On_Compliance_facility_tab_Section() {
        actions.click(compliance.complianceFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("following facility data should be match with dashboard data")
    public void following_facility_data_should_be_match_with_dashboard_data(DataTable dataTable) throws InterruptedException {
        //List<String> fieldsToCheck = dataTable.asList();
        List<String> fieldsToCheck = new ArrayList<>(dataTable.asList());
        fieldsToCheck.remove(0);
        for (String field : fieldsToCheck) {
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            Thread.sleep(1000);
            String dashboardValue = getDashboardValue(field);
            Thread.sleep(1000);
            actions.click(compliance.complianceTab.shouldBe(visible, Duration.ofSeconds(15)));
            actions.click(compliance.complianceFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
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

    @Then("The Compliance Facility Labour Hour table data should match the Labour Hours Percentage data in the Dashboard")
    public void The_Compliance_Facility_Labour_Hour_table_data_should_match_the_Labour_Hours_Percentage_data_in_the_Dashboard(){

        actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(dashboard.qualifiedFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
        Map<String, String> dashboardData = getDashboardLaborHours();


        actions.click(compliance.complianceTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.complianceFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.facilityTableData.get(1).shouldBe(visible, Duration.ofSeconds(15)));
        Map<String, String> panelData = getComplianceLaborHours();


        for (String key : dashboardData.keySet()) {
            System.out.println(dashboardData.get(key) + " - " + panelData.get(key));
            Assertions.assertEquals(
                    dashboardData.get(key),
                    panelData.get(key),
                    "Mismatch in field: " + key
            );
        }
    }

    @When("User click on labor hour")
    public void User_click_on_labor_hour() {
        actions.click(compliance.complianceFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.facilityTableData.get(1).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("User click on apprentice ratio side panel")
    public void User_click_on_apprentice_ratio_side_panel() {
        actions.click(compliance.complianceFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.facilityTableData.get(3).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Apprentice ratio all columns should match with dashboard data")
    public void Apprentice_ratio_all_columns_should_match_with_dashboar_data() throws InterruptedException{

        actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(dashboard.failedApprenticeRatioButton.shouldBe(visible, Duration.ofSeconds(15)));
        Thread.sleep(5000);


        List<Map<String, String>> dashboardData = extractTableAsListOfMaps(dashboard.failedApprenticeRatioTableData);


        actions.click(compliance.complianceTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.complianceFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
        actions.click(compliance.facilityTableData.get(3).shouldBe(visible, Duration.ofSeconds(15)));


        List<Map<String, String>> complianceData = extractTableAsListOfMaps(compliance.apprenticeRatioTabledata);

        Assertions.assertEquals(dashboardData.size(), complianceData.size(), "Row count mismatch");

        // Map compliance column names -> dashboard column names
        Map<String, String> columnMapping = new HashMap<>();
        columnMapping.put("Date", "Date");
        columnMapping.put("Work Group", "Workgroup");
        columnMapping.put("Apprentice Program", "Apprentice Program");
        columnMapping.put("Required Ratio", "Required Ratio");
        columnMapping.put("# Apprentice", "Apprentice Count");
        columnMapping.put("# Journeyman", "Journeyman Count");
        columnMapping.put("Apprentice Ratio", "Apprentice Ratio");
        columnMapping.put("Apprentice Hours", "Apprentice Hours");
        columnMapping.put("Journeyman Hours", "Journeyman Hours");
        columnMapping.put("Apprentice Ratio (Hrs)", "Apprentice Ratio Hours");
        // add more mappings if needed

        for (int i = 0; i < dashboardData.size(); i++) {
            Map<String, String> dashboardRow = dashboardData.get(i);
            Map<String, String> complianceRow = complianceData.get(i);

            for (Map.Entry<String, String> entry : columnMapping.entrySet()) {
                String complianceColumn = entry.getKey();
                String dashboardColumn = entry.getValue();

                String dashboardValue = dashboardRow.get(dashboardColumn).trim();
                String complianceValue = complianceRow.get(complianceColumn).trim();

                System.out.printf("Row %d, %s: dashboard='%s' vs compliance='%s'%n",
                        i + 1, complianceColumn, dashboardValue, complianceValue);

                Assertions.assertEquals(
                        dashboardValue,
                        complianceValue,
                        String.format("Mismatch at row %d, column %s: dashboard='%s' vs compliance='%s'",
                                i + 1, complianceColumn, dashboardValue, complianceValue)
                );
            }
        }


    }

    private String getDashboardValue(String fieldName) {
        //Thread.sleep(1000);
        switch (fieldName) {
            case "Facility":
                actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
                actions.click(dashboard.qualifiedFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
                String dashbaordfacilityName = dashboard.qualifiedFacilityTable.get(0).getText();
                return dashbaordfacilityName;
            case "Labour Hour %":
                actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
                String labourHours = dashboard.labourHourPercentageColumn.getText();
                return labourHours;
            case "Labour Hour Penalty":
                actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
                actions.click(dashboard.qualifiedFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
                String labourPenalty = dashboard.labourPercentagePenaltyColumn.getText();
                return labourPenalty;
            case "Apprentice Ratio (Days)":
                String apprenticeRatio = dashboard.underpaidDays.get(2).getText();
                return apprenticeRatio;
            case "# Journeyman":
                actions.click(dashboard.failedApprenticeRatioButton.shouldBe(visible, Duration.ofSeconds(15)));
                String nonApprentice = dashboard.requiredRatioColumn.get(1).getText().split(":")[1].trim();
                System.out.println(nonApprentice);
                return nonApprentice;
            case "# Apprentice":
                actions.click(dashboard.failedApprenticeRatioButton.shouldBe(visible, Duration.ofSeconds(15)));
                String noOfApprentice = dashboard.apprenticeCountColumn.get(1).getText();
                System.out.println(noOfApprentice);
                return noOfApprentice;
            default:
                throw new IllegalArgumentException("Unsupported dashboard field: " + fieldName);
        }
    }

    private String getTableValue(String fieldName) {
        switch (fieldName) {
            case "Facility":
                return $(compliance.facilityTableData.get(0)).getText();
            case "Labour Hour %":
                return $(compliance.facilityTableData.get(1)).getText();
            case "Labour Hour Penalty":
                return $(compliance.facilityTableData.get(2)).getText();
            case "Apprentice Ratio (Days)":
                return $(compliance.facilityTableData.get(3)).getText();
            case "# Journeyman":
                return $(compliance.facilityTableData.get(4)).getText();
            case "# Apprentice":
                return $(compliance.facilityTableData.get(5)).getText();
            default:
                throw new IllegalArgumentException("Unsupported table field: " + fieldName);
        }
    }

    private String getDashboardFailedApprenticeRatioValue(String fieldName) {
        //Thread.sleep(1000);
        switch (fieldName) {
            case "Facility":
                actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
                actions.click(dashboard.qualifiedFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
                String dashbaordfacilityName = dashboard.qualifiedFacilityTable.get(0).getText();
                return dashbaordfacilityName;
            case "Labour Hour %":
                actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
                String labourHours = dashboard.labourHourPercentageColumn.getText();
                return labourHours;
            case "Labour Hour Penalty":
                actions.click(dashboard.laborHoursPercentageButton.shouldBe(visible, Duration.ofSeconds(15)));
                actions.click(dashboard.qualifiedFacilityTab.shouldBe(visible, Duration.ofSeconds(15)));
                String labourPenalty = dashboard.labourPercentagePenaltyColumn.getText();
                return labourPenalty;
            case "Apprentice Ratio (Days)":
                String apprenticeRatio = dashboard.underpaidDays.get(2).getText();
                return apprenticeRatio;
            case "# Journeyman":
                actions.click(dashboard.failedApprenticeRatioButton.shouldBe(visible, Duration.ofSeconds(15)));
                String nonApprentice = dashboard.requiredRatioColumn.get(1).getText().split(":")[1].trim();
                System.out.println(nonApprentice);
                return nonApprentice;
            case "# Apprentice":
                actions.click(dashboard.failedApprenticeRatioButton.shouldBe(visible, Duration.ofSeconds(15)));
                String noOfApprentice = dashboard.apprenticeCountColumn.get(1).getText();
                System.out.println(noOfApprentice);
                return noOfApprentice;
            default:
                throw new IllegalArgumentException("Unsupported dashboard field: " + fieldName);
        }
    }



    private boolean isMonetaryValue(String value) {
        return value != null && value.matches(".*\\$.*"); // crude but effective check for $
    }

    private BigDecimal normalizeCurrency(String value) {

        String cleaned = value.replaceAll("[$,]", "").trim();
        return new BigDecimal(cleaned);
    }

    public Map<String, String> getDashboardLaborHours() {
        Map<String, String> data = new HashMap<>();
        data.put("Facility", dashboard.qualifiedFacilityTable.get(0).getText());
        data.put("Labor Hours", dashboard.qualifiedFacilityTable.get(1).getText());
        data.put("Apprentice Labor Hours",dashboard.qualifiedFacilityTable.get(2).getText());
        data.put("Qualified Apprentice Labor Hours",dashboard.qualifiedFacilityTable.get(3).getText());
        data.put("Labor Hours Percentage",dashboard.qualifiedFacilityTable.get(4).getText());
        data.put("Short/Extra Hours",dashboard.qualifiedFacilityTable.get(5).getText());
        data.put("Penalty",dashboard.qualifiedFacilityTable.get(6).getText());
        return data;
    }

    public Map<String, String> getComplianceLaborHours() {
        Map<String, String> data = new HashMap<>();
        data.put("Facility", compliance.laboHoursSidePanelTableData.get(0).getText());
        data.put("Labor Hours", compliance.laboHoursSidePanelTableData.get(1).getText());
        data.put("Apprentice Labor Hours",compliance.laboHoursSidePanelTableData.get(2).getText());
        data.put("Qualified Apprentice Labor Hours", compliance.laboHoursSidePanelTableData.get(3).getText());
        data.put("Labor Hours Percentage", compliance.laboHoursSidePanelTableData.get(4).getText());
        data.put("Short/Extra Hours", compliance.laboHoursSidePanelTableData.get(5).getText());
        data.put("Penalty", compliance.laboHoursSidePanelTableData.get(6).getText());
        return data;
    }



    private String normalizePercentage(String value) {
        return value.replace("%", "").trim();
    }

    private List<Map<String, String>> extractTableAsListOfMaps(SelenideElement table) {
        List<Map<String, String>> tableData = new ArrayList<>();


        List<String> headers = table.$$(":scope thead th")
                .texts()
                .stream()
                .map(String::trim)
                .toList();


        ElementsCollection rows = table.$$(":scope tbody tr");

        for (SelenideElement row : rows) {
            List<String> cells = row.$$(":scope td")
                    .texts()
                    .stream()
                    .map(String::trim)
                    .toList();

            Map<String, String> rowData = new LinkedHashMap<>();


            for (int i = 0; i < headers.size() && i < cells.size(); i++) {
                rowData.put(headers.get(i), cells.get(i));
            }

            tableData.add(rowData);
        }

        return tableData;
    }
}
