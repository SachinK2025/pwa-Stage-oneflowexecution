package demo.steps.common;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.PageElements;
import io.cucumber.java.en.When;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
public class DatePickerStepDef {

    PageElements pageElements = new PageElements();

    SelenideElementActions actions = new SelenideElementActions();

    @When("Inputs the {string} date with {string} positioned at index {string}")
    public void inputDateAtIndex(String datePickerType, String date, String pickerIndex) {
        validateDateFormat(date);

        String[] dateParts = date.trim().split("/");
        inputDateValue(pickerIndex, "month", dateParts[0]);
        inputDateValue(pickerIndex, "day", dateParts[1]);
        inputDateValue(pickerIndex, "year", dateParts[2]);
    }


    // private functions

    private void validateDateFormat(String date) {
        if (!date.matches("\\d{2}/\\d{2}/\\d{4}")) {
            throw new IllegalArgumentException("Invalid date format. Expected format is MM/dd/yyyy.");
        }
    }

    private void inputDateValue(String pickerIndex, String fieldType, String value) {
        actions.input(pageElements.datePickerInput(pickerIndex, fieldType)
                .shouldBe(visible, Duration.ofSeconds(10)), value);
    }
}
