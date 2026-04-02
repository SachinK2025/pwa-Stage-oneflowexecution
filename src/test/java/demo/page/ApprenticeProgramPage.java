package demo.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class ApprenticeProgramPage {
    public SelenideElement apprenticeProgramTab = Selenide.$x("//*[text()='Programs And Fringes']");

    public SelenideElement sidebarButton = Selenide.$x("//button[@data-testid='collapse-sidebar-button']");

    public SelenideElement projectbutton = Selenide.$x("//*[contains(text(), 'projects')]");

    public SelenideElement searchProjectId = Selenide.$x("//input[@data-testid='input-undefined']");

    public SelenideElement selectProjectId = Selenide.$x("//a[@class='underline']");

    public SelenideElement apprenticeProgramButton = Selenide.$x("//p[contains(text(),'Apprentice Program')]");

    public SelenideElement tableHeaderOfApprenticeProgram = Selenide.$x("//tr[@data-testid='project-apprenticeProgram-table-header']");

    public SelenideElement addApprenticeProgramsButton = Selenide.$x("//p[contains(text(), 'Add Apprentice Program')]");

    public SelenideElement addApprenticeProgramPopupPage = Selenide.$x("//h2[@title='Add Apprentice Program']");

    public SelenideElement createbutton = Selenide.$x("//button[@data-testid='create-modal-create-button']");

    public SelenideElement cancelButton = Selenide.$x("//button[@data-testid='create-modal-cancel-cancel']");

    public SelenideElement programNameInputBox = Selenide.$x("//input[@data-testid='programName']");

    public SelenideElement unionNameInputBox = Selenide.$x("//input[@data-testid='unionName']");

    public SelenideElement workGroupDropDown = Selenide.$x("//span[text()='Workgroup']/../../div/div/div");

    public SelenideElement countyDropDown = Selenide.$x("//span[text()='county']/../../div/div/div");

    public ElementsCollection dropDownValue = Selenide.$$x("//li[@role='button']");

    public SelenideElement effectiveStartDateYear = Selenide.$x("//span[text()='Effective Date']/../..//input[@name='year']");

    public SelenideElement effectivestartDateDay = Selenide.$x("//span[text()='Effective Date']/../..//input[@name='day']");

    public SelenideElement effectivestartDateMonth = Selenide.$x("//span[text()='Effective Date']/../..//input[@name='month']");

    public SelenideElement endDateYear = Selenide.$x("//span[text()='end date']/../..//input[@name='year']");

    public SelenideElement endDateDay = Selenide.$x("//span[text()='end date']/../..//input[@name='day']");

    public SelenideElement endDateMonth = Selenide.$x("//span[text()='end date']/../..//input[@name='month']");

    public SelenideElement apprenticeRatioValue = Selenide.$x("//span[text()='Apprentice Ratio']/../..//input[@data-testid='apprenticeRatioDisplayValue']");

    public SelenideElement browserButton = Selenide.$x("//input[@data-testid='fileSelector-file-input']");

    public SelenideElement fileUploadProgressBar = Selenide.$x("//div[@data-testid='progressBar-entities-import-progress-bar']");

    public SelenideElement unsaveDataPopupHeading = Selenide.$x("//h4[text()='unsaved data']");

    public SelenideElement unsaveDatabutton = Selenide.$x("//button[@data-testid='unsaved-data-continue']");

    public ElementsCollection listOfRequiredField = Selenide.$$x("//p[@role='alert']");

    public ElementsCollection listOfRequiredFieldForDate = Selenide.$$x("//p[@aria-description='error message']");

    public SelenideElement noButton = Selenide.$x("//button[@data-testid='unsaved-data-discard']");

    public SelenideElement unsaveDataText = Selenide.$x("//div[@data-testid='unsaved-data-modal']/div/div/p");

    public ElementsCollection listOfProgramId = Selenide.$$x("//tr[contains(@data-testid, 'project-apprenticeProgram-table')]/td[2]/div/div/button");

    public ElementsCollection projectId = Selenide.$$x("//tr[contains(@data-testid, 'projects-table-row')]/td/div/div/a");

    //public SelenideElement apprenticeLevelTab=Selenide.$x("//button[@data-testid='tab-apprenticeLevels']");
    public SelenideElement addLevelButton = Selenide.$x("//p[contains(text(), 'Add Apprentice Levels')]");

    public SelenideElement levelInputBox = Selenide.$x("//input[@id='items-0-name']");

    public SelenideElement persentageInputBox = Selenide.$x("//input[@id='items-0-levelPercentage']");

    public SelenideElement ApprenticeAndFringeCreateButton = Selenide.$x("//button[@data-testid='save-button']");

    public SelenideElement levelNameLabel = Selenide.$x("//span[text()='Level Name 1 - [%]' or contains(@class, '*')]");

    public ElementsCollection levelcreated = Selenide.$$x("//span[contains(text(),'Level') and contains(text(), '%')]");

    public SelenideElement addFringeBenefitNameButton = Selenide.$x("//p[contains(text(),'Add Fringe Benefit Name')]");

    public SelenideElement fringeBenefitNameInputBox = Selenide.$x("//input[@id='items-0']");

    public SelenideElement fringeBenefitNamecreated = Selenide.$x("//div[contains(@class, 'text-[13px]') ]/span[contains(@class, 'text-[13px]') and normalize-space(text()) != '']");

    public SelenideElement fringeBenefitEditIcon = Selenide.$x("//button[@data-testid='edit-block-other-info']");

    public SelenideElement apprenticeSaveButton = Selenide.$x("//button[@data-testid='save-button-wages-details-details']");

    public SelenideElement fringeBenefitSaveButton = Selenide.$x("//button[@data-testid='save-button-other-info-details']");

    public ElementsCollection inputFields = Selenide.$$x("//input[@data-testid='input-undefined']").filter(Condition.visible).filter(Condition.enabled);

    public SelenideElement apprenticeEditIcon = Selenide.$x("//button[@data-testid='edit-block-wages-details']");

    public SelenideElement wagesJournymanAndOtherHeading = Selenide.$x("//span[contains(text(),'Journeyman And Others')]");

    public ElementsCollection wagesApprenticeHeading = Selenide.$$x("//span[contains(text(),'apprentice')]");

    public SelenideElement addJobTitleButton = Selenide.$x("//p[contains(text(), 'Add Job Title')]");

    public ElementsCollection noIteamMessage = Selenide.$$x("//p[contains(text(), 'no items to display')]");

    public SelenideElement wagesTableHeading = Selenide.$x("//tr[@data-testid='project-wagesData-table-header']");

    public SelenideElement jobTitleLable = Selenide.$x("//span[text()='Job Title' and contains(@class, '*')]");

    public SelenideElement jobTitleDropDown = Selenide.$x("//span[text()='job title']/../../div/div/div");

    public SelenideElement workGroupName = Selenide.$x("//span[@class='text-inherit font-normal whitespace-break-spaces break-words text-[13px]']");

    public SelenideElement addButton = Selenide.$x("//button[@data-testid='create-modal-create-button']");

    public ElementsCollection apprenticelevelAndFringeValue = Selenide.$$x("//span[contains(@class,'whitespace-break-spaces')]");

    public SelenideElement cancelOfEditButton = Selenide.$x("//button[@data-testid='cancel-button-wages-details-details']");


    public SelenideElement fringecancelOfEditButton = Selenide.$x("//button[@data-testid='cancel-button-other-info-details']");

    public SelenideElement wageRate = Selenide.$x("//input[@data-testid= 'wageRate']");

    public ElementsCollection fringeRate = Selenide.$$x("//input[starts-with(@name, 'fringeBenefits.')]");

    public SelenideElement totalinput = Selenide.$x("//input[@data-testid= 'input-total']");

    public SelenideElement wagefileLable = Selenide.$x("//span[text()='Wage File' and contains(@class, '*')]");

    public SelenideElement workGroupLable = Selenide.$x("//span[text()='Workgroup']");

    public SelenideElement workClassificationLable = Selenide.$x("//span[text()='Work Classification' and contains(@class, '*')]");

    public SelenideElement wageFileInputValue = Selenide.$x("//span[text()='Wage File']/../../div/div/div/p/span");

    public SelenideElement workGroupInputValue = Selenide.$x("//span[text()='Workgroup']/../../div/span");

    public SelenideElement workClassificationInputValue = Selenide.$x("//span[text()='Work Classification']/../../div/div/div");

    public SelenideElement WDdateLable = Selenide.$x("//p[@class='font-normal text-sm text-zinc-500']");

    public ElementsCollection wageRateValue = Selenide.$$x("//span[text()='Wage Rate']/../../div/span");

    public ElementsCollection jobTitleRowCount = Selenide.$$x("//div[contains(@data-testid, '_jobTitle')]/../../../tr");

    public SelenideElement uploadNewFileVersionButton = Selenide.$x("//button[@id='upload-new-file-version-button']");

    public SelenideElement fileSelectorBrowserbutton = Selenide.$x("//button[@data-testid='fileSelector-browse-button']");

    public SelenideElement uploadFileSidePanelTitle = Selenide.$x("//h2[@title='Upload Document']");

    public ElementsCollection programUnionValue = Selenide.$$x("//div[contains(@data-testid,'_programName')]");

    public ElementsCollection addJobTitleDeleteButton = Selenide.$$x("//button[@data-testid='delete-apprentice-data']");

    public SelenideElement apprenticeJobTitleValue = Selenide.$x("//form[contains(@id, 'add-work-classification')]//span[text()='Job Title']/../../div/div/div/div/p/span");

    public ElementsCollection tableJobTitleValue = Selenide.$$x("//div[contains(@data-testid, 'table-base-project-wagesData-table')]//tbody/tr/td/div[contains(@data-testid , '_jobTitle')]/div/div/button");

    public SelenideElement deleteMassage = Selenide.$x("//*[@id=\"global-modals-container\"]/div[3]/div/div/div[2]/div/div");

    public SelenideElement deleteButton = Selenide.$x("//button[@data-testid ='submit-button']");
}
