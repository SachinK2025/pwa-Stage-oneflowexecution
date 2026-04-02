package demo.step;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.chrome.ChromeOptions;
import demo.new_helper.SelenideElementActions;
import demo.page.UsersPage;

import java.util.HashMap;

public class ExportFileStepDef {
    ChromeOptions chromeOptions = new ChromeOptions();
    UsersPage usersPage = new UsersPage();
    SelenideElementActions actions = new SelenideElementActions();

    @Then("Verify {string} button on the page")
    public void verify_button_on_the_page(String exportData) throws Exception {
        Thread.sleep(500);
        Assertions.assertEquals(exportData, usersPage.exportFileButton.getText());
    }

    @When("Click on Export data button")
    public void click_on_Export_data_button() throws Exception {
        Thread.sleep(500);
        actions.click(usersPage.exportFileButton);
    }

    @Then("Verify {string} csv file button on the page")
    public void verify_csv_file_button_on_the_page(String fileFormat) throws Exception {
        Thread.sleep(500);
        Assertions.assertEquals(fileFormat, usersPage.csvFormatButton.getText());
    }

    @Then("Verify {string} xlsx file button on the page")
    public void verify_xlsx_file_button_on_the_page(String fileFormat) throws Exception {
        Thread.sleep(500);
        Assertions.assertEquals(fileFormat, usersPage.xlsxFormatButton.getText());
    }

    @When("Click on XLSX format button")
    public void click_on_XLSX_format_button() {
        actions.click(usersPage.xlsxFormatButton);
    }

    @When("Click on CSV format button")
    public void click_on_CSV_format_button() throws Exception {
        actions.click(usersPage.csvFormatButton);
        Thread.sleep(3000);
    }

    @Then("Verify {string} file is downloaded")
    public void verify_file_is_downloaded(String fileFormat) {
        HashMap<String, Object> chromePref = new HashMap<>();
        chromePref.put("profile.default_content_settings.popups", 0);

        String downloadsFilePath = System.getProperty("user.dir");
        chromePref.put("download.default_directory", downloadsFilePath);
        chromeOptions.setExperimentalOption("prefs", chromePref);
    }

    @Then("Verify admin sees {string} {string}")
    public void verify_admin_sees(String value, String fileAddress) {
        // Assert.assertTrue(FileReader.csvReader(fileAddress, value).contains(value));
    }

    @Then("Verify {string} button on the apprentice section")
    public void verify_button_on_the_apprentice_section(String exportData) {
        Assertions.assertEquals(exportData, usersPage.apprenticeexportFileButton.getText());
    }

    @When("Click on Export data button of apprentice section")
    public void click_on_Export_data_button_of_apprentice_section() throws Exception {
        Thread.sleep(500);
        actions.click(usersPage.apprenticeexportFileButton);
    }

    @Then("Verify {string} csv file button on the apprentice section")
    public void verify_csv_file_button_on_the_apprentice_section(String fileFormat) throws Exception {
        Thread.sleep(500);
        Assertions.assertEquals(fileFormat, usersPage.apprenticecsvFormatButton.getText());
    }

    @Then("Verify {string} xlsx file button on the apprentice section")
    public void verify_xlsx_file_button_on_the_apprentice_section(String fileFormat) {
        Assertions.assertEquals(fileFormat, usersPage.apprenticexlsxFormatButton.getText());
    }

    @When("Click on XLSX format button on the apprentice section")
    public void click_on_XLSX_format_button_on_apprentice_section() {
        actions.click(usersPage.apprenticexlsxFormatButton);
    }

    @When("Click on CSV format button on the apprentice section")
    public void click_on_CSV_format_button_on_the_apprentice_section() throws Exception {
        actions.click(usersPage.apprenticecsvFormatButton);
        Thread.sleep(3000);
    }
}