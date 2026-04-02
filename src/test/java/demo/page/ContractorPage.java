package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class ContractorPage {

    public SelenideElement contractorsTab = Selenide.$x("//*[text()='Contractors']");

    public SelenideElement headerOfContractorDetails = Selenide.$x("//span[@title='contractor']");
    public SelenideElement headerOfSubcontractorDetails = Selenide.$x("//span[@title='subcontractor']");

    public SelenideElement fullView = Selenide.$x("//p[contains(text(),'full view')]");

    public SelenideElement clientText = Selenide.$x("//p[contains(text(),'Client')]");

    public SelenideElement addContractorAsTaxpayerCheckbox = Selenide.$x("//*[@id='checkbox-undefined']");

    public SelenideElement compactView = Selenide.$x("//p[contains(text(),'compact view')]");

    public SelenideElement expandAllButton   = Selenide.$x("//div[contains(text(),'Expand All')]");

    public ElementsCollection l0Rows = Selenide.$$x("//div[@data-testid='table-base-contractor-table']//table/tbody/tr[td[div[div[contains(text(),'L0')]]]]");

    public ElementsCollection allRows = Selenide.$$x("//div[@data-testid='table-base-contractor-table']//table/tbody/tr");

    public SelenideElement collapseAllButton = Selenide.$x("//div[contains(text(),'Collapse All')]");

    public SelenideElement addContractorsButton = Selenide.$x("//*[text()='Add contractor']");

    public SelenideElement TaxpayerNameLabel = Selenide.$x("//span[text()='Taxpayer Name' and contains(@class, '*')]");

    public SelenideElement contractorNameLabel = Selenide.$x("//span[text()='Contractor Name' and contains(@class, '*')]");

    public SelenideElement weekendingDateLabel = Selenide.$x("//span[text()='Weekending Day' and contains(@class, '*')]");

    public SelenideElement websiteLabel = Selenide.$x("//span[text()='website' and contains(@class, '*')]");

    public SelenideElement contractDateLabel = Selenide.$x("//span[text()='Contract Date' and contains(@class, '*')]");

    public SelenideElement startDateLabel = Selenide.$x("//span[text()='start date' and contains(@class, '*')]");

    public SelenideElement statusLabel = Selenide.$x("//span[text()='status' and contains(@class, '*')]");

    public SelenideElement taxpayerNameDropdown = Selenide.$x("//span[contains(text(),'Taxpayer Name')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement contractorNameField = Selenide.$x("//input[@data-testid='contractor-name-input']");

    public SelenideElement weekendinDayDropdown = Selenide.$x("//span[contains(text(),'Weekending Day')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement websiteInputBox = Selenide.$x("//input[@data-testid='contact-website-input']");

    public SelenideElement contractDateMonth = Selenide.$x("//span[text()='Contract Date']/../following::div//input[@name='month']");

    public SelenideElement contractDateDay = Selenide.$x("//span[text()='Contract Date']/../following::div//input[@name='day']");

    public SelenideElement contractDateYear = Selenide.$x("//span[text()='Contract Date']/../following::div//input[@name='year']");

    public SelenideElement startDateMonth = Selenide.$x("//span[text()='start date']/../following::div//input[@name='month']");

    public SelenideElement startDateDay = Selenide.$x("//span[text()='start date']/../following::div//input[@name='day']");

    public SelenideElement startDateYear = Selenide.$x("//span[text()='start date']/../following::div//input[@name='year']");

    public SelenideElement statusDropdown = Selenide.$x("//span[contains(text(),'status')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement contractorIDValue = Selenide.$x("//span[text()='Contractors ID']/../following::div/span");

    public SelenideElement processButton = Selenide.$x("//button[@data-testid = 'proceed-button']");

    public SelenideElement editContractor = Selenide.$x("//button[@data-testid='edit-block-contractor-details']");

    public ElementsCollection selectContractorName = Selenide.$$x("//div[@data-testid='table-base-contractor-table']//tbody//div[contains(@data-testid,'_contractorCode')]");
}