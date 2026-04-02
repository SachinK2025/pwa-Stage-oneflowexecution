package demo.step;


import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.GlobalPopUpModalContainer;
import demo.new_page.common.PageElements;
import demo.new_util.Config;
import demo.page.CreateProjectPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Random;
import demo.new_util.ProjectIdValue;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class CreateProjectStepDef {
    CreateProjectPage createProjectPage = new CreateProjectPage();
    SelenideElementActions actions = new SelenideElementActions();
    String entityName;
    String projectYears;
    String program;
    String agreement;
    String opportunity;
    Faker faker = new Faker();
    Random random = new Random();

    GlobalPopUpModalContainer globalPopUpModalContainer = new GlobalPopUpModalContainer();
    String bComponentNameValueOnPopup;
    PageElements pageElements = new PageElements();


    @Then("Admin is able to see {string} button on project page")
    public void admin_is_able_to_see_button_on_project_page(String string) {
        Assertions.assertEquals(string, createProjectPage.createNewProjectButton.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Admin clicks on create a new project button")
    public void admin_clicks_on_create_a_new_project_button() {
        actions.click(createProjectPage.createNewProjectButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify new project page opened {string}")
    public void verify_new_project_page_opened(String string) {
        Assertions.assertEquals(string, createProjectPage.headerOfProjectDetails.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify Create button is on project page")
    public void verify_Create_button_is_on_project_page() {
        Assertions.assertTrue(createProjectPage.createProjectButton.isDisplayed());
    }

    @Then("Verify Cancel button is on project page")
    public void verify_Cancel_button_is_on_project_page() {
        Assertions.assertTrue(createProjectPage.cancelCreateProjectButton.isDisplayed());
    }

    @When("Click on opportunity drop down")
    public void click_on_opportunity_drop_down() {
        actions.click(createProjectPage.opportunityDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on agreement drop down")
    public void click_on_agreement_drop_down() {
        actions.click(createProjectPage.agreementDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on program drop down")
    public void click_on_program_drop_down() {
        actions.click(createProjectPage.programDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on primary entity drop down")
    public void click_on_primary_entity_drop_down() {
        actions.click(createProjectPage.primaryEntityDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Enter moth of date from  period {string}")
    public void enter_moth_of_date_from_period(String string) {
        actions.input(createProjectPage.monthFromPeriod.shouldBe(visible, Duration.ofSeconds(15)), faker.number().numberBetween(1, 12) + "");

    }

    @When("Enter day of date from  period {string}")
    public void enter_day_of_date_from_period(String string) {
        actions.input(createProjectPage.dayFromPeriod.shouldBe(visible, Duration.ofSeconds(15)), faker.number().numberBetween(1, 28) + "");
    }

    @When("Enter year of date from  period {string}")
    public void enter_year_of_date_from_period(String string) {
        actions.input(createProjectPage.yearFromPeriod.shouldBe(visible, Duration.ofSeconds(15)), string);
        $("body").click();
      /*  createProjectPage.yearFromPeriod.sendKeys(Keys.TAB);*/
    }

    @When("Enter moth of date to period {string}")
    public void enter_moth_of_date_to_period(String string) {
        actions.input(createProjectPage.monthToPeriod, faker.number().numberBetween(1, 12) + "");
    }

    @When("Enter day of date to period {string}")
    public void enter_day_of_date_to_period(String string) {
        actions.input(createProjectPage.dayToPeriod, faker.number().numberBetween(1, 28) + "");
    }

    @When("Enter year of date to period {string}")
    public void enter_year_of_date_to_period(String string) {
        actions.input(createProjectPage.yearToPeriod.shouldBe(visible, Duration.ofSeconds(15)), string);
        $("body").click();
    }

    @When("Get creating project values")
    public void get_creating_project_values() {
        projectYears = createProjectPage.projectYearFrom.shouldBe(visible, Duration.ofSeconds(15)).getText() + ", " + createProjectPage.projectYearTo.shouldBe(visible, Duration.ofSeconds(15)).getText();
        agreement = createProjectPage.agreementDropDown.shouldBe(visible, Duration.ofSeconds(15)).getText();
        opportunity = createProjectPage.opportunityDropDown.shouldBe(visible, Duration.ofSeconds(15)).getText();
        entityName = createProjectPage.primaryEntityDropDown.shouldBe(visible, Duration.ofSeconds(15)).getText();
        program = createProjectPage.programDropDown.shouldBe(visible, Duration.ofSeconds(15)).getText();
    }

    @When("Click on create button on project create page")
    public void click_on_create_button_on_project_create_page() {
        actions.click(createProjectPage.createProjectButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify project is created")
    public void verify_project_is_created() {
        System.out.println(projectYears);
        Assertions.assertEquals(entityName + " [" + program + " " + projectYears + "]", createProjectPage.projectNameValue.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify created project ID starts with {string}")
    public void verify_created_project_id_starts_with(String string) {
        String projectIdValues = createProjectPage.projectId.get(0).shouldBe(Condition.visible).shouldHave(Condition.text(string)).getText();
        System.out.println(projectIdValues);
        ProjectIdValue.setProjectId(projectIdValues);
        System.out.println("A"+ProjectIdValue.getProjectId());
        Assertions.assertTrue(createProjectPage.projectIDValue.getText().startsWith("P"));
    }

    /*
    @Then("Verify created project ID starts with {string}")
public void verify_created_project_id_starts_with(String prefix) {

    String projectId = createProjectPage.projectIDValue
            .shouldBe(visible, Duration.ofSeconds(15))
            .getText();

    System.out.println("Project ID : " + projectId);

    ProjectIdValue.setProjectId(projectId);

    Assertions.assertTrue(projectId.startsWith(prefix),
            "Expected Project ID to start with " + prefix + " but got " + projectId);
}
    */







    @Then("Verify created project has opportunity value")
    public void verify_created_project_has_opportunity_value() {
        Assertions.assertEquals(opportunity, createProjectPage.opportunityValue.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify created project has agreement value")
    public void verify_created_project_has_agreement_value() {
        Assertions.assertEquals(agreement, createProjectPage.agreementValue.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @Then("Verify created project has program value")
    public void verify_created_project_has_program_value() {
        Assertions.assertEquals(program, createProjectPage.programValue.shouldBe(visible, Duration.ofSeconds(15)).getText());
    }

    @When("Click on cancel button on project page")
    public void click_on_cancel_button_on_project_page() {
        actions.click(createProjectPage.cancelCreateProjectButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("Verify project page appeared")
    public void verify_project_page_appeared() {
        Assertions.assertTrue(createProjectPage.createNewProjectButton.isDisplayed());
    }

    @Then("Verify user is on create project page")
    public void verify_user_is_on_create_project_page() {
        Assertions.assertTrue(createProjectPage.headerOfProjectDetails.isDisplayed());
    }

    @Then("Verify Agreement label is displayed")
    public void verify_Agreement_label_is_displayed() {
        Assertions.assertTrue(createProjectPage.agreementLabel.isDisplayed());
    }

    @Then("Verify Opportunity label is displayed")
    public void verify_Opportunity_label_is_displayed() {
        Assertions.assertTrue(createProjectPage.opportunityLabel.isDisplayed());
    }

    @Then("Verify Program label is displayed")
    public void verify_Program_label_is_displayed() {
        Assertions.assertTrue(createProjectPage.programLabel.isDisplayed());
    }
    
    @When("Verify entered project period error message {string}")
    public void verify_entered_project_period_error_message(String string) {
        Assertions.assertEquals(string, createProjectPage.periodErrorText.shouldBe(visible, Duration.ofSeconds(10)).getText());
    }

    @Then("Verify NAICS Industry label is displayed")
    public void verify_NAICS_Industry_label_is_displayed() {
        Assertions.assertTrue(createProjectPage.naicsLabel.isDisplayed());
    }

    @Then("Verify Project Period label is displayed")
    public void verify_Project_Period_label_is_displayed() {
        Assertions.assertTrue(createProjectPage.periodProjectlabel.isDisplayed());
    }

    @Then("Verify Primary Entity label is displayed")
    public void verify_Primary_Entity_label_is_displayed() {
        Assertions.assertTrue(createProjectPage.primaryEntityLabel.isDisplayed());
    }

    @When("Click on project team member drop down")
    public void click_on_project_team_member_drop_down() {
        actions.click(createProjectPage.projectTeamMemberDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on project team member roles drop down")
    public void click_on_project_team_member_roles_drop_down() {
        actions.click(createProjectPage.projectTeamRoleDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on client team member drop down")
    public void click_on_client_team_member_drop_down() {
        actions.click(createProjectPage.clientTeamMemberDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on client team member roles drop down")
    public void click_on_client_team_member_roles_drop_down() {
        actions.click(createProjectPage.clientTeamRoleDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select {string} role")
    public void select_role(String string) {
        for (SelenideElement eachRole : createProjectPage.listOfRoles) {
            if (eachRole.getText().equals(string)) {
                eachRole.click();
                break;
            }
        }
    }

    @Then("Verify list of client team roles are shown")
    public void verify_list_of_client_team_roles_are_shown(DataTable dataTable) {
        createProjectPage.dropDownAction(dataTable);
    }

    @Then("Verify list of project team roles are shown")
    public void verify_list_of_project_team_roles_are_shown(DataTable dataTable) {
        createProjectPage.dropDownAction(dataTable);
    }

    @Then("Verify project team add member additional button is displayed")
    public void verify_project_team_add_member_additional_button_is_displayed() {
        Assertions.assertTrue(createProjectPage.projectTeamAddMemberButton.isDisplayed());
    }

    @Then("Verify project team add role additional button is displayed")
    public void verify_project_team_add_role_additional_button_is_displayed() {
        Assertions.assertTrue(createProjectPage.projectTeamAddRoleButton.isDisplayed());
    }

    @Then("Verify client team add member additional button is displayed")
    public void verify_client_team_add_member_additional_button_is_displayed() {
        Assertions.assertTrue(createProjectPage.clientTeamAddMemberButton.isDisplayed());
    }

    @Then("Verify client team add role additional button is displayed")
    public void verify_client_team_add_role_additional_button_is_displayed() {
        Assertions.assertTrue(createProjectPage.clientAddRoleButton.isDisplayed());
    }
    
    @Then("Verify confirmation {string} button is on pop up")
    public void verify_confirmation_button_is_on_pop_up(String str) {
        Assertions.assertEquals(str, createProjectPage.confirmationYesButton.getText());
    }
    
    @Then("Verify discard {string} button is on pop up")
    public void verify_discard_button_is_on_pop_up(String str) {
        Assertions.assertEquals(str, createProjectPage.discardNoButton.getText());
    }
    
    @Then("The confirmation pop-up about unsaved data is shown on association: {string}")
    public void the_confirmation_pop_up_about_unsaved_data_is_shown_on_association(String error) {
        Assertions.assertEquals(error, createProjectPage.unsavedDataText.getText());
    }
    
    @When("Click on Discard")
    public void click_on_Discard() {
        actions.click(createProjectPage.discardButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }
    
    @When("Click on Continue")
    public void click_on_Continue() {
        actions.click(createProjectPage.continueButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }
    
    @Then("Verify empty required field error message")
    public void verify_empty_required_field_error_message(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), createProjectPage.requiredFieldsErrors.get(Integer.parseInt(columns.get("index"))).getText());
        }
    }
    
    @Then("Verify empty required field")
    public void verify_empty_required(DataTable dataTable) {
        Selenide.sleep(1200);
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), createProjectPage.listOfRequiredField.get(Integer.parseInt(columns.get("index"))).shouldBe(visible, Duration.ofSeconds(15)).getText());
        }
    }
    
    @When("Click on dropdown {string}")
    public void clickOnDropdown(String dropdownName) {
        actions.clickByAction(pageElements.dropDownElement(dropdownName).shouldBe(
                visible, Duration.ofSeconds(10)
        ));
    }
    
    private String getRandomDropdownOption() {
        ElementsCollection options = pageElements.dropDownOptions;

        if (options.isEmpty()) {
            throw new IllegalStateException("Dropdown options are empty.");
        }

        return options.get(random.nextInt(options.size())).getText();
    }
    
    private String resolveSelectedOption(String option) {
        if ("random".equalsIgnoreCase(option)) {
            return getRandomDropdownOption();
        }

        List<String> defaultKeys = List.of(
                "DEFAULT_DIVISIONS_NAME",
                "DEFAULT_DEPARTMENTS_NAME",
                "DEFAULT_SERVICEAREA_NAME",
                "DEFAULT_TEAM_NAME",
                "DEFAULT_JOB_TITLE_NAME"
        );

        return defaultKeys.contains(option)
                ? Config.getProperty(option)
                : option;
    }

    @When("Selects option {string} from dropdown")
    public void selectOptionsFromDropdown(String option) {
        String selectedOption = resolveSelectedOption(option);

        actions.click(
                pageElements.dropDownOptionElement(selectedOption)
                        .shouldBe(clickable, Duration.ofSeconds(10))
        );
    }
    
    @And("Select random value")
    public void selectRandomValue() {
        ElementsCollection dropdownValues = globalPopUpModalContainer.allDropdownValuesRandom;
        int size = dropdownValues.size();

        SelenideElement chosenElement;
        String chosenText;


        do {
            int randomIndex = faker.number().numberBetween(0, size - 1);
            chosenElement = dropdownValues.get(randomIndex).shouldBe(visible, Duration.ofSeconds(15));
            chosenText = chosenElement.getText();
        } while (chosenText.equals(bComponentNameValueOnPopup));

        actions.click(chosenElement.shouldBe(clickable, Duration.ofSeconds(15)));
    }
    
    @When("User pause for {int}")
    public void user_pause_for(Integer int1) {
        Selenide.sleep(int1);
    }

    @And("Enter month {string} in the Project Period From field")
    public void enterMonthInTheProjectPeriodFromField(String month) {
        actions.input(createProjectPage.monthFromPeriod,month);
    }

    @And("Enter day {string} in the Project Period From field")
    public void enterDayInTheProjectPeriodFromField(String day) {
        actions.input(createProjectPage.dayFromPeriod,day);
    }

    @And("Enter year {string} in the Project Period From field")
    public void enterYearInTheProjectPeriodFromField(String year) {
        actions.input(createProjectPage.yearFromPeriod,year);
    }

    @And("Enter month {string} in the Project Period To field")
    public void enterMonthInTheProjectPeriodToField(String toMonth) {
        actions.input(createProjectPage.monthToPeriod,toMonth);
    }

    @And("Enter day {string} in the Project Period To field")
    public void enterDayInTheProjectPeriodToField(String toDay) {
        actions.input(createProjectPage.dayToPeriod,toDay);
    }

    @And("Enter year {string} in the Project Period To field")
    public void enterYearInTheProjectPeriodToField(String toYear) {
        actions.input(createProjectPage.yearToPeriod,toYear);
    }
}