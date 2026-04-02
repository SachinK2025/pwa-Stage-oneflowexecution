package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class EditProjectTeamPage {

    public SelenideElement headerProjectTeam = Selenide.$x("//article[@data-testid='project-team']/header/div/span");

    public SelenideElement editProjectTeamButton = Selenide.$x("//article[@data-testid='project-team']/header/div[2]/div[2]/button");

    public SelenideElement projectAddTeamMemberButton = Selenide.$x("(//p[contains(text(),'add team member')]/..)[1]");

    public SelenideElement clientAddTeamMemberButton = Selenide.$x("(//p[contains(text(),'add team member')]/..)[2]");

    public SelenideElement projectAddRoleButton = Selenide.$x("(//p[contains(text(),'add role')]/..)[1]");

    public SelenideElement clientAddRoleButton = Selenide.$x("(//p[contains(text(),'add role')]/..)[2]");

    public ElementsCollection listOfRoles = Selenide.$$x("//ul[@data-testid='select-options-list']/div");

    public SelenideElement projectTeamMemberDropdown = Selenide.$x("//form[@id='project-team']/div/div[1]/div[2]/div[1]/div[1]/div/div");

    public SelenideElement projectTeamRolesDropDown = Selenide.$x("//form[@id='project-team']/div/div[1]/div[2]/div[1]/div[2]/div/div/div/div");

    public SelenideElement clientTeamMemberDropDown = Selenide.$x("//form[@id='project-team']//div[contains(@data-testid, 'clientTeamMembers') and not(contains(@data-testid, 'roles'))]");

    public SelenideElement clientTeamMembersRoleDropDown = Selenide.$x("(//form[@id='project-team']//div[contains(@data-testid, 'role')])[2]");

    public SelenideElement editSaveButton = Selenide.$x("//button[@data-testid='save-button-project-team-details']");

    public SelenideElement editCancelButton = Selenide.$x("//button[@data-testid='cancel-button-project-team-details']");

    public SelenideElement projectTeamMemberValue = Selenide.$x("//article[@data-testid='project-team']/div/div/div[1]/div[2]/div[1]/span");

    public SelenideElement projectTeamMemberRoleValue = Selenide.$x("//article[@data-testid='project-team']/div/div/div[1]/div[2]/div[2]/div/p");

    public SelenideElement clientTeamMemberValue = Selenide.$x("(//span[text()='client team']/../following::div//div)[1]//span");

    public SelenideElement clientTeamMemberRoleValue = Selenide.$x("(//span[text()='client team']/../following::div//div)[2]//p");

    public SelenideElement rolesErrorText = Selenide.$x("//article[@data-testid='create-project-team' or @data-testid='project-team']/div/div/p");

    public SelenideElement secondProjectMemberDropDown = Selenide.$x("//div[@data-testid='projectTeamMembers-1']/div");

    public SelenideElement secondClientTeamMemberDropDown = Selenide.$x("//div[@data-testid='clientTeamMembers-1']/div");

    public SelenideElement secondProjectRoleDropDown = Selenide.$x("//div[@data-testid='projectTeamMembers-1-roles-0']/div");

    public SelenideElement secondClientRoleDropDown = Selenide.$x("//div[@data-testid='clientTeamMembers-1-roles-0']/div");

}