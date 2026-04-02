package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class CreateTaxPayerPage {

    public SelenideElement searchField = Selenide.$x("//*[@placeholder='Search by Name or ID']");

    //public SelenideElement searchedProject = Selenide.$x("//*[@class='underline'])[1]");

    public ElementsCollection searchedProject = Selenide.$$x("//*[@class='underline']");

    public SelenideElement teamTab = Selenide.$x("//*[text()='team']");

    public ElementsCollection dropDownValue = Selenide.$$x("//li[@role='button']");

    public SelenideElement addTaxpayerbutton = Selenide.$x("//*[text()='Add Taxpayer']");

    public ElementsCollection listOfRoles = Selenide.$$x("//ul[@data-testid='select-options-list']/li");

    public SelenideElement typeDropDown = Selenide.$x("//span[text()='Type']/../following::div/div/div");

    public SelenideElement timeZoneDropDown = Selenide.$x("//span[text()='time zone']/../following::div/div/div");

    public SelenideElement fullName = Selenide.$x("//*[@name='fullName']");

    public SelenideElement phoneType = Selenide.$x("//*[@data-testid='phone-0-type']");

    public SelenideElement number = Selenide.$x("//*[@data-testid='phone-0-number']");

    public SelenideElement address1 = Selenide.$x("//*[@name='address1']");

    public SelenideElement city = Selenide.$x("//*[@name='city']");

    public SelenideElement state = Selenide.$x("(//p[contains(@class,'w-auto min-w-0 grow select-none truncate data')])[1]");

    public SelenideElement primaryEmail = Selenide.$x("//*[@name='primaryEmail']");

    public SelenideElement zip = Selenide.$x("//*[@data-testid='zip-input']");

    public SelenideElement createButton = Selenide.$x("//*[@type='submit']");

    public SelenideElement cancelButton = Selenide.$x("//*[@data-testid='cancel-button']");

    public SelenideElement recommendedCheckbox = Selenide.$x("(//*[@type='radio'])[2]");

    public SelenideElement continueButton = Selenide.$x("//*[text()='continue']");

    public SelenideElement taxpayerId = Selenide.$x("(//*[contains(@class,'text-inherit font-normal whitespace-break-spaces break-words')])[1]");

    public SelenideElement checkBox = Selenide.$x("(//*[@data-testid='icon-checkbox-unchecked'])[2]");

    public SelenideElement sendMailButton = Selenide.$x("//*[text()='Send Mail']");

    public SelenideElement copyEmail = Selenide.$x("(//*[@data-testid='copy-from-account-button'])[1]");

    public SelenideElement taxpayerTab = Selenide.$x("//*[text()='Taxpayer']");

    public SelenideElement taxpayerHeader = Selenide.$x("(//*[text()='Taxpayer'])[2]");

    public SelenideElement typeLabel = Selenide.$x("//span[text()='Type' and contains(@class, '*')]");

    public SelenideElement firstNameLabel = Selenide.$x("//span[text()='first name' and contains(@class, '*')]");

    public SelenideElement lastNameLabel = Selenide.$x("//span[text()='last name' and contains(@class, '*')]");

    public SelenideElement addressLabel = Selenide.$x("//span[text()='address' and contains(@class, '*')]");

    public SelenideElement timezoneLabel = Selenide.$x("//span[text()='time zone' and contains(@class, '*')]");

    public SelenideElement websiteLabel = Selenide.$x("//span[text()='website' and contains(@class, '*')]");

    public ElementsCollection listOfTaxpayerID = Selenide.$$x("//tr[contains(@data-testid, 'taxpayer-representative-table-row')]/td/div/div//a[@class='underline']");

    public SelenideElement editTaxpayerButton = Selenide.$x("//button[@data-testid='edit-block-tax-payer-details']");

    public SelenideElement timezoneEditDropdown = Selenide.$x("//span[text()='timezone']/../following-sibling::div");

    public SelenideElement timezoneValue = Selenide.$x("(//span[text()='timezone']/../following::div/span)[1]");

    public SelenideElement selectPhone = Selenide.$x("//div[@data-testid='phone-0-type']//div[@role='button']//div[@data-testid='icon-wrapper']");

    public SelenideElement editTimeZone = Selenide.$x("//span[text()='timezone']/../following::div/div/div");

    public SelenideElement editCancelButton = Selenide.$x("//button[@data-testid='cancel-button-tax-payer-details-details']");

    public SelenideElement editSaveButton = Selenide.$x("//button[@data-testid='save-button-tax-payer-details-details']");

    public SelenideElement headerOfTaxpayerDetails = Selenide.$x("//span[@title='Taxpayer']");

    public ElementsCollection headerOfTaxpayerCount = Selenide.$$x("//span[@title='Taxpayer']");

    public SelenideElement backToTaxpayerList = Selenide.$x("//button/p[contains(text(),'List Of Taxpayer')]");

    public ElementsCollection taxpayerTableRowCount = Selenide.$$x("//div[@data-testid='table-base-taxpayer-representative-table']//tbody/tr/td[2]");

}
