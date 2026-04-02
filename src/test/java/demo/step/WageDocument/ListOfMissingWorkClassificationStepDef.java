package demo.step.WageDocument;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import demo.new_helper.SelenideElementActions;
import demo.page.AccountsPage;
import demo.page.WageDocumentsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.visible;

public class ListOfMissingWorkClassificationStepDef {
    WageDocumentsPage wage = new WageDocumentsPage();
    SelenideElementActions actions = new SelenideElementActions();
    AccountsPage accountsPage = new AccountsPage();

    @When("Click on missing work classification")
    public void Click_on_missing_work_classification() {
        actions.click(wage.missingWorkClassificationCheckBox.shouldBe(visible, Duration.ofSeconds(15)));
    }


    @Then("The {string} column value should be {string}")
    public void The_column_value_should_be(String columnName, String text) {
        ElementsCollection missValue = Selenide.$$x("//div[contains(@data-testid,'_" + columnName + "')]");
        List<String> columnValues = missValue.texts();
        for (String value : columnValues) {
            Assertions.assertEquals(value, text);
        }
    }

    @Then("Admin is able to see missing work classification wage details")
    public void Admin_is_able_to_see_missing_work_classification_wage_details() {
        String text = wage.descriptionLable.getText();
        Assertions.assertTrue(wage.wageDetailsTitle.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertEquals(text, "Description");
        Assertions.assertTrue(wage.wageDescription.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertTrue(wage.addWorkClassificationButton.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed());
        Assertions.assertEquals(wage.noIteamsmessage.getText(), "no items to display");
    }

    @Then("the Missing Work Classification count should match the number of rows in {string} column")
    public void the_Missing_Work_Classification_count_should_match_the_number_of_rows_in_column(String string) {
        List<String> columnValues = wage.missWorkgroup.texts();
        String text = wage.missingCount.text();
        long dashCount = columnValues.stream()
                .map(String::trim)
                .filter("-"::equals)
                .count();

        int number = Integer.parseInt(text.replaceAll("[^0-9]", ""));
        Assertions.assertEquals(number, dashCount);

    }
}
