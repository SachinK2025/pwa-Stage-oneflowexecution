package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class WageDocumentsPage {

    public SelenideElement WageDeterminationsTab = Selenide.$x("//*[text()='WD Document']");

    public SelenideElement headerOfWDDocumentDetails = Selenide.$x("//span[@title='Wage Document']");

    public SelenideElement WDHeadertab = Selenide.$x("//*[@data-testid='tab-wagesData']");

    public SelenideElement WorkClassificationHeaderTab = Selenide.$x("//*[@data-testid='tab-workClassificationMaster']");

    public SelenideElement addWageDocumentButton = Selenide.$x("//*[@data-testid='add-wagedocument-button']");

    public SelenideElement facilityLabel = Selenide.$x("//*[@data-testid='add-wagedocument-button']");

    public SelenideElement constructionTypeLabel = Selenide.$x("//span[text()='Construction Type' and contains(@class, '*')]");

    public SelenideElement contractorNameLabel = Selenide.$x("//span[text()='Contractor Name (L1)' and contains(@class, '*')]");

    public SelenideElement facilityDropdown = Selenide.$x("//span[contains(text(),'facility')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement constructionTypeDropdown = Selenide.$x("//span[contains(text(),'Construction Type')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement contractorName = Selenide.$x("//span[contains(text(),'Contractor Name (L1)')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement ContractorNameField = Selenide.$x("//span[text()='Construction Date']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement WageDeterminationDateField = Selenide.$x("//span[text()='Wage Determination Date']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement contractDateField = Selenide.$x("//span[text()='Contract Date']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement countyField = Selenide.$x("//span[text()='county']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement fetchDataCheckBox = Selenide.$x("//input[@data-testid='Fecth Data From Sam.Gov']");

    public ElementsCollection listOfRequiredField = Selenide.$$x("//*[@data-testid='wageDocument']//input[@data-testid='checkbox-undefined']");

    public SelenideElement addButton = Selenide.$x("//*[@data-testid='add-button']");

    public SelenideElement changeStatusButton = Selenide.$x("//*[text()='Change Status']");

    public ElementsCollection projectList = Selenide.$$x("//*[@class='underline']");

    public ElementsCollection wageDocumentList = Selenide.$$x("//button[contains(@class,'underline')]//span");

    public SelenideElement errorMessage = Selenide.$x("//p[@data-testid='no-items-to-display']");

    public ElementsCollection wageCodeList = Selenide.$$x("//div[contains(@data-testid,'_sectionCode')]");

    public SelenideElement descriptionLable = Selenide.$x("//p[contains(text(),'Description')]");

    public SelenideElement wageDetailsTitle = Selenide.$x("//p[contains(text(),'Wage Details')]");

    public SelenideElement addWorkClassificationButton = Selenide.$x("//p[contains(text(),'Add Work Classification')]");

    public SelenideElement wageDescription = Selenide.$x("//pre[@class='whitespace-pre-wrap']");

    public ElementsCollection deleteWorkClassificationBustton = Selenide.$$x("//button[@data-testid='delete-workclassfication-data']");

    public SelenideElement deleteButton = Selenide.$x("//button[@data-testid='submit-button']");

    public SelenideElement cancelButton = Selenide.$x("//button[@data-testid='cancel-button']");

    public SelenideElement confirmText = Selenide.$x("//div[@data-testid='confirm-deletion-modal-content']/div/div");

    public ElementsCollection firstnameOfWorkClassification = Selenide.$$x("//div[contains(@data-testid, '_workClassification')]");

    public SelenideElement editWorkClassificationButton = Selenide.$x("//button[@data-testid='edit-block-wages-details']");

    public SelenideElement wageInput = Selenide.$x("//input[@data-testid='wage']");

    public SelenideElement fringeInput = Selenide.$x("//input[@data-testid='fringe']");

    public SelenideElement cancelEditButton = Selenide.$x("//button[@data-testid='cancel-button-wages-details-details']");

    public SelenideElement saveEditButton = Selenide.$x("//button[@data-testid='save-button-wages-details-details']");

    public SelenideElement wageValue = Selenide.$x("(//article[@data-testid='wages-details'])/div/div[1]/div[1]/div[3]/div[2]/span[1]");

    public SelenideElement fringeValue = Selenide.$x("(//article[@data-testid='wages-details'])/div/div[1]/div[1]/div[4]/div[2]/span[1]");

    public SelenideElement activityTitle = Selenide.$x("//span[contains(@title,'Activity History Log - Work Classification:')]");

    public SelenideElement fringeEvent = Selenide.$x("//article[starts-with(@data-testid,'activityLog-workClassification')]//p[contains(text(),'Fringe rate modified')]");

    public SelenideElement wageEvent = Selenide.$x("//article[starts-with(@data-testid,'activityLog-workClassification')]//p[contains(text(),'Wage rate modified')]");

    public SelenideElement workClassificationWageOldvalue = Selenide.$x("(//article[@data-testid='wages-details'])/div/div[1]/div[1]/div[3]/div[2]/span[2]");

    public SelenideElement workClassificationFringeOldValue = Selenide.$x("(//article[@data-testid='wages-details'])/div/div[1]/div[1]/div[4]/div[2]/span[2]");

    public SelenideElement createdByActivityhistoryList = Selenide.$x("//article[contains(@data-testid,'activityLog-workClassification')]//div[contains(@data-testid,'activityLogEvent')]/div[2]/div");

    public SelenideElement missingWorkClassificationCheckBox = Selenide.$x("//input[@data-testid='checkbox-undefined']");

    public ElementsCollection missWorkgroup = Selenide.$$x("//div[contains(@data-testid,'_workGroup')]");

    public SelenideElement noIteamsmessage = Selenide.$x("//article[contains(@data-testid,'wages-data-id')]//p[contains(text(),'no items to display')]");

    public SelenideElement missingCount = Selenide.$x("//span[contains(text(),'Missing')]");

    public SelenideElement addWorkClassificationTitle = Selenide.$x("//span[contains(text(),'Add Work Classification')]");

    public SelenideElement createCancelButton = Selenide.$x("//button[@data-testid='create-modal-cancel-cancel']");

    public SelenideElement createButton = Selenide.$x("//button[@data-testid='create-modal-create-button']");

    public ElementsCollection dropDownValue = Selenide.$$x("//li[@role='button']");

    public ElementsCollection addWorkClassificationCheckBox = Selenide.$$x("//span[text()='Workgroup']/../../../div/div/div/input[contains(@id,'checkbox-undefined')][1]");

    public SelenideElement noteInputBox = Selenide.$x("//textarea[@data-testid='additional-note']");

    public SelenideElement fringeBenefitCreateInputBox = Selenide.$x("//input[@data-testid='fringeBenefit']");

    public SelenideElement workClassificationSearch = Selenide.$x("//input[@id='table-search']");

    //public SelenideElement unsaveDatabutton = Selenide.$x("//button[@data-testid='unsaved-data-continue']");

    public SelenideElement unsaveDataPopupHeading = Selenide.$x("//h4[text()='unsaved data']");

    public ElementsCollection status = Selenide.$$x("//div[contains(@data-testid,'_status')]/div/div/span");

    public SelenideElement ContractorNameValue = Selenide.$x("//span[text()='Construction Date']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement WageDeterminationValue = Selenide.$x("//span[text()='Wage Determination Date']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement contractDateValue = Selenide.$x("//span[text()='Contract Date']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement countyValue = Selenide.$x("//span[text()='county']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement changePopupButton = Selenide.$x("//div[@data-testid='floating-popup']//button[contains(normalize-space(.),'change')]");

    public SelenideElement cancelPopupButton = Selenide.$x("//div[@data-testid='floating-popup']//button[contains(normalize-space(.),'cancel')]");

    public ElementsCollection changeStatusdropdown = Selenide.$$x("//*[@data-testid='floating-popup']//li");

    public SelenideElement exportWorkClassificationButton = Selenide.$x("//button[@data-testid='export-data-button']");

    public SelenideElement facilityDropdownCross = Selenide.$x("//span[contains(text(),'facility')]/ancestor::div[1]/following-sibling::div//*[@data-testid='icon-close']");

    public SelenideElement constructionTypeDropdownCross = Selenide.$x(" //span[contains(text(),'Construction Type')]/ancestor::div[1]/following-sibling::div//*[@data-testid='icon-close']");

    public ElementsCollection CheckBoxes = Selenide.$$x("//article[@data-testid='wageDocument']//input[@id='checkbox-undefined']");

    public SelenideElement ContructionDateField = Selenide.$x("//span[text()='Construction Date']/ancestor::div[1]/following-sibling::div//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement contractorNameDropdown = Selenide.$x("//span[contains(text(),'Contractor Name (L1)')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    //public SelenideElement unsaveDatabutton = Selenide.$x("//button[@data-testid='unsaved-data-continue']");

}
