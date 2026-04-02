package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class CompliancePage {
    public SelenideElement complianceTab = Selenide.$x("//*[text()='Compliance']");

    public ElementsCollection tableData = Selenide.$$x("//div[contains(@data-testid,'table-base-contractor-compliance-table')]//table/tbody/tr/td[contains(text(),_contractorName)]/div");

    public  ElementsCollection underpiadSidePanelTableHeading= Selenide.$$x("//div[@data-testid='table-base-payroll-table']//thead//th");

    public ElementsCollection underpaidsidePanleTableRow = Selenide.$$x("//div[@data-testid='table-base-payroll-table']//tbody//tr");

    public ElementsCollection sidepanelquickSearchInputBox = Selenide.$$x("//input[@id='table-search']");

    public ElementsCollection sidePanelExportFileButton = Selenide.$$x("//button[@data-testid='export-data-button']");

    public ElementsCollection sidePanelCSVFormatButton = Selenide.$$x("//button[@data-testid='export-in-csv-button']");

    public ElementsCollection sidePanelXLSXFormatButton = Selenide.$$x("//button[@data-testid='export-in-xlsx-button']");

    public SelenideElement payrollContact = Selenide.$x("//span[contains(text(),'Payroll Contact')]/ancestor::div[contains(@class, 'flex')][1]/following-sibling::div//span");

    public SelenideElement contactNumber = Selenide.$x("//span[contains(text(),'Contact Number')]/ancestor::div[contains(@class, 'flex')][1]/following-sibling::div//span");

    public SelenideElement roleMissedpayrollSidePanel = Selenide.$x("//span[contains(text(),'Role')]/ancestor::div[contains(@class, 'flex')][1]/following-sibling::div//span");

    public SelenideElement emailMissedPayrollSidePanel  = Selenide.$x("//span[contains(text(),'Email')]/ancestor::div[contains(@class, 'flex')][1]/following-sibling::div//a");

    public SelenideElement sidePanelClose = Selenide.$x("//*[@role='dialog']//*[@data-testid='icon-close']");

    public ElementsCollection missedPayrollweekendingData = Selenide.$$x("//div[contains(@data-testid,'table-base-payroll-table')]//table/tbody/tr/td"); ///div

    public SelenideElement complianceFacilityTab = Selenide.$x("//button[@data-testid='tab-facilities']/p");

    public ElementsCollection facilityTableData = Selenide.$$x("//div[contains(@data-testid,'table-base-facility-compliance-table')]//table/tbody/tr/td[contains(text(),_contractorName)]/div");

    public ElementsCollection laboHoursSidePanelTableData = Selenide.$$x("//div[contains(@data-testid,'table-base-labor-hours-table')]//table/tbody/tr/td[contains(text(),_contractorName)]/div");

    public SelenideElement apprenticeRatioTabledata = Selenide.$x("//div[contains(@data-testid,'table-base-payroll-table')]");
}
