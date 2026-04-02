package demo.step;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.PageElements;
import demo.page.CreateProjectPage;
import java.time.Duration;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;

public class EditProjectStepDef {
    CreateProjectPage createProjectPage = new CreateProjectPage();
    PageElements pageElements = new PageElements();

    SelenideElementActions actions = new SelenideElementActions();
    String opportunity;
    String agreement;
    String projectPeriod;

    @When("Select on project")
    public void select_on_project() {
        actions.click(createProjectPage.listOfProjectID.get(0).shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on edit button on project details page")
    public void click_on_edit_button_on_project_details_page() {
        actions.click(createProjectPage.editProjectButton.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on cross clear button on data from")
    public void click_on_cross_clear_button_on_data_from() {
        actions.click(createProjectPage.dataCrossClearFrom.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on cross clear button on data to")
    public void click_on_cross_clear_button_on_data_to() {
        actions.click(createProjectPage.headerOfProjectDetails.shouldBe(clickable, Duration.ofSeconds(10)));
        actions.click(createProjectPage.dataCrossClearTo.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on opportunity drop down edit project mode")
    public void click_on_opportunity_drop_down_edit_project_mode() {
        actions.click(createProjectPage.opportunityEditDropDown.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Click on agreement drop down edit project mode")
    public void click_on_agreement_drop_down_edit_project_mode() {
        actions.click(createProjectPage.agreementEditDropDown.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @When("Get project values before edit")
    public void get_project_values_before_edit() {
        opportunity = createProjectPage.opportunityValue.shouldBe(visible, Duration.ofSeconds(10)).getText();
        agreement = createProjectPage.agreementValue.shouldBe(visible, Duration.ofSeconds(10)).getText();
        projectPeriod = createProjectPage.projectPeriodValue.shouldBe(visible, Duration.ofSeconds(10)).getText();
    }

    @When("Get updated project values")
    public void get_updated_project_values() {
        opportunity = createProjectPage.opportunityEditDropDown.shouldBe(visible, Duration.ofSeconds(10)).getText();
        agreement = createProjectPage.agreementEditDropDown.shouldBe(visible, Duration.ofSeconds(10)).getText();
        projectPeriod = createProjectPage.monthFromPeriod.getAttribute("value") + "/" + createProjectPage.dayFromPeriod.getAttribute("value") + "/" + createProjectPage.yearFromPeriod.getAttribute("value") + " - " +
                createProjectPage.monthToPeriod.getAttribute("value") + "/" + createProjectPage.dayToPeriod.getAttribute("value") + "/" + createProjectPage.yearToPeriod.getAttribute("value");
    }

    @When("Click on cancel button on edit project mode")
    public void click_on_cancel_button_on_edit_project_mode() {
        actions.click(createProjectPage.cancelEditButton.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @Then("Verify project opportunity value is not updated")
    public void verify_project_opportunity_value_is_not_updated() {
        Assertions.assertEquals(opportunity, createProjectPage.opportunityValue.shouldBe(visible, Duration.ofSeconds(10)).getText());
    }

    @Then("Verify period date is not updated")
    public void verify_period_date_is_not_updated() {
        Assertions.assertEquals(projectPeriod, createProjectPage.projectPeriodValue.shouldBe(visible, Duration.ofSeconds(10)).getText());
    }

    @Then("Verify project details page opened {string}")
    public void verify_project_details_page_opened(String string) {
        Assertions.assertTrue(createProjectPage.headerOfProjectDetails.isDisplayed());
    }

    @When("Click on save button on edit project mode")
    public void click_on_save_button_on_edit_project_mode() {
        actions.click(createProjectPage.saveEditButton.shouldBe(clickable, Duration.ofSeconds(10)));
    }

    @Then("Verify project opportunity value is updated")
    public void verify_project_opportunity_value_is_updated() {
        System.out.println(opportunity);
        Assertions.assertTrue(opportunity.contains(createProjectPage.opportunityValue.getText()));
    }

    @Then("Verify project agreement value is updated")
    public void verify_project_agreement_value_is_updated() {
        Assertions.assertEquals(agreement, createProjectPage.agreementValue.shouldBe(visible, Duration.ofSeconds(10)).getText());
    }

    @Then("Verify project period date value is updated")
    public void verify_project_period_date_value_is_updated() {
        Assertions.assertEquals(projectPeriod, createProjectPage.projectPeriodValue.shouldBe(visible, Duration.ofSeconds(10)).getText());
    }


}