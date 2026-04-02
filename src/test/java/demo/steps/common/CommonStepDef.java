package demo.steps.common;

import com.codeborne.selenide.*;
import demo.context.SharedContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.PageElements;
import io.cucumber.datatable.DataTable;
import net.datafaker.Faker;
import org.junit.jupiter.api.Assertions;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.codeborne.selenide.Condition.*;

public class CommonStepDef {

    PageElements pageElements = new PageElements();

    SelenideElementActions actions = new SelenideElementActions();

    Random random = new Random();
    
    Faker faker = new Faker();
    

    private final SharedContext sharedContext = SharedContext.getInstance();
   
   

    @When("Selects different {string} option At index {string} than selected option from dropdown")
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

    @Then("Verify that dropdown values should not contain {string}")
    public void verifyDropdownNotContains(String expectedTedValue) {
        List<String> dropdownValues = pageElements.dropDownOptions.stream()
                .map(SelenideElement::getText)
                .collect(Collectors.toList());

        Assertions.assertFalse(dropdownValues.contains(expectedTedValue));
    }

    @When("Quick search for input {string}")
    public void quickSearch(String searchString) {
        String currentSearchString = searchString;
        List<String> specialFiles = List.of(
                "automation-valid-w2-form-ai-service-on.png",
                "automation-valid-w2-form-ai-service-off-create-using-ai.png",
                "automation-valid-w2-form-ai-service-off-create-manually.png",
                "automation-valid-w2-form-ai-service-on-change-form-status-rejected.png",
                "automation-valid-multiple-w2-forms-ai-service-on.png",
                "automation-valid-w2-form-ai-service-on-potential-dublicates.png"
        );



        // If searchString is in the special cases, look for an actual file in the directory
        if (specialFiles.contains(searchString.toLowerCase())) {
            currentSearchString = findFileContaining(searchString)
                    .orElse(searchString); // If file not found, use original search string
        }

        if (searchString.equals("unlink predefined location")){
            currentSearchString = sharedContext.getCreatedLocationName();
        }

        if(searchString.equals("DEACTIVATE_USER")){
            currentSearchString = sharedContext.getCreatedUserEmail();
        }

        if(searchString.equals("ACCOUNT_NAME_TO_UPDATE")){
            currentSearchString = sharedContext.getCreatedAccountName();
        }

        // Perform the quick search with the determined search string
        actions.input(
                pageElements.quickSearchInput.shouldBe(
                        visible, Duration.ofSeconds(10)
                ), currentSearchString
        );
        waitForLoadingSpinnerToDisappear();
    }

    @When("Search {string} on Select Search")
    public void searchOnSelectSearch(String searchString) {
        actions.input(
                pageElements.selectSearchInput.shouldBe(
                        visible, Duration.ofSeconds(10)
                ), searchString
        );
        waitForLoadingSpinnerToDisappear();
    }

    @When("Click Save Button of a section {string}")
    public void clickSaveButtonCheckIcon(String sectionName){
        actions.click(pageElements.saveButtonCheckIcon(sectionName).shouldBe(
                visible, Duration.ofSeconds(10)
        ));
    }
    
    @When("Select {int} value")
    public void select_value(Integer int1) {
        actions.click(pageElements.dropDownValues.get(int1).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on checkbox of index {string}")
    public void clickOnCheckbox(String index){
        // index should be index in array, not the on page index
        actions.click(pageElements.checkboxes.get(Integer.parseInt(index)).shouldBe(
                clickable, Duration.ofSeconds(10)
        ));
    }
    
    @Then("Verify error message is shown {string}")
    public void verify_error_message_is_shown(String string) {
        Assertions.assertEquals(string, pageElements.rolesErrorText.getText());
    }
    
    @When("Click on all checkboxes")
    public void clickOnAllCheckboxes(){
        pageElements.checkboxes.forEach(actions::click);
    }

    @When("Click on {string} checkbox")
    public void clickOnCheckboxByName(String checkboxName){
        actions.click(pageElements.checkboxByName(checkboxName).shouldBe(
                clickable, Duration.ofSeconds(10)
        ));

    }

    @When("Click Cancel Edit Button of a section {string}")
    public void clickCancelEditCrossIcon(String sectionName){
        actions.click(pageElements.cancelEditCrossIcon(sectionName).shouldBe(
                visible, Duration.ofSeconds(10)
        ));
    }

    @When("Click Edit Button of a section {string}")
    public void clickEditPencilIcon(String sectionName){
        actions.click(pageElements.editPencilIcon(sectionName).shouldBe(
                visible, Duration.ofSeconds(10)
        ));
    }

    @When("Remove all set values by clicking Delete Icons")
    public void removeAllSetValue(){
        pageElements.deleteIcons.forEach(actions::click);
    }

    @When("Click on delete icon on index {string} of section {string}")
    public void deleteByIndex(String index, String sectionName){
        actions.click(pageElements.deleteIcons.get(Integer.parseInt(index)).shouldBe(
                visible, Duration.ofSeconds(10))
        );
    }

    @When("Click on close-cross button on index {string} of section {string}")
    public void clickOnCloseCrossByIndex(String closeCrossIconIndex, String sectionName){
        actions.clickByAction(pageElements.closeCrossIcons.get(Integer.parseInt(closeCrossIconIndex)).shouldBe(
                visible, Duration.ofSeconds(10)
        ));
    }

    @When("Click Tab {string}")
    public void clickTab(String tabName){
        actions.click(pageElements.tabElement(tabName).shouldBe(
                visible, Duration.ofSeconds(10))
        );
    }

    @When("Click back to list button {string}")
    public void clickBackToListButton(String backToListButtonSection){
        actions.click(pageElements.backToListButton(backToListButtonSection).shouldBe(
                clickable, Duration.ofSeconds(10)
        ));
    }

    @When("Click on expand button on index {string} of section {string}")
    public void clickOnExpandSectionByIndex(String expandButtonIconIndex, String sectionName){
        actions.clickByAction(pageElements.expandIconByXpathIndex(expandButtonIconIndex).shouldBe(
                visible, Duration.ofSeconds(10)
        ));
    }

    @When("Enter value {string} into input {string}")
    public void enterValueIntoInput(String value, String inputName) {
        // Process the value if it contains a random placeholder
        value = processRandomValue(value);

        // Perform the action to input the value
        actions.input(pageElements.inputElement(inputName).shouldBe(
                visible, Duration.ofSeconds(10)
        ), value);
    }
    
    @When("Click on {string} button")
    public void clickOnButtonByButtonLabel(String buttonLabel){
        actions.click(pageElements.buttonElementByText(buttonLabel).shouldBe(
                visible, Duration.ofSeconds(10))
        );
    }


    @When("Click on {string} button {int} times")
    public void clickOnButtonByButtonLabelMultipleTimes(String buttonLabel, int numberOfClicks) {
        IntStream.range(0, numberOfClicks)
                .forEach(i -> clickOnButtonByButtonLabel(buttonLabel));
    }

    @When("Click on Back To Edit button")
    public void clickOnBackToEditButton(){
        actions.click(pageElements.backToEditButton.shouldBe(
                visible, Duration.ofSeconds(10))
        );
    }

    @Then("Verify button {string} is {string} displayed")
    public void verifyButtonIsDisplayed(String buttonLabel, String isDisplayed) {
        boolean shouldBeDisplayed = !isDisplayed.equalsIgnoreCase("not");
        Assertions.assertEquals(
                shouldBeDisplayed,
                pageElements.buttonElementByText(buttonLabel).isDisplayed(),
                String.format("Expected button '%s' to be %s displayed", buttonLabel, shouldBeDisplayed ? "" : "not")
        );
    }

    @Then("Verify span label is displayed:")
    public void verifySpanLabel(DataTable dataTable){
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertTrue(pageElements.spanLabel(columns.get("label")).isDisplayed(),
                    String.format("Unable to locate the span label '%s'", columns.get("label")));
        }
    }

    @Then("Verify paragraph label is {string}:")
    public void verifyParagraphLabel(String isDisplayed, DataTable dataTable) {
        boolean shouldBeDisplayed = !isDisplayed.equalsIgnoreCase("not displayed");
        dataTable.asMaps(String.class, String.class).forEach(columns -> {
            String label = columns.get("label");
            boolean isLabelDisplayed = pageElements.paragraphLabel(label).isDisplayed();
            if (shouldBeDisplayed) {
                Assertions.assertTrue(isLabelDisplayed,
                        String.format("Unable to locate the paragraph label '%s'", label));
            } else {
                Assertions.assertFalse(isLabelDisplayed,
                        String.format("The paragraph label '%s' should not be displayed", label));
            }
        });
    }

    @Then("Verify input element is displayed:")
    public void verifyInputElement(DataTable dataTable){
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertTrue(pageElements.inputElement(columns.get("Input Element Name")).isDisplayed(),
                    String.format("Unable to locate the input '%s'", columns.get("Input Element Name")));
        }
    }

    @Then("Verify close-cross icon is {string}")
    public void verifyCloseCrossIcon(String isDisplayed) {
        boolean shouldBeDisplayed = !isDisplayed.equalsIgnoreCase("not displayed");
        boolean isIconPresent = !pageElements.closeCrossIcons.isEmpty();
        boolean isIconVisible = isIconPresent && pageElements.closeCrossIcons.get(0).isDisplayed(); // Check visibility

        if (shouldBeDisplayed) {
            // Expect the icon to be both present AND visible
            Assertions.assertTrue(isIconPresent, "No close cross icon found when it should be displayed.");
            Assertions.assertTrue(isIconVisible, "Close cross icon is present but not visible.");
        } else {
            // If it should NOT be displayed, it can either be:
            // 1. Completely absent from the DOM
            // 2. Present in the DOM but hidden (not visible)
            Assertions.assertFalse(isIconVisible, "Close cross icon is visible when it should not be.");
        }
    }

    @Then("Verify that button {string} is {string}")
    public void verifyButtonState(String buttonText, String expectedState) {

        SelenideElement button;

        try {
            // Try finding the button by locating a <p> element with the given text, then moving to the parent <button>
            button = pageElements.buttonElementByText(buttonText)
                    .shouldBe(Condition.visible, Duration.ofSeconds(10))
                    .closest("button");
        } catch (Exception e) {
            // If <p> method fails, try finding the button directly by its text
            button = pageElements.buttonElementByText(buttonText)
                    .shouldBe(Condition.visible, Duration.ofSeconds(10));
        }

        // Determine expected condition (enabled or disabled)
        WebElementCondition condition = expectedState.equalsIgnoreCase("enabled") ? Condition.enabled : Condition.disabled;

        // Assert that the button meets the expected condition
        Assertions.assertTrue(
                button.is(condition),
                String.format("Expected button with text '%s' to be %s, but it was not.", buttonText, expectedState)
        );
    }

    // static methods
    public static void waitForLoadingSpinnerToDisappear() {
        try {
            SelenideElement loadingSpinner
                    = Selenide.$x("//div[@data-testid='loading-spinner']//*[local-name()='svg']");
            if(loadingSpinner.exists()){
                loadingSpinner.shouldBe(appear, Duration.ofSeconds(10));
                loadingSpinner.shouldBe(disappear, Duration.ofSeconds(10)); // Wait for the loading indicator to disappear
            }
        } catch (com.codeborne.selenide.ex.ElementNotFound e) {
            System.out.println("Loading spinner not found, proceeding...");
        } catch (Exception e) {
            System.out.println("Unexpected error while waiting for spinner: " + e.getMessage());
        }
    }

    /**
     * Searches for a file containing a given string in the 'documents' directory.
     *
     * @param searchString The string to search for within file names.
     * @return An Optional containing the matched file name, or empty if not found.
     */
    private Optional<String> findFileContaining(String searchString) {
        Path directory = Paths.get("src/test/resources/documents");

        try {
            return Files.list(directory)
                    .filter(Files::isRegularFile)
                    .map(Path::getFileName)
                    .map(Path::toString)
                    .filter(fileName -> fileName.contains(searchString))
                    .findFirst(); // Return the first matching file
        } catch (Exception e) {
            System.out.println("Error accessing directory: " + directory + " - " + e.getMessage());
            e.printStackTrace();
            return Optional.empty();
        }
    }

    /**
     * Processes the input value and replaces it with a random value if a pattern is found.
     *
     * Supports:
     *  - "random int [min, max]"
     *  - "random double [min, max]"
     *  - "random text" (Generates realistic text using Faker)
     *
     * @param value The input string, which may contain a pattern for random values.
     * @return The generated random value as a string, or the original value if no match is found.
     */
    private String processRandomValue(String value) {
        List<RandomPatternHandler> handlers = Arrays.asList(
                new RandomPatternHandler("random int \\[(\\d+), (\\d+)\\]",
                        matcher -> String.valueOf(generateRandomInt(
                                Integer.parseInt(matcher.group(1)),
                                Integer.parseInt(matcher.group(2))
                        ))
                ),
                new RandomPatternHandler("random double \\[(\\d+\\.?\\d*), (\\d+\\.?\\d*)\\]",
                        matcher -> String.valueOf(generateRandomDouble(
                                Double.parseDouble(matcher.group(1)),
                                Double.parseDouble(matcher.group(2))
                        ))
                ),
                new RandomPatternHandler("random text",
                        matcher -> generateRandomText()
                )
        );

        // Loop through handlers and process if a match is found
        for (RandomPatternHandler handler : handlers) {
            Matcher matcher = handler.pattern.matcher(value);
            if (matcher.matches()) {
                return handler.generator.apply(matcher);
            }
        }

        return value; // Return original value if no match
    }

    /**
     * Helper class to store regex patterns and their respective handlers.
     */
    private static class RandomPatternHandler {
        Pattern pattern;
        Function<Matcher, String> generator;

        RandomPatternHandler(String regex, Function<Matcher, String> generator) {
            this.pattern = Pattern.compile(regex);
            this.generator = generator;
        }
    }

    /**
     * Generates a random integer within the specified range [min, max].
     */
    private int generateRandomInt(int min, int max) {
        return new Random().nextInt(max - min + 1) + min;
    }

    /**
     * Generates a random double within the specified range [min, max].
     */
    private double generateRandomDouble(double min, double max) {
        return min + (max - min) * new Random().nextDouble();
    }

    /**
     * Generates a random text using Faker.
     */
    private String generateRandomText() {
        Faker faker = new Faker();
        return faker.lorem().sentence(); // Generates a realistic sentence
    }

    /**
     * Resolves the actual value to select from a dropdown.
     * If the input is "random", it selects a random visible option.
     * If the input is a predefined config key, it fetches the value from the config.
     * Otherwise, returns the option as-is.
     *
     * @param option The input option name from the step definition.
     * @return The resolved option to be selected.
    
    /**
     * Selects a random option from the dropdown.
     *
     * @return The text of a randomly selected dropdown option.
     * @throws IllegalStateException if the dropdown options are empty.
     */
   
}
