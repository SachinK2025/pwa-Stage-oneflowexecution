package demo.step;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.PageElements;
import demo.page.ApprenticeProgramPage;
import demo.page.WageDocumentsPage;
import dev.failsafe.internal.util.Assert;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;
import org.openqa.selenium.interactions.Actions;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Keys;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import demo.new_util.Locator;


import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class CreateApprenticeProgramStepDef {
    ApprenticeProgramPage apprentice = new ApprenticeProgramPage();
    PageElements pageElements = new PageElements();
    WageDocumentsPage wage = new WageDocumentsPage();
    Faker faker = new Faker();

    Actions actions = new Actions(getWebDriver());
    SelenideElementActions action = new SelenideElementActions();
    String agreementName;
    String apprenticejobTitle;


    @When("Admin clicks on Apprentice Program submenu option")
    public void user_navigates_to_under() {
        action.click(apprentice.apprenticeProgramTab.shouldBe(visible, Duration.ofSeconds(20)));
    }

    @Then("the Add Apprentice Program button should be displayed")
    public void the_Add_Apprentice_Program_button_should_be_displayed() {
        apprentice.addApprenticeProgramsButton.shouldBe(Condition.visible, Duration.ofSeconds(15));
    }

    // scenario 1 : verify "Add Apprentice Program" form should be displayed

    @When("user clicks on Add Apprentice Program Button")
    public void user_clicks_on_Add_Apprentice_Program_Button() {
        action.click(apprentice.addApprenticeProgramsButton.shouldBe(visible, Duration.ofSeconds(20)));
        Selenide.sleep(2000);
    }

    @Then("the Add Apprentice Program form should be displayed")
    public void the_Add_Apprentice_Program_form_should_be_displayed() {
        apprentice.addApprenticeProgramPopupPage.shouldBe(Condition.visible);
    }


    @Then("apprentice program details page has label")
    public void apprentice_program_details_page_has_label(io.cucumber.datatable.DataTable dataTable) {

        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), Locator.locator(columns.get("locator")).getText());
        }
    }

    @Then("Verify Create button is on add apprentice program page")
    public void verify_create_button_is_on_add_apprentice_program_page() {
        Assertions.assertTrue(apprentice.createbutton.isDisplayed());
    }

    @Then("Verify Cancel button is on add apprentice program page")
    public void verify_cancel_button_is_on_add_apprentice_program_page() {
        Assertions.assertTrue(apprentice.cancelButton.isDisplayed());
    }

    // Scenario 3 : User should be able to create a apprentice program
    @When("Enter {string} ProgramUnion name input box")
    public void EnterProgramUnionnameinputbox(String string) {
        String fakeName = faker.name().title();
        action.input(apprentice.programNameInputBox, fakeName);
        agreementName = apprentice.programNameInputBox.getAttribute("value");
    }

    @When("Click on Workgroup dropdown")
    public void Click_on_Workgroup_dropdown() {
        action.click(apprentice.workGroupDropDown.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Select {int} value from {string} field")
    public void select_value_from_field(Integer int1, String string) {
        if(apprentice.dropDownValue.get(0).exists()) {
            String jobname = apprentice.dropDownValue.get(int1).getText();
            System.out.println(jobname);
            action.click(apprentice.dropDownValue.get(int1).shouldBe(clickable, Duration.ofSeconds(20)));
            Selenide.sleep(3000);
            if (jobname.equals("Journeyman")) {
                Assertions.assertTrue(apprentice.wagefileLable.isDisplayed());
                Assertions.assertTrue(apprentice.workGroupLable.isDisplayed());
                Assertions.assertTrue(apprentice.workClassificationLable.isDisplayed());
                Assertions.assertTrue(apprentice.WDdateLable.isDisplayed());

                Assertions.assertTrue(apprentice.wageFileInputValue.isDisplayed());
                String actualvalue = apprentice.wageFileInputValue.getText();
                Assertions.assertFalse(actualvalue.trim().isEmpty());

                Assertions.assertTrue(apprentice.workGroupInputValue.isDisplayed());
                String workGroupActualValue = apprentice.workGroupInputValue.getText();
                Assertions.assertFalse(workGroupActualValue.trim().isEmpty());

                Assertions.assertTrue(apprentice.workClassificationInputValue.isDisplayed());
                String WorkClassificationActualvalue = apprentice.workClassificationInputValue.getText();
                Assertions.assertFalse(WorkClassificationActualvalue.trim().isEmpty());

            }
        }
        else {
            System.out.println("Job title input not present. Skipping this step.");
        }

    }

    @When("Enter effective Month {string}")
    public void Enter_effective_Month(String month) {
        action.input(apprentice.effectivestartDateMonth, month);
    }

    @When("Enter effective day {string}")
    public void Enter_effective_day(String day) {
        action.input(apprentice.effectivestartDateDay, day);
    }

    @When("Enter effective year {string}")
    public void Enter_effective_year(String year) {
        action.input(apprentice.effectiveStartDateYear, year);
    }

    @When("Enter End Month {string}")
    public void Enter_End_Month(String month) {
        action.input(apprentice.endDateMonth, month);
    }

    @When("Enter End day {string}")
    public void Enter_End_day(String day) {
        action.input(apprentice.endDateDay, day);
    }

    @When("Enter End year {string}")
    public void Enter_End_year(String year) {
        action.input(apprentice.endDateYear, year);
    }

    @When("Enter {string} apprebtice ratio")
    public void Enter_apprebtice_ratio(String ratio) {
        action.click(apprentice.addApprenticeProgramPopupPage);
        action.input(apprentice.apprenticeRatioValue, "1:4");
    }

    @When("Click on Browse button")
    public void Click_on_Browse_button() {
        File file = new File("src/test/resources/document/595W Wage Sheet Effective.pdf");
        String absolutePath = file.getAbsolutePath();
        apprentice.browserButton.sendKeys(absolutePath);
    }

    @When("Verify file is uploaded")
    public void Verify_file_is_uploaded() {
        Selenide.sleep(3000);
        Assertions.assertTrue(apprentice.fileUploadProgressBar.isDisplayed());
    }


    @Then("Verify apprentice program is created")
    public void Verify_apprentice_program_is_created() {
        Selenide.sleep(2000);
        System.out.println(agreementName);
        boolean isProgramFound = apprentice.programUnionValue.stream()
                .map(SelenideElement::getText)
                .anyMatch(text -> text.equalsIgnoreCase(agreementName));

        Assertions.assertTrue(isProgramFound, "Expected apprentice program '" + agreementName + "' to be present in the list, but it was not found.");
    }

    @When("Click on pop up yes button")
    public void Click_on_pop_up_yes_button() {
        action.click(apprentice.unsaveDatabutton.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Apprentice program form should be close without save")
    public void Apprentice_program_form_should_be_close_without_save() {
        Selenide.sleep(2000);
        if (agreementName == null || agreementName.isEmpty()) {
            apprentice.addApprenticeProgramsButton.shouldBe(Condition.visible, Duration.ofSeconds(15));
            Assertions.assertTrue(apprentice.addApprenticeProgramsButton.isDisplayed());
        } else {
            System.out.println(agreementName);
            boolean isUnionFound = false;
            for (SelenideElement element : apprentice.programUnionValue) {
                System.out.println(element.getText());
                if (element.getText().contains(agreementName)) {
                    isUnionFound = true;
                    break; // Stop as soon as we find the "union"
                }
            }
            Assertions.assertFalse(isUnionFound, "The value 'union' is present in the program names!");
        }
    }


    @Then("Verify empty date field")
    public void Verify_empty_date_field(DataTable dataTable) {
        Selenide.sleep(1200);
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            Assertions.assertEquals(columns.get("value"), apprentice.listOfRequiredFieldForDate
                    .get(Integer.parseInt(columns.get("index"))).shouldBe(visible, Duration.ofSeconds(15)).getText());
        }
    }

    @When("Select Apprentice Program Id")
    public void Select_Apprentice_Program_Id() {
        action.click(apprentice.listOfProgramId.get(0).shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("Select {string} tab")
    public void Select_tab(String tab) {
        SelenideElement elementTab = Selenide.$x("//p[contains(text(), '" + tab + "')]");
        action.click(elementTab.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("Click on {string} buttons")
    public void Click_on_buttons(String buttonLabel){
        SelenideElement element = Selenide.$x("//p[contains(text(), '" + buttonLabel + "')]");  //p[text()='Add Job Title']
        action.click(element.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("Enter {string} apprentice level")
    public void Enter_apprentice_level(String string) {
        int number = faker.number().numberBetween(1, 10);
        String apprenticeLevel = "Level " + number;
        if (apprentice.apprenticeEditIcon.isDisplayed()) {
            action.click(apprentice.apprenticeEditIcon.shouldBe(visible, Duration.ofSeconds(15)));
            action.click(apprentice.addLevelButton.shouldBe(visible, Duration.ofSeconds(15)));
            for (SelenideElement input : apprentice.inputFields) {
                String currentValue = input.getValue();
                if (currentValue == null || currentValue.isEmpty()) {
                    input.setValue(apprenticeLevel);
                    break;
                }
            }
        } else {
            action.input(apprentice.levelInputBox, apprenticeLevel);
        }
    }

    @When("Enter {string} level percentage")
    public void Enter_level_percentage(String string) {

        boolean found = false;
        for (SelenideElement input : apprentice.inputFields) {
            if (input.getValue().isEmpty()) {
                input.setValue("30");// String.valueOf("30"));
                break;
            }
        }

    }

    @When("Click on create button on Apprentice level page")
    public void Click_on_create_button_on_Apprentice_level_page() {
        if (apprentice.ApprenticeAndFringeCreateButton.isDisplayed()) {

            action.click(apprentice.ApprenticeAndFringeCreateButton.shouldBe(visible, Duration.ofSeconds(15)));

        } else {

            action.click(apprentice.apprenticeSaveButton.shouldBe(visible, Duration.ofSeconds(15)));
        }
    }

    @Then("Verify Apprentice level is created")
    public void Verify_Apprentice_level_is_created() {
        for (SelenideElement apprenticelevelnumber : apprentice.levelcreated) {
            apprenticelevelnumber.shouldBe(visible);
            Assertions.assertTrue(apprenticelevelnumber.isDisplayed());
        }
    }

    @Then("Verify page details has label {string}")
    public void Verify_page_details_has_label(String label) {
        SelenideElement labelName = Selenide.$x("//span[text()='" + label + "' or contains(@class, '*')]");
        String name = labelName.getText();
        Assertions.assertTrue(name.equals("Level Name 1 - [%]") || name.equals("Fringe Benefit Name 1"));
    }

    // Fringe Benefit Name

    @When("Enter {string} Fringe Benefit Name")
    public void Enter_Fringe_Benefit_Name(String string) {
        String fringeName = faker.lorem().word();
        if (apprentice.fringeBenefitEditIcon.isDisplayed()) {
            action.click(apprentice.fringeBenefitEditIcon.shouldBe(visible, Duration.ofSeconds(15)));
            action.click(apprentice.addFringeBenefitNameButton.shouldBe(visible, Duration.ofSeconds(15)));
            for (SelenideElement input : apprentice.inputFields) {
                String currentValue = input.getValue();
                if (currentValue == null || currentValue.isEmpty()) {
                    input.setValue(fringeName);
                }
            }
        } else {
            action.input(apprentice.inputFields.get(0), fringeName);
        }

    }

    @When("Click on create button on Fringe Benefit Name page")
    public void Click_on_create_button_on_Fringe_Benefit_Name_page() {

        if (apprentice.ApprenticeAndFringeCreateButton.isDisplayed()) {

            action.click(apprentice.ApprenticeAndFringeCreateButton.shouldBe(visible, Duration.ofSeconds(15)));

        } else {
            action.click(apprentice.fringeBenefitSaveButton.shouldBe(visible, Duration.ofSeconds(15)));
        }
    }

    @Then("Verify Fringe Benefit Name is created")
    public void Verify_Fringe_Benefit_Name_is_created() {
        Assertions.assertTrue(apprentice.fringeBenefitNamecreated.isDisplayed());
    }

    // Verify Wages scenario

    @Then("Verify user is on the wages tab")
    public void verify_user_is_on_the_wages_tab() {
        Assertions.assertTrue(apprentice.wagesJournymanAndOtherHeading.isDisplayed());
        Assertions.assertTrue(apprentice.addJobTitleButton.isDisplayed());
        Assertions.assertTrue(apprentice.wagesApprenticeHeading.get(0).isDisplayed());
    }

    @Then("heading should be {string} and {string}")
    public void heading_should_be_and(String journyman, String wageApprentice) {
        String heading = apprentice.wagesJournymanAndOtherHeading.getText();// wagesJournymanAndOtherHeading.getText();
        String heading2 = apprentice.wagesApprenticeHeading.get(0).getText();
        Assertions.assertEquals(heading, journyman);
        Assertions.assertEquals(heading2, wageApprentice);
    }

    @Then("No job title are created, {string} message should appear")
    public void No_job_title_are_created_message_should_appear(String string) {
        if (!apprentice.wagesTableHeading.isDisplayed()) {
            boolean found = apprentice.noIteamMessage.stream()
                    .anyMatch(e -> e.getText().equalsIgnoreCase("no items to display"));
            Assertions.assertTrue(found, "'No items to display' text was not found!");
        }
    }

    @Then("Verify Add job title side panel")
    public void Verify_Add_job_title_side_panel() {
        Selenide.sleep(1000);
        if(apprentice.jobTitleLable.exists()) {
            Assertions.assertTrue(apprentice.jobTitleLable.isDisplayed());
        }else {
            System.out.println("Job title input not present. Skipping this step.");
        }
    }

    @When("Click on wage {string} dropdown")
    public void Click_on_wage_dropdown(String dropdown) {
        SelenideElement element = Selenide.$x("//span[text()='" + dropdown + "']/../../div/div/div");
        if(element.exists()) {
            action.click(element.shouldBe(clickable, Duration.ofSeconds(15)));
        }else {
            System.out.println("Job title input not present. Skipping this step.");
        }
    }


    @When("Click on Add button")
    public void Click_on_Add_button() {
            apprenticejobTitle = apprentice.apprenticeJobTitleValue.getText();
            System.out.println(apprenticejobTitle);
            Assertions.assertTrue(apprentice.addButton.isDisplayed());
            action.click(apprentice.addButton.shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @When("Click on delete buttun")
    public void Click_on_delete_button() {
        action.click(apprentice.addJobTitleDeleteButton.get(0).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    @Then("verify pop up message {string}")
    public void verify_popup_message(String message) {
        String deleteMessage =apprentice.deleteMassage.getText();
        System.out.print(deleteMessage);
        //Assertions.assertEquals(,message);
    }

    @Then("Verify Job title is created")
    public void Verify_Job_title_is_created() {
        String expectedJobTitle = apprentice.tableJobTitleValue.get(0).getText();
        Assertions.assertEquals(expectedJobTitle, apprenticejobTitle);
    }

    @Then("Verify Job title should be deleted")
    public void Verify_Job_title_should_be_deleted(){
       action.click(apprentice.deleteButton.shouldBe(clickable, Duration.ofSeconds(15)));
       Selenide.sleep(2000);
       System.out.println(apprentice.tableJobTitleValue.get(0).getText());
       String value = apprentice.tableJobTitleValue.get(0).getText();
       Assertions.assertNotEquals(value,"Forman");
    }

    @Then("Add job title details page has label")
    public void Add_job_title_details_page_has_label(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : data) {
            String a = columns.get("value");
            System.out.println(a);
            if (columns.get("value").equals("Total")) {
                Assertions.assertEquals(columns.get("value"), Locator.locatorOflable(columns.get("locator")).getText());
                break;
            } else {
                Assertions.assertEquals(columns.get("value"), Locator.locators(columns.get("locator")).getText());
            }
        }
    }

    @Then("Verify Add button is on add job title page")
    public void Verify_Add_button_is_on_add_job_title_page() {
        Assertions.assertTrue(apprentice.addButton.isDisplayed());
        Assertions.assertFalse(apprentice.addButton.isEnabled(), "Button should be disabled");
    }

    @Then("Verify Cancel button is on add job title page")
    public void Verify_Cancel_button_is_on_add_job_title_page() {
        if(apprentice.cancelButton.exists()) {
            Assertions.assertTrue(apprentice.cancelButton.isDisplayed());
        }
        else {
            System.out.println("Job title input not present. Skipping this step.");
        }
    }

    @Then("Enter journeyman and others wage rate")
    public void Enter_journeyman_and_others_wage_rate() {
        if(apprentice.wageRate.exists()) {
            int wagevalue = faker.number().numberBetween(30, 100);
            String wageText = String.valueOf(wagevalue);
            if (apprentice.wageRate.isDisplayed()) {
                actions.moveToElement(apprentice.wageRate).click().sendKeys(Keys.DELETE).sendKeys(wageText).perform();
            } else {
                Assertions.assertTrue(apprentice.wageRateValue.get(1).isDisplayed());
            }
        }
        else {
            System.out.println("Job title input not present. Skipping this step.");
        }
    }

    @Then("Enter journeyman and others fringe rate")
    public void Enter_journeyman_and_others_fringe_rate() {
        if(apprentice.fringeRate.get(0).exists()) {
            int fringeValue = faker.number().numberBetween(30, 100);
            String fringeText = Integer.toString(fringeValue);
            actions.moveToElement(apprentice.fringeRate.get(0)).click().sendKeys(Keys.DELETE).sendKeys(fringeText)
                    .perform();
        }else {
            System.out.println("Job title input not present. Skipping this step.");
        }
    }

    @Then("Verify total value")
    public void Verify_total_value() {
        if(apprentice.totalinput.exists()) {
            Assertions.assertTrue(apprentice.totalinput.isDisplayed());
            if (apprentice.wageRate.isDisplayed()) {
                int wage = Integer.parseInt(apprentice.wageRate.getValue());
                int fringe = Integer.parseInt(apprentice.fringeRate.get(0).getValue());
                int ExpectedTotal = wage + fringe;
                Assertions.assertEquals(ExpectedTotal, Integer.parseInt(apprentice.totalinput.getValue()));
            } else {
                double wage = Double.parseDouble(apprentice.wageRateValue.get(1).getText().replaceAll("[$\\s]", "").trim());
                int fringe = Integer.parseInt(apprentice.fringeRate.get(0).getValue());
                double ExpectedTotal = wage + fringe;
                Assertions.assertEquals(ExpectedTotal, Double.parseDouble(apprentice.totalinput.getValue().replaceAll("[$\\s]", "").trim()));
            }
        }else {
            System.out.println("Job title input not present. Skipping this step.");
        }

    }

    @Then("The Upload Files button should be displayed")
    public void The_Upload_Files_button_should_be_displayed() {
        Assertions.assertTrue(apprentice.uploadNewFileVersionButton.isDisplayed());
    }

    @Then("Upload Document details page has browser button")
    public void Upload_Document_details_page_has_browser_button() {
        actions.sendKeys(Keys.PAGE_DOWN).perform();
        Selenide.executeJavaScript("window.scrollTo(0, document.body.scrollHeight)");
        Selenide.sleep(2000);
        Assertions.assertTrue(apprentice.fileSelectorBrowserbutton.isDisplayed());
    }

    @Then("Verify Upload button is on Upload Apprentice page")
    public void Verify_Upload_button_is_on_Upload_Apprentice_page() {
        apprentice.createbutton.shouldBe(Condition.disabled);
    }

    @Then("Verify Cancel button is on Upload Apprentice page")
    public void Verify_Cancel_button_is_on_Upload_Apprentice_page() {
        Assertions.assertTrue(apprentice.cancelButton.isDisplayed());
    }

    @Then("Verify Upload Document title side panel")
    public void Verify_Upload_Document_title_side_panel() {
        String title= apprentice.uploadFileSidePanelTitle.getText();
        Assertions.assertEquals(title, "Upload Document");
    }

    @Then("Verify File is uploaded")
    public void Verify_File_is_uploaded() {
        SelenideElement fileName = Selenide.$x("//div[contains(@data-testid, '_fileName')]");
        String file = fileName.getText();
        System.out.println(file);
        Assertions.assertEquals(file, "595W Wage Sheet Effective.pdf");
    }

    @Then("Upload document should be close without save")
    public void Upload_document_should_be_close_without_save() {
        Selenide.sleep(2000);
        apprentice.uploadNewFileVersionButton.shouldBe(Condition.visible, Duration.ofSeconds(15));
        Assertions.assertTrue(apprentice.uploadNewFileVersionButton.isDisplayed());
    }

    @When("Select {int} value from {string} dropdown")
    public void select_value_from_dropdown(Integer int1, String string) {
            action.click(wage.dropDownValue.get(int1).shouldBe(clickable, Duration.ofSeconds(20)));
            Selenide.sleep(1000);
    }
}
