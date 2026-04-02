package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.datatable.DataTable;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.Map;

public class CreateProjectPage {

    public SelenideElement createNewProjectButton = Selenide.$x("//p[text()='Create Project']/parent::button");

    public SelenideElement headerOfProjectDetails = Selenide.$x("//span[@title='project details']");
    public SelenideElement projectDetailsTab = Selenide.$x("//*[text()='project details']");
    public SelenideElement opportunityDropDown = Selenide.$x("//span[text()='Opportunity']/../following::div/div/div");
    public SelenideElement agreementDropDown = Selenide.$x("//span[text()='Agreement']/../following::div/div/div");
    public SelenideElement programDropDown = Selenide.$x("//span[text()='Program']/../following::div/div/div");
    public SelenideElement monthFromPeriod = Selenide.$x("//span[text()='from']/../following::div//input[@name='month']");
    public SelenideElement dayFromPeriod = Selenide.$x("//span[text()='from']/../following::div//input[@name='day']");
    public SelenideElement yearFromPeriod = Selenide.$x("//span[text()='from']/../following::div//input[@name='year']");
    public SelenideElement monthToPeriod = Selenide.$x("//span[text()='to']/../following::div//input[@name='month']");
    public SelenideElement dayToPeriod = Selenide.$x("//span[text()='to']/../following::div//input[@name='day']");
    public SelenideElement yearToPeriod = Selenide.$x("//span[text()='to']/../following::div//input[@name='year']");
    public SelenideElement continueButton = Selenide.$x("(//button[@data-testid='unsaved-data-continue'])");
    public ElementsCollection requiredFieldsErrors = Selenide.$$x("//p[@aria-description='error message']");
    public ElementsCollection listOfRequiredField = Selenide.$$x("//p[@role='alert']");
    public SelenideElement primaryEntityDropDown = Selenide.$x("//span[text()='Entity Name']/../following::div/div/div");
    public SelenideElement createProjectButton = Selenide.$x("//button[@data-testid='save-button']");
    public SelenideElement cancelCreateProjectButton = Selenide.$x("//button[@data-testid='cancel-button']");
    public SelenideElement confirmationYesButton = Selenide.$x("(//button[@data-testid='unsaved-data-continue'])");
    public ElementsCollection listOfProjectID = Selenide.$$x("//tr[contains(@data-testid, 'projects-table-row')]/td/div/div/a");
    public SelenideElement projectYearFrom = Selenide.$x("//span[text()='from']/../following::div");
    public SelenideElement projectYearTo = Selenide.$x("//span[text()='to']/../following::div");
    public SelenideElement opportunityLabel = Selenide.$x("//span[text()='Opportunity' and contains(@class, '*')]");
    public SelenideElement agreementLabel = Selenide.$x("//span[text()='Agreement' and contains(@class, '*')]");
    public SelenideElement programLabel = Selenide.$x("//span[text()='Program' and contains(@class, '*')]");
    public SelenideElement naicsLabel = Selenide.$x("//span[text()='NAICS Industry']");
    public SelenideElement periodProjectlabel = Selenide.$x("//span[text()='project period' and contains(@class, '*')]");
    public SelenideElement primaryEntityLabel = Selenide.$x("//span[text()='Entity Name' and contains(@class, '*')]");
    public SelenideElement discardNoButton = Selenide.$x("(//button[@data-testid='unsaved-data-discard'])");
    public SelenideElement discardButton = Selenide.$x("(//button[@data-testid='unsaved-data-discard'])");
    public SelenideElement projectIDValue = Selenide.$x("//span[text()='project ID']/../following::div/span");
    public SelenideElement projectNameValue = Selenide.$x("//span[text()='project name']/../following::div/span");
    public SelenideElement opportunityValue = Selenide.$x("//span[text()='Opportunity']/../following::div/div/a/p");
    public SelenideElement agreementValue = Selenide.$x("//span[text()='Agreement']/../following::div/div/a/p");
    public SelenideElement programValue = Selenide.$x("//span[text()='program']/../following::div/span");
    public SelenideElement projectPeriodValue = Selenide.$x("//span[text()='project period']/../following::div/div/p");
    public SelenideElement projectTeamMemberDropDown = Selenide.$x("//div[@data-testid='projectTeamMembers-0']/div");
    public SelenideElement projectTeamRoleDropDown = Selenide.$x("//div[@data-testid='projectTeamMembers-0']/../following::div/div[@data-testid='select-wrapper']");
    public SelenideElement clientTeamMemberDropDown = Selenide.$x("//div[@data-testid='clientTeamMembers-0']/div");
    public SelenideElement clientTeamRoleDropDown = Selenide.$x("//div[@data-testid='clientTeamMembers-0']/../following::div/div[@data-testid='select-wrapper']");
    public SelenideElement projectTeamAddRoleButton = Selenide.$x("//div[@data-testid='projectTeamMembers-0']/../..//p[text()='add role']/parent::button");
    public SelenideElement clientAddRoleButton = Selenide.$x("//div[@data-testid='clientTeamMembers-0']/../..//p[text()='add role']/parent::button");
    public SelenideElement projectTeamAddMemberButton = Selenide.$x("//div[@data-testid='projectTeamMembers-0']/../../../..//p[text()='add team member']/parent::button");
    public SelenideElement clientTeamAddMemberButton = Selenide.$x("//div[@data-testid='clientTeamMembers-0']/../../../..//p[text()='add team member']/parent::button");
    public ElementsCollection dropDownValues = Selenide.$$x("//li[@role='button']");
    public SelenideElement unsavedDataText = Selenide.$x("//div[@data-testid='unsaved-data-modal']/div/div/p");
    public ElementsCollection listOfRoles = Selenide.$$x("//ul[@data-testid='select-options-list']/div");

    public void dropDownAction(DataTable dataTable) {
        ElementsCollection listOdElements = Selenide.$$x("//ul[@data-testid='select-options-list']/div");
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), listOdElements.get(Integer.parseInt(columns.get("list"))).getText());
        }
    }

    public SelenideElement editProjectButton = Selenide.$x("//button[@data-testid='edit-block-project-details']");
    public SelenideElement saveEditButton = Selenide.$x("//button[@data-testid='save-button-project-details-details']");
    public SelenideElement cancelEditButton = Selenide.$x("//button[@data-testid='cancel-button-project-details-details']");


    public SelenideElement opportunityEditDropDown = Selenide.$x("//span[text()='Opportunity']/../following::div/div/div");
    public SelenideElement agreementEditDropDown = Selenide.$x("//span[text()='Agreement']/../following-sibling::div");


    public SelenideElement dataCrossClearFrom = Selenide.$x("//span[text()='from']/../..//div[@data-testid='date-time-picker']//button");
    public SelenideElement dataCrossClearTo = Selenide.$x("//span[text()='to']/../..//div[@data-testid='date-time-picker']//button");
    public SelenideElement periodErrorText = Selenide.$x("//p[@aria-description='error message']");

    public SelenideElement projectDate = Selenide.$x("//article[@data-testid='project-details']//div[span[contains(text(), 'project period')]]//following-sibling::div//p");
    //("//article[@data-testid='project-details']/div/div/div[2]/div[2]/div[2]/div/p");
    public ElementsCollection projectId = Selenide.$$x("//span[text()='project ID']/../following::div/span");
}