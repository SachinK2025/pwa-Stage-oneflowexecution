package demo.step.WageDocument;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.page.AccountsPage;
import demo.page.WageDocumentsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

public class ListOfWorkClassificationStepDef {
    WageDocumentsPage wage = new WageDocumentsPage();
    SelenideElementActions actions = new SelenideElementActions();
    AccountsPage accountsPage = new AccountsPage();

    String workClassificationValue;

    @When("User clicks on Wd number")
    public void User_clicks_on_Wd_number() {
        actions.click(wage.wageDocumentList.get(0).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Admin is able to see the {string} filtered list with search value")
    public void Admin_is_able_to_see_the_filtered_list_with_search_value(String wagedata) {
        ElementsCollection elements = Selenide.$$x("//div[contains(@data-testid, '_" + wagedata + "')]");
        String value = accountsPage.quickSearchInputBox.getValue();
        for (SelenideElement element : elements) {
            String text = element.getText().trim();
            Assertions.assertEquals(text, value);
        }

    }

    @Then("Admin is able to see the error message No Items To Display")
    public void Admin_is_able_to_see_the_error_message_No_Items_To_Display() {
        Assertions.assertTrue(wage.errorMessage.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
    }


    @When("Admin clicks on Wage Code")
    public void Admin_clicks_on_WageCode() {
        actions.click(wage.wageCodeList.get(0).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Admin is able to see the wage details")
    public void Admin_is_able_to_see_the_wage_details() {
        String text= wage.descriptionLable.getText();
        Assertions.assertTrue(wage.wageDetailsTitle.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertEquals(text,"Description");
        Assertions.assertTrue(wage.wageDescription.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(wage.addWorkClassificationButton.shouldBe(visible,Duration.ofSeconds(15)).isDisplayed());

    }
    @When("Admin enters {string} on search field")
    public void admin_enters_on_search_field(String searchValue) {
        ElementsCollection elements = Selenide.$$x("//div[contains(@data-testid, '_" + searchValue + "')]");
        workClassificationValue = elements.get(0).getText().trim();
        actions.input(accountsPage.quickSearchInputBox.shouldBe(visible, Duration.ofSeconds(15)), workClassificationValue);
    }

    @When("Click on delete work classification")
    public void Click_On_delete_work_classification() {
        actions.click(wage.deleteWorkClassificationBustton.get(0).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Verify {string} confirm button is on work classification page")
    public void Verify_confirm_button_is_on_work_classification_page(String button) {
        Assertions.assertEquals(button,wage.deleteButton.getText());
    }

    @Then("Verify {string} discard button is on work classification page")
    public void Verify_discard_button_is_on_work_classification_page(String button) {
        Assertions.assertEquals(button,wage.cancelButton.getText());
    }

    @Then("The confirmation pop-up about deleting data is shown on work classification page: {string}")
    public void theConfirmationPopUpAboutDeletingDataIsShownOnWorkClassificationPage(String string) {
        Assertions.assertEquals(string, wage.confirmText.getText());
    }

    @And("Click on delete button on work classification delete")
    public void Click_on_delete_button_on_work_classification_delete() {
        ElementsCollection workClassifications = Selenide.$$x("//div[contains(@data-testid, '_workClassification')]");
        workClassificationValue = workClassifications.get(0).getText();
        actions.click(wage.deleteButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Verify work classification is deleted")
    public void Verify_work_classification_is_deleted() {
        Assertions.assertNotEquals(workClassificationValue, wage.firstnameOfWorkClassification.get(0).getText());
    }

    @And("Click on cancel button on work classification delete")
    public void Click_on_cancel_button_on_work_classification_delete() {
        actions.click(wage.cancelButton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Verify work classification is not deleted")
    public void Verify_work_classification_is_not_deleted() {
        ElementsCollection workClassifications = Selenide.$$x("//div[contains(@data-testid, '_workClassification')]");
        workClassificationValue = workClassifications.get(0).getText();
        Assertions.assertEquals(workClassificationValue, wage.firstnameOfWorkClassification.get(0).getText());
    }


}
