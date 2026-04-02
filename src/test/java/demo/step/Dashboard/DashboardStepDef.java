package demo.step.Dashboard;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import demo.new_helper.SelenideElementActions;
import demo.page.*;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static java.lang.Thread.sleep;


public class DashboardStepDef {

    DashboardPage dashboard = new DashboardPage();
    CreateTaxPayerPage taxpayer = new CreateTaxPayerPage();;
    SelenideElementActions actions = new SelenideElementActions();
    CreateProjectPage project = new CreateProjectPage();
    QualifiedFacilityPage facility = new QualifiedFacilityPage();
    CreateTaxPayerPage taxpayerPage = new CreateTaxPayerPage();
    ContractorPage contractor = new ContractorPage();
    WageDocumentsPage wage = new WageDocumentsPage();
    ApprenticeProgramPage apprentice = new ApprenticeProgramPage();
    PayrollPage payroll = new PayrollPage();

    String dashboardFacilityname;
    String dashboardCounty;

    @When("Admin clicks on Dashboard submenu option")
    public void Admin_clicks_on_Dashboard_submenu_option(){
        actions.click(dashboard.dashboardTab.shouldBe(visible,Duration.ofSeconds(15)));
    }


    @When("the user is on the Dashboard page")
    public void the_user_is_on_the_Dashboard_page(){
        Assertions.assertTrue(dashboard.projectPeriodText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.facilityText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.supportingSiteText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.taxpayerText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.contractorText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.wageFileText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.apprenticeProgramText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.penaltiesText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.openIteamText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.prevailingWagesText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.apprenticeText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());

    }

    @When("the user views the Project Period section")
    public void the_user_views_the_Project_Period_section(){
        Assertions.assertTrue(dashboard.projectPeriodSection.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("the correct date should be displayed")
    public void the_correct_date_should_be_displayed(){
        actions.click(project.projectDetailsTab.shouldBe(visible, Duration.ofSeconds(15)));
        String createdate = project.projectDate.getText();
        String dates[] = createdate.split("-");
        String start = dates[0].trim();
        String end = dates[1].trim();
        actions.click(dashboard.dashboardTab.shouldBe(visible,Duration.ofSeconds(15)));
        String startDate= dashboard.startDateOfProject.getText();
        String endDate = dashboard.endDateOfProject.getText();
        Assertions.assertEquals(start,startDate);
        Assertions.assertEquals(end, endDate);
    }

    @When("the user views the Qualified Facility section")
    public void the_user_views_the_Qualified_Facility_section(){
        Assertions.assertTrue(dashboard.facilitySection.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("The correct Qualified Facility count should be displayed")
    public void The_correct_Qualified_Facility_count_should_be_displayed(){

        actions.click(facility.facilityTab.shouldBe(visible, Duration.ofSeconds(15)));
        if(facility.headerOfQualifiedDetails.exists() && taxpayer.cancelButton.exists()){
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            int count = Integer.parseInt(dashboard.facilityCount.get(1).getText());
            Assertions.assertEquals(0, count);
        }
        else if(facility.facilityTableHeader.exists()){
            ElementsCollection count = Selenide.$$x("//div[contains(@data-testid,'_name')]/div");
            int a = count.size();
            int b = 0 ;
            for(int i=0;i<=a;i++){
                if(dashboard.supportCount.get(i).is(visible)){
                      b++;
                }
            }
            System.out.println(b);
            int qualifiedFacilityCount = a-b;
            actions.click(dashboard.dashboardTab.shouldBe(visible,Duration.ofSeconds(15)));
            String value = dashboard.facilityCount.get(1).shouldBe(visible,Duration.ofSeconds(15)).getText();
            int countFacility = Integer.parseInt(value);
            Assertions.assertEquals(qualifiedFacilityCount,countFacility);

        }
        else {
            String address = facility.countyValue.getText();
            String facilityname = facility.facilityName.get(0).getText();
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            String dashboardFacilityName = dashboard.dashboardFacilityValue.get(0).getText();
            String county = dashboard.dashboardFacilityValue.get(1).getText();
            System.out.println(address);
            System.out.println(county);
            Assertions.assertEquals(dashboardFacilityName,facilityname);
            Assertions.assertTrue(county.contains(address));
        }
    }

    @Then("The correct Support Site count should be displayed")
    public void The_correct_Support_Site_count_should_be_displayed() throws InterruptedException {

        actions.click(facility.facilityTab.shouldBe(visible, Duration.ofSeconds(15)));
        if(facility.headerOfSupportingSiteDetails.is(Condition.visible)) {
            String facilityName = dashboard.supportingSiteFacilityName.getText();
            String county = dashboard.supportingSiteCountyName.getText();
            System.out.println(facilityName);
            System.out.println(county);
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            dashboardFacilityname = dashboard.dashboardSupportSiteFacilityName.get(0).getText();
            dashboardCounty = dashboard.dashboardSupportSiteFacilityName.get(1).getText();

            Assertions.assertEquals(facilityName,dashboardFacilityname);
            Assertions.assertTrue(dashboardCounty.contains(county));
        }
        else if(facility.facilityTableHeader.exists()){
            List<String> nameList = dashboard.facilitySupport.stream()
                    .map(el -> el.getText().trim())
                    .distinct()
                    .collect(Collectors.toList());
            int supportCount = nameList.size();

            if(supportCount>1) {
                actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
                int dashboardsupportCount = Integer.parseInt(dashboard.supportSiteCountValue.getText());
                sleep(1000);
                Assertions.assertEquals(supportCount,dashboardsupportCount);
             }

        }

        else{
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            int count = Integer.parseInt(dashboard.facilityCount.get(2).getText());
            Assertions.assertEquals(0, count);
        }
    }

    @When("the user views the Taxpayer section")
    public void the_user_views_the_Taxpayer_section(){
        Assertions.assertTrue(dashboard.taxpayerSection.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("The correct Taxpayer count should be displayed")
    public void The_correct_Taxpayer_count_should_be_displayed(){
        int dashboardTaxpayerCount = Integer.parseInt(dashboard.taxpayerCount.getText());
        System.out.println(dashboardTaxpayerCount);
        actions.click(taxpayerPage.taxpayerTab.shouldBe(visible,Duration.ofSeconds(15)));
        if(taxpayer.cancelButton.isDisplayed()){
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            Assertions.assertEquals(0, dashboardTaxpayerCount);
        }
        else if(taxpayerPage.editTaxpayerButton.isDisplayed()){
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            Assertions.assertEquals(1, dashboardTaxpayerCount);
        }
        else{
            ElementsCollection count = Selenide.$$x("//div[contains(@data-testid,'_fullName')]/div");
            int a = count.size();
            int taxpayerCount = 0 ;
            for(int i=0;i<=a;i++){
                if(dashboard.taxpayerReperesentativeCount.get(i).is(visible)){
                    taxpayerCount++;
                }
            }
            int qualifiedFacilityCount = a-taxpayerCount;
            actions.click(dashboard.dashboardTab.shouldBe(visible,Duration.ofSeconds(15)));
            Assertions.assertEquals(qualifiedFacilityCount, dashboardTaxpayerCount);
        }
    }

    @When("the user views the Contractor section")
    public void the_user_views_the_Contractor_section(){
        Assertions.assertTrue(dashboard.contractorSection.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("The correct Contractor count should be displayed")
    public void The_correct_Contractor_count_should_be_displayed() throws InterruptedException{
        int dashboardContractorCount = Integer.parseInt(dashboard.contractorCount.getText());
        System.out.println(dashboardContractorCount);
        actions.click(contractor.contractorsTab.shouldBe(visible,Duration.ofSeconds(15)));
        if(taxpayer.cancelButton.isDisplayed()){
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            Assertions.assertEquals(0, dashboardContractorCount);
        }
        else{
            sleep(2000);
            ElementsCollection count = Selenide.$$x("//div[contains(@data-testid,'_contractorCode')]/div[@class='truncate']");
            System.out.println(count.size());
            int totalElements = count.size();
            int dash = 0;
            for(int i=0;i<totalElements;i++){
                if(count.get(i).getText().equals("-")){
                    dash++;
                }
            }

//          long dashCount = count.stream().filter(el -> el.getText().trim().equals("-")).count();
            int validContractors = totalElements - dash;

            System.out.println("Total rows found: " + totalElements);
            System.out.println("Rows with '-': " + dash);
            System.out.println("Valid contractor count: " + validContractors);
            actions.click(dashboard.dashboardTab.shouldBe(visible,Duration.ofSeconds(15)));
            Assertions.assertEquals(validContractors, dashboardContractorCount,
                    "Mismatch: valid contractor count in table vs dashboard count");
        }
    }

    @When("the user views the Wage File section")
    public void the_user_views_the_Wage_File_section(){
        Assertions.assertTrue(dashboard.wageFileSection.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("The correct Wage File count should be displayed")
    public void The_correct_Wage_File_count_should_be_displayed(){
        int dashboardWageFileCount = Integer.parseInt(dashboard.wageFileCount.getText());
        System.out.println(dashboardWageFileCount);
        actions.click(wage.WageDeterminationsTab.shouldBe(visible,Duration.ofSeconds(15)));
        ElementsCollection count = Selenide.$$x("//div[contains(@data-testid,'_status')]/div/div/span");

            int a = count.size();
            int statusCount = 0;
            System.out.println(a);
            for(int i=0;i<a;i++){
                if(count.get(i).getText().equals("Complete")){
                    statusCount++;
                }
            }
            System.out.println(statusCount);
            actions.click(dashboard.dashboardTab.shouldBe(visible,Duration.ofSeconds(15)));
            Assertions.assertEquals(statusCount, dashboardWageFileCount);

    }

    @When("the user views the Apprentice Program section")
    public void the_user_views_the_Apprentice_Program_section(){
        Assertions.assertTrue(dashboard.apprenticeProgramSection.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("The correct Apprentice Program count should be displayed")
    public void The_correct_Apprentice_Program_count_should_be_displayed(){
        int dashboardApprenticeProgramCount = Integer.parseInt(dashboard.apprenticeProgramCount.getText());
        System.out.println(dashboardApprenticeProgramCount);
        actions.click(apprentice.apprenticeProgramTab.shouldBe(visible,Duration.ofSeconds(15)));
        if(apprentice.noIteamMessage.get(0).isDisplayed()){
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            Assertions.assertEquals(1, dashboardApprenticeProgramCount);
        }
        else {
            ElementsCollection count = Selenide.$$x("//div[contains(@data-testid,'_status')]/div/div/span");
            int a = count.size();
            System.out.println(a);
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            Assertions.assertEquals(a, dashboardApprenticeProgramCount);
        }
    }

    @When("the user views the open itam section")
    public void the_user_views_the_open_itam_section(){
        Assertions.assertTrue(dashboard.openIteamText.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(dashboard.openIteamSection.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }

    @Then("The correct RFI count should be displayed")
    public void The_correct_RFI_count_should_be_displayed(){

        actions.click(dashboard.rfiButton.shouldBe(visible,Duration.ofSeconds(15)));
        if(apprentice.noIteamMessage.get(0).isDisplayed()){
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            int dashboardRfiCount = Integer.parseInt(dashboard.rfiCount.getText());
            System.out.println(dashboardRfiCount);
            Assertions.assertEquals(0, dashboardRfiCount);
        }
        else {
            int RFICount = Integer.parseInt(dashboard.resultCount.get(2).getText());
            System.out.println(RFICount);
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            int dashboardRFICount = Integer.parseInt(dashboard.rfiCount.getText());
            Assertions.assertEquals(RFICount, dashboardRFICount);
        }
    }


    @Then("The correct Task count should be displayed")
    public void The_correct_Task_count_should_be_displayed(){

        actions.click(dashboard.taskButton.shouldBe(visible,Duration.ofSeconds(15)));
        if(apprentice.noIteamMessage.get(0).isDisplayed()){
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            int dashboardTaskCount = Integer.parseInt(dashboard.taskCount.getText());
            System.out.println(dashboardTaskCount);
            Assertions.assertEquals(0, dashboardTaskCount);
        }
        else {
            int taskCount = Integer.parseInt(dashboard.resultCount.get(2).getText());
            System.out.println(taskCount);
            actions.click(dashboard.dashboardTab.shouldBe(visible, Duration.ofSeconds(15)));
            int dashboardTaskCount = Integer.parseInt(dashboard.taskCount.getText());
            Assertions.assertEquals(taskCount, dashboardTaskCount);
        }
    }




}


//        actions.click(payroll.payrollSideMenubutton.shouldBe(visible,Duration.ofSeconds(15)));
//        actions.click(payroll.contractorDropDown.shouldBe(visible,Duration.ofSeconds(15)));
//        actions.click(payroll.dropdownValue.shouldBe(visible,Duration.ofSeconds(15)));
//        Thread.sleep(1000);
//        ElementsCollection rows = Selenide.$$x("//div[@data-testid='table-base-payroll-table']//tbody/tr");
//
//        int countStatus1 = 0;
//        int countStatus2 = 0;
//
//        for (SelenideElement row : rows) {
//            String statusText = row.$("//div[@data-testid='table-base-payroll-table']//tbody/tr/td[6]").getText(); // Get the last column (status column)
//
//            if (statusText.equals("Pending")) {
//                countStatus1++;
//            } else if (statusText.equals("Payroll")) {
//                countStatus2++;
//            }
//        }
//
//        // Store the results in a context or just use them here
//        System.out.println("Number of pending statuses: " + countStatus1);
//        System.out.println("Number of payroll statuses: " + countStatus2);
//        System.out.println("missded payroll count");
