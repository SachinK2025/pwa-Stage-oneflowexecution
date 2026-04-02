package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class QualifiedFacilityPage {

    public SelenideElement facilityTab = Selenide.$x("//*[text()='Facilities']");

    public SelenideElement addQualifiedFacilitiesButton = Selenide.$x("//*[text()='Add Qualified Facility']");

    public SelenideElement headerOfQualifiedDetails = Selenide.$x("//span[@title='Qualified Facilities']");

    public SelenideElement facilityTableHeader
            = Selenide.$x("//tr[@data-testid='taxpayer-representative-table-header']");

    public SelenideElement countyValue
            = Selenide.$x("//article[@data-testid=\"facilities-details\"]/div/div/div/div[7]/div[2]/span");

    public SelenideElement supportingSiteFacilityName
            = Selenide.$x("//div[@data-testid='table-base-supporting-site-table']//div[contains(@data-testid,'_facilityName')]/div");

    public SelenideElement headerOfSupportingSiteDetails
            = Selenide.$x("//span[@title='Supporting Site']");

    public SelenideElement qualifiedFacilityNameLabel = Selenide.$x("//span[text()='Qualified Facility Name' and contains(@class, '*')]");

    public SelenideElement energyProgramLabel = Selenide.$x("//span[text()='Energy Program' and contains(@class, '*')]");

    public SelenideElement iRAEnergyCreditLabel = Selenide.$x("//span[text()='IRA Energy Credit' and contains(@class, '*')]");

    public SelenideElement constructionTypeLabel = Selenide.$x("//span[text()='Construction Type' and contains(@class, '*')]");

    public SelenideElement addressLabel = Selenide.$x("//span[text()='address' and contains(@class, '*')]");

    public SelenideElement facilityStatusLabel = Selenide.$x("//span[text()='Facility Status']");

    public SelenideElement constructionDateLabel = Selenide.$x("//span[text()='Construction Date' and contains(@class, '*')]");

    public SelenideElement qualifiedFacilityNameField = Selenide.$x("//input[@data-testid='facilityName']");

    public SelenideElement EnergyProgramDropdown = Selenide.$x("//span[contains(text(),'Energy Program')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement yesOptionCheckbox = Selenide.$x("//*[@id='iraEnergyCommunityTaxCreditYes']");

    public SelenideElement noOptionCheckbox = Selenide.$x("//*[@id='iraEnergyCommunityTaxCreditNo']");

    public SelenideElement ConstructionTypeDropdown = Selenide.$x("//span[contains(text(),'Construction Type')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement addressField = Selenide.$x("//*[@data-testid='address-input']");

    public SelenideElement ConstructionMonth = Selenide.$x("//span[text()='Construction Date']/../following::div//input[@name='month']");

    public SelenideElement ConstructionDay = Selenide.$x("//span[text()='Construction Date']/../following::div//input[@name='day']");

    public SelenideElement ConstructionYear = Selenide.$x("//span[text()='Construction Date']/../following::div//input[@name='year']");

    public ElementsCollection facilityName = Selenide.$$x("//article[@data-testid=\"facilities-details\"]/div/div/div/div[2]/div[2]/span");

    public SelenideElement facilityStatusDropdown = Selenide.$x("//span[contains(text(),'Facility Status')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement serviceDateMonth = Selenide.$x("//span[text()='In-service Date']/../following::div//input[@name='month']");

    public SelenideElement serviceDateDay = Selenide.$x("//span[text()='In-service Date']/../following::div//input[@name='day']");

    public SelenideElement serviceDateYear = Selenide.$x("//span[text()='In-service Date']/../following::div//input[@name='year']");

    public SelenideElement RecaptureEndDateMonth = Selenide.$x("//span[text()='Recapture End Date']/../following::div//input[@name='month']");

    public SelenideElement RecaptureEndDateDay = Selenide.$x("//span[text()='Recapture End Date']/../following::div//input[@name='day']");

    public SelenideElement RecaptureEndDateYear = Selenide.$x("//span[text()='Recapture End Date']/../following::div//input[@name='year']");

    public SelenideElement siteDescriptionField = Selenide.$x("//*[@data-testid='request-siteDescription-input']");

    public SelenideElement qualifiedFacilityIDValue = Selenide.$x("//span[text()='Facility ID']/../following::div/span");


}