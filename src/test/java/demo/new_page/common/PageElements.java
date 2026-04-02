package demo.new_page.common;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import java.util.List;

public class PageElements {

    public ElementsCollection dropDownOptions
            = Selenide.$$x("//ul[@data-testid='select-options-list']//li//span");

    public ElementsCollection deleteIcons
            = Selenide.$$x("//button//img[@alt='DeleteIcon']");

    public ElementsCollection closeCrossIcons
            = Selenide.$$x("//button/img[@alt='CloseIcon'] | " +
            "//*[local-name()='svg']/*[local-name()='use' " +
            "and @data-testid='icon-close']");

    public SelenideElement rolesErrorText = Selenide.$x("//article[@data-testid='create-project-team' or @data-testid='project-team']/div/div/p");

    public ElementsCollection checkboxes
            = Selenide.$$x("//input[@type='checkbox' and not(@readonly)]");

    public ElementsCollection potentialDublicateIcons
            = Selenide.$$x("//img[@alt='DuplicateIcon']");

    public ElementsCollection aiInsufficientConfidenceLevelWarnings
            = Selenide.$$x("//article[contains(@data-testid, 'w2-form')][@data-expanded='true']" +
            "//div[@data-warning='true']//div[contains(@class, 'cursor-pointer')]" +
            "//*[local-name()='svg']");
    public ElementsCollection dropDownValues = Selenide.$$x("//li[@role='button']");
    public ElementsCollection addressdropDownValues = Selenide.$$x("//input[@data-testid='address-input']/following::ul[1]/li");

    public SelenideElement quickSearchInput
            = Selenide.$x("//input[@id='table-search']");

    public SelenideElement hoverMessage
            = Selenide.$x("//div[@data-theme='light']");

    public SelenideElement saveButton
            = Selenide.$x("//button[@data-testid='save-button']");

    public SelenideElement backToEditButton
            = Selenide.$x("//button[@type='button' and text() = 'Back to edit']");

    public SelenideElement selectSearchInput
            = Selenide.$x("//input[@data-testid='select-search-input']");

    public SelenideElement alreadySelectedOption(String dropDownIndexOnPage){
        // dropDownIndexOnPage --> This index is a index of a dropdown on the page,
        // if its = 1 --> it means first dropdown on the page
        return Selenide.$x(
                "(//div[@data-testid='select-wrapper']//span)[" +dropDownIndexOnPage + "]"
        );
    }

    public SelenideElement dropDownElement(String dropdownName){
        return Selenide.$x(String.format(
                "//span[text()='%s']/../..//div[@data-testid='select-wrapper']", dropdownName)
        );
    }

    public SelenideElement dropDownOptionElement(String option) {
        String xpath =
                "//ul[@data-testid='select-options-list']//li[@title='" + option + "']" +
                        " | //ul[@data-testid='dropdown-menu-options-list']//li[@title='" + option + "']" +
                        " | //ul[@data-testid='select-options-list']//span[text()='" + option + "']" +
                        " | //ul[@data-testid='dropdown-menu-options-list']//span[text()='" + option + "']";

        return Selenide.$x(xpath);
    }
    public SelenideElement datePickerInput(String pickerIndex, String fieldType) {
        return Selenide.$x(String.format("(//input[@name='%s'])[%s]", fieldType, pickerIndex));
    }

    public SelenideElement saveButtonCheckIcon(String saveButtonSection){
        return Selenide.$x(String.format("//*[contains(@data-testid,'save-button-%s')]", saveButtonSection));
    }

    public SelenideElement cancelEditCrossIcon(String cancelEditButtonSection){
        return Selenide.$x(String.format("//*[contains(@data-testid,'cancel-button-%s')]", cancelEditButtonSection));
    }

    public SelenideElement editPencilIcon(String editButtonSection){
        return Selenide.$x(String.format("//*[contains(@data-testid,'edit-block-%s')]", editButtonSection));
    }

    public SelenideElement tabElement(String tabName) {
        List<String> exceptions = List.of("activityAllocation", "employeeAllocation");

        String formattedTabName = exceptions.contains(tabName) ? tabName : tabName.toLowerCase();

        return Selenide.$x(String.format(
                "//button[contains(@id, 'tab') and @data-testid='tab-%s']", formattedTabName)
        );
    }

    public SelenideElement backToListButton(String backToListButtonSection){
        return Selenide.$x(String.format("//button/p[text()='%s']", backToListButtonSection));
    }

    public SelenideElement spanLabel(String textValue){
        return Selenide.$x(String.format("//span[text()=\"%s\" and not(@title=\"%s\")]", textValue, textValue));
    }

    public SelenideElement paragraphLabel(String textValue){
        return Selenide.$x(String.format("//p[text()=\"%s\" and not(@title=\"%s\")]", textValue, textValue));
    }

    public SelenideElement expandIconByXpathIndex(String iconIndex){
        return Selenide.$x(
                String.format(
                        "(//*[local-name()='svg']/*[local-name()='use' and @data-testid='icon-arrow-up'])[%s]",
                        iconIndex)
        );
    }

    public SelenideElement inputElement(String inputName){
        return Selenide.$x(String.format(
                "//span[text()=\"%s\"]/../../div//input | " +
                        "//p[text()=\"%s\"]/../..//div//input | " +
                        "//input[@data-testid='input-%s']",
                inputName, inputName, inputName
        ));
    }

    public SelenideElement buttonElementByText(String buttonText){
        return Selenide.$x(String.format(
                "//button//p[text()='%s'] | //button[text()='%s']", buttonText, buttonText)
        );
    }

    public SelenideElement checkboxByName(String checkboxName){
        return Selenide.$x(String.format("//label[span[text()='%s']]//input", checkboxName));
    }


}
