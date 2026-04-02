package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class DashboardPage {
    public SelenideElement dashboardTab = Selenide.$x("//*[text()='Dashboard']");

    public SelenideElement projectPeriodText = Selenide.$x("//p[contains(text(),'project period')]");

    public SelenideElement facilityText = Selenide.$x("//p[contains(text(),'Qualified Facility')]");

    public SelenideElement supportingSiteText = Selenide.$x("//p[contains(text(),'Support Site')]");

    public SelenideElement taxpayerText = Selenide.$x("//p[contains(text(),'Taxpayer')]");

    public SelenideElement contractorText = Selenide.$x("//p[contains(text(),'Contractor')]");

    public SelenideElement wageFileText = Selenide.$x("//p[contains(text(),'Wages Files')]");

    public SelenideElement apprenticeProgramText = Selenide.$x("//p[contains(text(),'Apprentice Program')]");

    public SelenideElement penaltiesText = Selenide.$x("//p[contains(text(),'Penalties')]");

    public SelenideElement openIteamText = Selenide.$x("//p[contains(text(),'Open Items')]");

    public SelenideElement prevailingWagesText = Selenide.$x("//p[contains(text(),'Prevailing Wages')]");

    public SelenideElement apprenticeText = Selenide.$x("//p[contains(text(),'Apprenticeship')]");

    public SelenideElement projectPeriodSection = Selenide.$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[1]/div[1]");

    public SelenideElement startDateOfProject = Selenide.$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[1]/div[1]/p[2]");

    public SelenideElement endDateOfProject = Selenide.$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[1]/div[1]/p[3]");

    public SelenideElement facilitySection = Selenide.$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[1]/div[2]");

    public ElementsCollection dashboardFacilityValue = Selenide.$$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[1]/div[2]//div/span");

    public ElementsCollection facilityCount = Selenide.$$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[1]/div[2]/div/p");

    public SelenideElement supportSiteCountValue = Selenide.$x("//div[@class='flex-1 items-center justify-center px-4 pt-5 text-center']/p[2]");

    public ElementsCollection supportCount = Selenide.$$x("//div[contains(@data-testid,'_name')]/div/div/div");

    public SelenideElement supportingSiteFacilityName = Selenide.$x("//div[@data-testid='table-base-supporting-site-table']//div[contains(@data-testid,'_facilityName')]/div");

    public SelenideElement supportingSiteCountyName = Selenide.$x("//div[@data-testid='table-base-supporting-site-table']//div[contains(@data-testid,'_county')]/div/div/div[2]");

    public ElementsCollection dashboardSupportSiteFacilityName = Selenide.$$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[1]/div[2]/div[2]/div");

    public ElementsCollection facilitySupport = Selenide.$$x(".//div[contains(@class,'opacity-50')]/parent::div"); //("//div[contains(@data-testid,'_name')]/div/div");

    public SelenideElement supportCounty = Selenide.$x("//div[contains(@data-testid,'_county')]/div/div/div[2]");

    public SelenideElement taxpayerSection = Selenide.$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[2]/div[1]");

    public SelenideElement contractorSection = Selenide.$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[2]/div[2]");

    public SelenideElement wageFileSection = Selenide.$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[2]/div[3]/div[1]");

    public SelenideElement apprenticeProgramSection = Selenide.$x("//div/div[3]/div[2]/div/div/div/div[1]/div/div[2]/div[3]/div[2]");

    public SelenideElement taxpayerCount = Selenide.$x("//p[contains(text(),'Taxpayer')]/following-sibling::p");

    public SelenideElement contractorCount = Selenide.$x("//p[contains(text(),'Contractor')]/following-sibling::p");

    public SelenideElement wageFileCount = Selenide.$x("//p[contains(text(),'Wages Files')]/following-sibling::p");

    public SelenideElement apprenticeProgramCount = Selenide.$x("//p[contains(text(),'Apprentice Program')]/following-sibling::p");

    public ElementsCollection taxpayerReperesentativeCount = Selenide.$$x("//div[contains(@data-testid,'_fullName')]/div/div/div");

    public SelenideElement rfiCount = Selenide.$x("//p[contains(t dfext(),'RFI > 30 Days')]/following-sibling::p");

    public SelenideElement taskCount = Selenide.$x("//p[contains(text(),'Task > 30 Days')]/following-sibling::p");

    public SelenideElement rfiButton = Selenide.$x("//p[contains(text(),'RFI > 30 Days')]");

    public SelenideElement taskButton = Selenide.$x("//p[contains(text(),'Task > 30 Days')]");

    public SelenideElement openIteamSection = Selenide.$x("//p[contains(text(),'Open Items')]/../../../div");

    public ElementsCollection resultCount = Selenide.$$x("//div[contains(@data-testid,'pagination-text')]//following-sibling::b");

    //public SelenideElement taskButton = Selenide.$x("//p[contains(text(),'Missed Payroll')]");

    public SelenideElement underpaidDaysButton = Selenide.$x("//p[contains(text(), 'Underpaid Days' )]");

    // Table column locators
    public ElementsCollection underpaidTableRow = Selenide.$$x("//div[@data-testid='table-base-project-underpaid-table']//tbody//tr");
    public ElementsCollection underpiadTableHeading = Selenide.$$x("//div[@data-testid='table-base-project-underpaid-table']//thead//th");
    public ElementsCollection shortPayColumn = Selenide.$$x("//div[@data-testid='table-base-project-underpaid-table']//tbody//tr//td[12]");
    public ElementsCollection penaltyColumn = Selenide.$$x("//div[@data-testid='table-base-project-underpaid-table']//tbody//tr//td[14]");

    // Underpaid Days section locators
    public ElementsCollection underpaidShortPay = Selenide.$$x("//p[normalize-space(text())='Short Pay']/preceding-sibling::p");
    public ElementsCollection underpaidPenalty = Selenide.$$x("//p[normalize-space(text())='Penalty']/preceding-sibling::p");
    public ElementsCollection underpaidIncurred = Selenide.$$x("//p[normalize-space(text())='Incurred']/preceding-sibling::p");
    public ElementsCollection underpaidProjected = Selenide.$$x("//p[normalize-space(text())='Projected']/preceding-sibling::p");
    public ElementsCollection underpaidDays = Selenide.$$x("//p[normalize-space(text())='Days']/preceding-sibling::p");

    //Failed Apprentice Participation section xpath
    public SelenideElement failedApprenticeParticipationButton = Selenide.$x("//p[contains(text(), 'Failed Apprentice Participation' )]");

    public SelenideElement contractorName = Selenide.$x("//div[@data-testid='table-base-project-failed-apprentice-table']//tbody/tr/td[1]");
    public SelenideElement nonApprenticeWorkers = Selenide.$x("//div[@data-testid='table-base-project-failed-apprentice-table']//tbody/tr/td[2]");
    public SelenideElement apprentice = Selenide.$x("//div[@data-testid='table-base-project-failed-apprentice-table']//tbody/tr/td[3]");
    public SelenideElement totalLaborHours = Selenide.$x("//div[@data-testid='table-base-project-failed-apprentice-table']//tbody/tr/td[4]");
    public SelenideElement penaltyText = Selenide.$x("//div[@data-testid='table-base-project-failed-apprentice-table']//tbody/tr/td[5]");
    public SelenideElement tableDisplay = Selenide.$x("//div[@data-testid='table-base-project-failed-apprentice-table']");
    public SelenideElement failedApprenticeContractorCount = Selenide.$x("//p[normalize-space(text())='Contractor']/preceding-sibling::p");

    //Failed Apprentice ratio section xpath
    public SelenideElement failedApprenticeRatioButton = Selenide.$x("//p[contains(text(), 'Failed Apprentice Ratio' )]");
    public ElementsCollection dateColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[1]");
    public ElementsCollection facilityColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[2]");
    public ElementsCollection workgroupColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[3]");
    public ElementsCollection apprenticeProgramColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[4]");
    public ElementsCollection requiredRatioColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[5]");
    public ElementsCollection apprenticeCountColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[6]");
    public ElementsCollection journeymanCountColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[7]");
    public ElementsCollection apprenticeRatioColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[8]");
    public ElementsCollection apprenticeHoursColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[9]");
    public ElementsCollection journeymanHoursColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[10]");
    public ElementsCollection apprenticeRatioHoursColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[11]");
    public ElementsCollection unqualifiedApprenticeHoursColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[12]");
    public ElementsCollection apprebticeFailedShortPayColumn = Selenide.$$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']//tbody/tr/td[13]");
    public SelenideElement failedApprenticeRatioTableData = Selenide.$x("//div[@data-testid='table-base-project-failedapprenticeRatio-table']");

    //Labor Hour percentage
    public SelenideElement laborHoursPercentageButton = Selenide.$x("//p[contains(text(), 'Labor Hour Percentage' )]");
    public SelenideElement contractorNameColumn = Selenide.$x("//div[@data-testid='table-base-project-apprentice-table']//tbody/tr/td[1]");
    public SelenideElement laborHourColumn = Selenide.$x("//div[@data-testid='table-base-project-apprentice-table']//tbody/tr/td[2]");
    public SelenideElement apprenticeLaborHoursColumn = Selenide.$x("//div[@data-testid='table-base-project-apprentice-table']//tbody/tr/td[3]");
    public SelenideElement qualifiedApprentceLaborColumn = Selenide.$x("//div[@data-testid='table-base-project-apprentice-table']//tbody/tr/td[4]");
    public SelenideElement labourHourPercentageColumn = Selenide.$x("//div[@data-testid='table-base-project-apprentice-table']//tbody/tr/td[5]");
    public SelenideElement shortHoursExtraHoursColumn = Selenide.$x("//div[@data-testid='table-base-project-apprentice-table']//tbody/tr/td[6]");

    //Labor Hour percentage Qualified facility
    public SelenideElement qualifiedFacilityTab = Selenide.$x("//p[contains(text(), 'Qualified Facilities')]");
    public SelenideElement labourPercentagePenaltyColumn = Selenide.$x("//div[@data-testid='table-base-project-apprentice-table']//tbody/tr/td[7]");
    public  ElementsCollection qualifiedFacilityTable = Selenide.$$x("//div[@data-testid='table-base-project-apprentice-table']//tbody/tr/td/div");

    //Labour Hours Percentage Section
    public SelenideElement cardLaborHourPercentageValue = Selenide.$x("//p[contains(text(),'Labor Hour %')]/preceding-sibling::p");
    public SelenideElement cardShortHoursValue = Selenide.$x("//p[contains(text(),'Short Hours')]/preceding-sibling::p");

    public SelenideElement labourHoursPercentageTableTitle = Selenide.$x("//span[@title='Labor Hour Percentage - 15% ']");

    public SelenideElement labourHoursPercentageDate = Selenide.$x("//span[contains(text(),'Labor Hour Percentage')]/ancestor::div[contains(@class,'items-center')]/following-sibling::div//span");

    public SelenideElement missedPayrollButton = Selenide.$x("//p[contains(text(), 'Missed Payroll' )]");
    public SelenideElement missedPayrollTableDisplay = Selenide.$x("//div[@data-testid='table-base-project-missing-table']");

    //Team member locator
    public ElementsCollection previewTeammember = Selenide.$$x("//button[@data-testid='preview-team-member']");
    public SelenideElement teamMemberHeading = Selenide.$x("//h2[@title = 'A1 Building Solutions, Inc. team contact']");
    public SelenideElement teamMemberSubHeading = Selenide.$x("//span[contains(text(),'Team Members')]");
    public SelenideElement teamMemberCheckbox = Selenide.$x("//div[@data-testid='table-base-team-member-list']//tbody/tr/td[1]");

    public ElementsCollection teamsTableDataVerify = Selenide.$$x("//div[@data-testid='table-base-team-member-list']//tbody/tr/td");

    public ElementsCollection missedPayrollTableData = Selenide.$$x("//div[@data-testid='table-base-project-missing-table']//tbody/tr/td[2]");

}
