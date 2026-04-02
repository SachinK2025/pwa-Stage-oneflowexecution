package demo.page;


import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;

public class ViewUserDetailsPage {

    public SelenideElement userDetailsButton = Selenide.$x("(//tr[contains(@data-testid, 'users-table-row')])[1]");
    public SelenideElement userDetailsEmailValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[1]/div[2]");
    public SelenideElement userDetailsFirstnameValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[2]/div[2]");
    public SelenideElement userDetailsLastnameValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[4]/div[2]");
    public SelenideElement userDetailsLegalnameValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[3]/div[2]");
    public SelenideElement userDetailsLastLoginValue = Selenide.$x("(//p[@class='text-tertiary capitalize-first text-xs'])[2]");
    public SelenideElement userDetailsCreationDateValue = Selenide.$x("(//p[@class='text-tertiary capitalize-first text-xs'])[1]");
    public SelenideElement userDetailsFirstnameLabel = Selenide.$x("//*[contains(text(),'first name')]");
    public SelenideElement userDetailsLastnameLabel = Selenide.$x("//*[contains(text(),'last name')]");
    public SelenideElement userDetailsLastLoginLabel = Selenide.$x("//*[contains(text(),'last login')]");
    public SelenideElement userDetailsCreationDateLabel = Selenide.$x("//*[contains(text(),'creation date')]");

    public SelenideElement userDetailsHeader = Selenide.$x("//button[@data-testid='user-details-status-toggle-button']/../../h2");
    public SelenideElement userCloseButton = Selenide.$x("//article/div/button/div[@data-testid='icon-wrapper']");
    public SelenideElement fullScreen = Selenide.$x("//div[@class='relative flex size-full overflow-hidden']");
    public SelenideElement userDetailsOption = Selenide.$x("//*[contains(text(),'user details')]");

    public SelenideElement deactivateActivateButton = Selenide.$x("//button[@data-testid='user-details-status-toggle-button']");
    public SelenideElement deactivatePopUpError = Selenide.$x("//div[@data-testid='change-status-modal-content']/div/div");
    public SelenideElement deactivateButton = Selenide.$x("//button[@data-testid='submit-button']");
    public SelenideElement deactivateCancelButton = Selenide.$x("//button[@data-testid='cancel-button']");
    public SelenideElement activateDeactivateStatus = Selenide.$x("//div[@class='flex h-fit items-center gap-2']/span");
    public ElementsCollection listOfStatus = Selenide.$$x("//td[@class='relative truncate border-b-[1px] border-border py-[6px] text-xs pl-2 pr-3'][7]");
    public ElementsCollection listOfStatusForSystemAdmin = Selenide.$$x("//div[contains(@data-testid, 'status')]/div/div/span");
    public SelenideElement reactivateButton = Selenide.$x("//button[@data-testid='submit-button']");
    public SelenideElement reactivateDeactivatedButton = Selenide.$x("//button[@data-testid='user-details-status-toggle-button']");
    public SelenideElement deactivationTimeLabel = Selenide.$x("//p[@data-testid='user-details-deactivationDate']");
    public SelenideElement reactivationTimeLabel = Selenide.$x("//p[@data-testid='user-details-reactivationDate']");
    public SelenideElement deactivationTime = Selenide.$x("(//p[@data-testid='user-details-reactivationDate'])");
    public SelenideElement activeStatus = Selenide.$x("(//div/span[contains(text(),'Active')])");
    public SelenideElement time = Selenide.$x("(//p[@class='text-tertiary capitalize-first text-xs'])[2]");
    public SelenideElement editButton = Selenide.$x("//button[@data-testid='edit-block-user-details']");
    public SelenideElement editButtonSystemAdministration = Selenide.$x("//button[@data-testid='edit-block-user-details']");
    public SelenideElement editCancelButton = Selenide.$x("//button[@data-testid='cancel-button-user-details-details']");
    public SelenideElement editSaveButton = Selenide.$x("//button[@data-testid='save-button-user-details-details']");
    public SelenideElement tickSaveButton = Selenide.$x("//button[@type='submit']");
    public SelenideElement editUnsavedError = Selenide.$x("(//div[@data-testid='unsaved-data-modal-content']/div/p)");
    public SelenideElement editUnsavedErrorForAssignUser = Selenide.$x("//div[@data-testid='unsaved-data-modal-content']/div//p");
    public SelenideElement editContinueButton = Selenide.$x("(//button[@data-testid='unsaved-data-continue'])");
    public SelenideElement editContinueButtonForAssignRole = Selenide.$x("(//button[@data-testid='unsaved-data-continue'])");
    public SelenideElement editDiscardButton = Selenide.$x("(//button[@data-testid='unsaved-data-discard'])");
    public SelenideElement editDiscardButtonForAssignRole = Selenide.$x("(//button[@data-testid='unsaved-data-discard'])");
    public ElementsCollection editUserEmptyAlert = Selenide.$$x("(//p[@role='alert'])");
    public SelenideElement rolesLabel = Selenide.$x("//*[contains(text(),'roles')]");
    public SelenideElement rolesEditButton = Selenide.$x("//button[@data-testid='edit-block-user-roles']");
    public ElementsCollection checkBoxesRoles = Selenide.$$x("//input[@data-testid='checkbox-undefined']");
    public SelenideElement saveButtonRoles = Selenide.$x("//button[@data-testid='save-button-user-roles-details']");
    public SelenideElement cancelButtonRoles = Selenide.$x("//button[@data-testid='cancel-button-user-roles-details']");
    public ElementsCollection listOfRoles = Selenide.$$x("//div[@class='flex flex-row w-full gap-x-5']/p");
    public SelenideElement activeHistoryLabel = Selenide.$x("(//*[contains(text(),'activity history log')])");
    public ElementsCollection listOfActiveHistoryLog = Selenide.$$x("//article[contains(@data-testid,'activityLog')]/div/div/ul/li/div/div[2]");
    public SelenideElement divisionLabel = Selenide.$x("(//*[contains(text(),'division')])");
    public SelenideElement departmentLabel = Selenide.$x("(//*[contains(text(),'department')])");
    public SelenideElement teamsLabel = Selenide.$x("(//*[contains(text(),'team')])");
    public SelenideElement serviceAreaLabel = Selenide.$x("(//*[contains(text(),'service area')])");
    public SelenideElement jobTitleLabel = Selenide.$x("(//*[contains(text(),'job title')])");

    public SelenideElement divisionInputBox = Selenide.$x("(//div[@class='relative h-fit basis-0 text-sm w-auto grow min-w-0'])[1]");
    public SelenideElement departmentInputBox = Selenide.$x("(//div[@class='relative h-fit basis-0 text-sm w-auto grow min-w-0'])[2]");
    public SelenideElement teamsInputBox = Selenide.$x("(//div[@class='relative h-fit basis-0 text-sm w-auto grow min-w-0'])[4]");
    public SelenideElement serviceAreaInputBox = Selenide.$x("(//div[@class='relative h-fit basis-0 text-sm w-auto grow min-w-0'])[3]");
    public SelenideElement jobTitleInputBox = Selenide.$x("(//div[@class='relative h-fit basis-0 text-sm w-auto grow min-w-0'])[5]");
    public ElementsCollection listOfDivisionSecondValue = Selenide.$$x("//li[@role='button']");

    public SelenideElement divisionValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[5]/div[2]");
    public SelenideElement departmentValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[6]/div[2]");
    public SelenideElement teamsValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[8]/div[2]");
    public SelenideElement serviceAreaValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[7]/div[2]");
    public SelenideElement jobTitleValue = Selenide.$x("//article[@data-testid='user-details']/div/div/div/div[9]/div[2]");

    public SelenideElement editSaveButtonSystemAdministration = Selenide.$x("//button[@data-testid='save-button-user-details-details']");
    public SelenideElement editCancelButtonSystemAdministration = Selenide.$x("//button[@data-testid='cancel-button-user-details-details']");

    public void assertLabels(String string){
        switch (string) {
            case "First Name" -> {
                System.out.println();
                Assertions.assertEquals(string, userDetailsFirstnameLabel.getText());
            }
            case "Last Name" -> Assertions.assertEquals(string, userDetailsLastnameLabel.getText());
            case "Last login" -> Assertions.assertTrue(userDetailsLastLoginLabel.getText().contains(string));
            case "Creation date" -> Assertions.assertTrue(userDetailsCreationDateLabel.getText().contains(string));
        }
    }

    public SelenideElement getRoleCheckboxByRoleType(String roleType){
        return Selenide.$x(String.format(
                "//p[text()='%s']/preceding-sibling::input[@type='checkbox']", roleType));
    }

}
