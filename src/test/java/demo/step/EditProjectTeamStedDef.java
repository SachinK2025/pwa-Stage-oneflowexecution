package demo.step;


import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.PageElements;
import demo.page.EditProjectTeamPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;

public class EditProjectTeamStedDef {
    EditProjectTeamPage editProjectTeamPage = new EditProjectTeamPage();
    SelenideElementActions actions = new SelenideElementActions();
    PageElements pageElements = new PageElements();
    Random random = new Random();
    String projectTeamMember;
    String clientTeamMember;

    @When("Click on edit button on project team page")
    public void click_on_edit_button_on_project_team_page() {
        actions.click(editProjectTeamPage.editProjectTeamButton);
    }

    @Then("Verify project Add Team Member button is shown")
    public void verify_project_Add_Team_Member_button_is_shown() {
        Assertions.assertTrue(editProjectTeamPage.projectAddTeamMemberButton.isDisplayed());
    }

    @Then("Verify client Add Team Member button is shown")
    public void verify_client_Add_Team_Member_button_is_shown() {
        Assertions.assertTrue(editProjectTeamPage.clientAddTeamMemberButton.isDisplayed());
    }

    @When("Click on project team Add Team Member additional button")
    public void click_on_project_team_Add_Team_Member_additional_button() {
        actions.click(editProjectTeamPage.projectAddTeamMemberButton);
    }

    @Then("Verify project Add Role button is enable")
    public void verify_project_Add_Role_button_is_enable() {
        Assertions.assertTrue(editProjectTeamPage.projectAddRoleButton.isDisplayed());
    }

    @When("Click on client team Add Team Member additional button")
    public void click_on_client_team_Add_Team_Member_additional_button() {
        actions.click(editProjectTeamPage.clientAddTeamMemberButton);
    }

    @When("Click on edit client team member drop down")
    public void click_on_edit_client_team_member_drop_down() {
        actions.click(editProjectTeamPage.clientTeamMemberDropDown);
    }

    @Then("Verify client Add Role button is enable")
    public void verify_client_Add_Role_button_is_enable() {
        Assertions.assertTrue(editProjectTeamPage.clientAddRoleButton.isDisplayed());
    }

    @When("Click on edit project team member drop down")
    public void click_on_edit_project_team_member_drop_down() {
        actions.click(editProjectTeamPage.projectTeamMemberDropdown);
    }

    @When("Select {int} values")
    public void select_values(Integer int1) {
        if (pageElements.dropDownValues.get(int1).isDisplayed()) {
            actions.click(pageElements.dropDownValues.get(int1).shouldBe(clickable, Duration.ofSeconds(15)));
        }
        else{
            Selenide.sleep(1000);
        }

    }

    @When("Click project team roles drop down")
    public void click_project_team_roles_drop_down() {
        actions.click(editProjectTeamPage.projectTeamRolesDropDown);
    }

    @When("Click client team roles drop down")
    public void click_client_team_roles_drop_down() {
        actions.click(editProjectTeamPage.clientTeamMembersRoleDropDown);
    }

    @When("Select {string} roles value")
    public void select_roles_value(String string) {
        for (SelenideElement eachRole : editProjectTeamPage.listOfRoles) {
            if (eachRole.getText().equals(string)) {
                actions.click(eachRole);
                break;
            }
        }
    }

    @When("Select different {string} option At index {string} than selected option from dropdown")
    public void selectDifferentOption(String dropdownName, String dropDownIndex) {
        // dropDownIndex is a index that dropdown located on the page
        // Ex: if dropdown index is 1 Then it's first dropdown on the page

        // Determine the currently selected option for the specified dropdown index
        String selectedOptionText = pageElements.alreadySelectedOption(dropDownIndex).getText();

        // Filter out the currently selected option to get all other available options
        List<SelenideElement> availableOptions = pageElements.dropDownOptions.stream()
                .filter(option -> !option.getText().equals(selectedOptionText))
                .collect(Collectors.toList());

        // Select a random option from the filtered list
        if (!availableOptions.isEmpty()) {
            SelenideElement randomOption = availableOptions.get(random.nextInt(availableOptions.size()));
            actions.click(randomOption);
        }
    }

    @When("Select {int} value from address dropdown")
    public void select_value(Integer int1) {
        actions.click(pageElements.addressdropDownValues.get(int1).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on cancel button on edit project team")
    public void click_on_cancel_button_on_edit_project_team() {
        actions.click(editProjectTeamPage.editCancelButton);
    }

    @Then("Verify project team page opened {string}")
    public void verify_project_team_page_opened(String string) {
        Assertions.assertEquals(string, editProjectTeamPage.headerProjectTeam.getText());
    }

    @When("Get selected roles and members")
    public void get_selected_roles_and_members() {
        projectTeamMember = editProjectTeamPage.projectTeamMemberDropdown.getText();
        clientTeamMember = editProjectTeamPage.clientTeamMemberDropDown.getText();
    }

    @When("Click on save button on edit project team")
    public void click_on_save_button_on_edit_project_team() {
        actions.click(editProjectTeamPage.editSaveButton);
    }

    @Then("Verify project team member is selected")
    public void verify_project_team_member_is_selected() {
        Assertions.assertTrue(
                projectTeamMember.toLowerCase().contains(
                        editProjectTeamPage.projectTeamMemberValue.shouldBe(
                                visible, Duration.ofSeconds(10)).getText().toLowerCase()
                )
        );
    }

    @Then("Verify project team {string} role is selected")
    public void verify_project_team_role_is_selected(String string) {
        Assertions.assertEquals(string, editProjectTeamPage.projectTeamMemberRoleValue.getText());
    }

    @Then("Verify client team member is selected")
    public void verify_client_team_member_is_selected() {
        Assertions.assertTrue(clientTeamMember.contains(editProjectTeamPage.clientTeamMemberValue.getText()));
    }

    @Then("Verify client team {string} role is selected")
    public void verify_client_team_role_is_selected(String string) {
        Assertions.assertEquals(string, editProjectTeamPage.clientTeamMemberRoleValue.getText());
    }

    @Then("Verify error message is shown {string}")
    public void verify_error_message_is_shown(String string) {
        Assertions.assertEquals(string, editProjectTeamPage.rolesErrorText.getText());
    }

    @Then("Verify additional project team member drop down is appeared")
    public void verify_additional_project_team_member_drop_down_is_appeared() {
        Assertions.assertTrue(editProjectTeamPage.projectAddTeamMemberButton.isDisplayed());
    }

    @Then("Click on second project team member drop down")
    public void click_on_second_project_team_member_drop_down() {
        actions.click(editProjectTeamPage.secondProjectMemberDropDown);
    }

    @Then("Verify project add role button is appeared")
    public void verify_project_add_role_button_is_appeared() {
        Assertions.assertTrue(editProjectTeamPage.projectAddRoleButton.isDisplayed());
    }

    @Then("Click on project second add role drop down")
    public void click_on_project_second_add_role_drop_down() {
        actions.click(editProjectTeamPage.secondProjectRoleDropDown);
    }

    @Then("Click on second client add role drop down")
    public void click_on_second_client_add_role_drop_down() {
        actions.click(editProjectTeamPage.secondClientRoleDropDown);
    }

    @Then("Verify additional client team member drop down is appeared")
    public void verify_additional_client_team_member_drop_down_is_appeared() {
        Assertions.assertTrue(editProjectTeamPage.clientTeamMemberDropDown.isDisplayed());
    }

    @Then("Click on second client team member drop down")
    public void click_on_second_client_team_member_drop_down() {
        actions.click(editProjectTeamPage.secondClientTeamMemberDropDown);
    }

    @Then("Verify project add role second button is appeared")
    public void verify_project_add_role_second_button_is_appeared() {
        Assertions.assertTrue(editProjectTeamPage.projectAddRoleButton.isDisplayed());
    }

    @When("Click on client second add role button")
    public void click_on_client_second_add_role_button() {
        actions.click(editProjectTeamPage.clientAddRoleButton);
    }
}
