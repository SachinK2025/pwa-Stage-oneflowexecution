package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class ProgramsPages {
    public SelenideElement referenceLabel = Selenide.$x("//span[contains(text(),'reference')]");

    public SelenideElement programNameLabel = Selenide.$x("//article[@data-testid='programDetails']//*[contains(text(),'program name')]");

    public SelenideElement programOverview = Selenide.$x("//*[contains(text(),'program overview')]");

    public SelenideElement legalAuthority = Selenide.$x("//*[contains(text(),'legal authority')]");

    public SelenideElement programAgency = Selenide.$x("//*[contains(text(),'program agency')]");

    public SelenideElement jurisdictionLabel = Selenide.$x("//*[contains(text(),'jurisdiction')]");

    public SelenideElement incentivesAreaLabel = Selenide.$x("//*[contains(text(),'incentives area')]");

    public SelenideElement incentivesTypeLabel = Selenide.$x("//*[contains(text(),'incentives type')]");

    public SelenideElement programStartDateLabel = Selenide.$x("//*[contains(text(),'program start date')]");

    public SelenideElement programEndDateLabel = Selenide.$x("//*[contains(text(),'program end date')]");

    public SelenideElement editButton = Selenide.$x("//button[@data-testid='edit-block-programDetails']");

    public SelenideElement referenceInputBox = Selenide.$x("//input[@data-testid='program-reference-input' and @name='reference']");

    public SelenideElement programNameInputBox = Selenide.$x("//input[@data-testid='program-reference-input' and @name='name']");

    public SelenideElement programOverviewInputBox = Selenide.$x("//textarea[@data-testid='program-overview-input']");

    public SelenideElement legalAuthorityInputBox = Selenide.$x("//textarea[@data-testid='program-legalAuthority-input']");

    public SelenideElement programAgencyInputBox = Selenide.$x("//textArea[@data-testid='program-agency-input']");

    public SelenideElement jurisdictionInputBox = Selenide.$x("//span[contains(text(),'jurisdiction')]/../following::div/div/div");
    public SelenideElement jurisdictionNameInputBox = Selenide.$x("//span[contains(text(),'jurisdiction name')]/../following::div/div/div");

    public SelenideElement jurisdictionInputBoxCreateProgram = Selenide.$x("(//div[@role='button'])[1]");

    public SelenideElement incentivesAreaBox = Selenide.$x("//p[@data-testid='program-details-edit-incentives-area-label']/following-sibling::div");

    public SelenideElement incentivesTypeBox = Selenide.$x("//*[contains(text(),'incentives type')]/following::div");

    public SelenideElement programStartDateBox = Selenide.$x("//*[contains(text(),'program start date')]/following::div");

    public SelenideElement programEndDateBox = Selenide.$x("//*[contains(text(),'program end date')]/following::div");

    public SelenideElement saveButton = Selenide.$x("//button[@data-testid='save-button-programDetails-details']");

    public SelenideElement cancelButton = Selenide.$x("//button[@data-testid='cancel-button-programDetails-details']");

    public SelenideElement cancelButtonCreateProgram = Selenide.$x("//button[@data-testid='create-modal-cancel-cancel']");

    public SelenideElement programNameValue = Selenide.$x("//span[text()='program name']/../following::div/span");

    public SelenideElement referenceValue = Selenide.$x("//span[text()='reference']/../following::div/span");

    public SelenideElement programOverviewValue = Selenide.$x("//span[text()='program overview']/../following::div/span");

    public SelenideElement legalAuthorityValue = Selenide.$x("//span[text()='legal authority']/../following::div/span");

    public SelenideElement programAgencyValue = Selenide.$x("//span[text()='program agency']/../following::div/p");

    public SelenideElement duplicateError = Selenide.$x("(//*[contains(text(),'Program with the same name already exists')])");

    public SelenideElement createProgramButton = Selenide.$x("//*[contains(text(),'create program')]");

    public SelenideElement createProgramPageLabel = Selenide.$x("(//*[contains(text(),'create program')])[2]");

    public SelenideElement referenceInputBoxCreateProgram = Selenide.$x("//input[@data-testid='program-reference-input']");

    public SelenideElement programNameInputBoxCreateProgram = Selenide.$x("//input[@data-testid='program-reference-input' and @name='name']");

    public SelenideElement programOverviewInputBoxCreateProgram = Selenide.$x("//textarea[@data-testid='program-overview-input']");

    public SelenideElement legalAuthorityInputBoxCreateProgram = Selenide.$x("//textArea[@data-testid='program-legalAuthority-input']");

    public SelenideElement programAgencyInputBoxCreateProgram = Selenide.$x("//textArea[@data-testid='program-agency-input']");

    public SelenideElement programDetailsLabel = Selenide.$x("//span[@title='program details']");
    public SelenideElement programDerailsRow = Selenide.$x("//tbody//tr[contains(@data-testid, 'programs-table')]");

    public SelenideElement tableHeader = Selenide.$x("//tr[@data-testid='programs-table-header']");

    public ElementsCollection listOfJurisdictionDropDown = Selenide.$$x("//li[@role='button']");

    public ElementsCollection listOfTableHeader = Selenide.$$x("//tr[@data-testid='tenant-programs-table-header']/th");

    public ElementsCollection listOfTableHeaderOnTenantProgram = Selenide.$$x("//tr[@data-testid='programs-table-header']/th");

    public ElementsCollection listOfReferences = Selenide.$$x("//td[@class='relative truncate border-b-[1px] border-border py-[6px] text-xs pl-2 pr-3'][1]");

    public ElementsCollection listOfProgramNames = Selenide.$$x("//td[@class='relative truncate border-b-[1px] border-border py-[6px] text-xs pl-2 pr-3'][2]");

    public ElementsCollection listOfStatus = Selenide.$$x("//div[contains(@data-testid, 'tenant-programs-table') and contains(@data-testid, 'status')]/div/div/span");

    public ElementsCollection listOfFiltersOnAddFilter = Selenide.$$x("//li[@role='button']");

    public SelenideElement referenceLabelTaxBeacon = Selenide.$x("//span[contains(text(),'reference')]");

    public SelenideElement programNameLabelTaxBeacon = Selenide.$x("//span[contains(text(),'program name')]");

    public SelenideElement programOverviewTaxBeacon = Selenide.$x("//span[contains(text(),'program overview')]");

    public SelenideElement legalAuthorityTaxBeacon = Selenide.$x("//span[contains(text(),'legal authority')]");

    public SelenideElement programAgencyTaxBeacon = Selenide.$x("//span[contains(text(),'program agency')]");

    public SelenideElement jurisdictionLabelTaxBeacon = Selenide.$x("//span[contains(text(),'jurisdiction')]");

    public SelenideElement incentivesAreaLabelTaxBeacon = Selenide.$x("//span[contains(text(),'incentives area')]");

    public SelenideElement incentivesTypeLabelTaxBeacon = Selenide.$x("//span[contains(text(),'incentives type')]");

    public SelenideElement programStartDateLabelTaxBeacon = Selenide.$x("//span[contains(text(),'program start date')]");

    public SelenideElement programEndDateLabelTaxBeacon = Selenide.$x("//span[contains(text(),'program end date')]");

    public SelenideElement referenceValueTaxBeacon = Selenide.$x("//span[contains(text(),'reference')]/../following-sibling::div");

    public SelenideElement programNameValueTaxBeacon = Selenide.$x("//span[contains(text(),'program name')]/following::div");

    public SelenideElement programOverviewValueTaxBeacon = Selenide.$x("//span[contains(text(),'program overview')]/following::div");

    public SelenideElement legalAuthorityValueTaxBeacon = Selenide.$x("//span[contains(text(),'legal authority')]/following::div");

    public SelenideElement programAgencyValueTaxBeacon = Selenide.$x("//p[@class='text-[13px] whitespace-break-spaces break-all']");

    public SelenideElement jurisdictionValueTaxBeacon = Selenide.$x("//span[contains(text(),'program agency')]/following::div");

    public SelenideElement incentivesAreaValueTaxBeacon = Selenide.$x("//span[contains(text(),'incentives area')]/following::div");

    public SelenideElement incentivesTypeValueTaxBeacon = Selenide.$x("//span[contains(text(),'incentives type')]/following::div");

    public SelenideElement programStartDateValueTaxBeacon = Selenide.$x("//span[contains(text(),'program start date')]/following::div");

    public SelenideElement programEndDateValueTaxBeacon = Selenide.$x("//span[contains(text(),'program end date')]/following::div");

    public SelenideElement creationDateLabel = Selenide.$x("//*[contains(text(),'creation date:')]");

    public SelenideElement departmentLabel = Selenide.$x("//*[contains(text(),'department')]");

    public SelenideElement serviceAreaLabel = Selenide.$x("//*[contains(text(),'service area')]");

    public SelenideElement reactivateDeactivatedButton = Selenide.$x("//button[@data-testid='program-details-status-toggle-button']");

    public SelenideElement deactivateButton = Selenide.$x("//button[@data-testid='submit-button']");

    public SelenideElement activateStatus = Selenide.$x("(//*[contains(text(),'Active')])[1]");

    public SelenideElement reactivateButton = Selenide.$x("//button[@data-testid='submit-button']");

    public ElementsCollection listOfTableHeaderOfTenantProgramPage = Selenide.$$x("//tr[@data-testid='programs-table-header']/th");

    public SelenideElement errorNameDuplicateText = Selenide.$x("//span[text()='program name']/../following::div/div/p");
}
