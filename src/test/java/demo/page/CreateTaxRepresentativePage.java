package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class CreateTaxRepresentativePage {

    public SelenideElement searchField = Selenide.$x("//*[@placeholder='Search by Name or ID']");

    public SelenideElement teamTab = Selenide.$x("//*[text()='team']");

    public SelenideElement searchedProject = Selenide.$x("//*[@class='underline'])[2]");

    public SelenideElement addTaxpayerRepresentativebutton = Selenide.$x("//*[text()='Add Taxpayer Representative']");

    public ElementsCollection listOfRoles = Selenide.$$x("//ul[@data-testid='select-options-list']/li");

    public SelenideElement typeDropDown = Selenide.$x("//*[@id='create-task-form']/article/div/div/div[1]/div[1]/div[2]/div/div/p/span");

    public SelenideElement timeZoneDropDown = Selenide.$x("//*[@id='create-taxpayer-representative-form']/article/div/div/div[2]/div[1]/div[2]/div/div/p");

    public SelenideElement firstName = Selenide.$x("//*[@name='firstName']");

    public SelenideElement phoneType = Selenide.$x("//*[@id='create-taxpayer-representative-form']/article/div/div/div[2]/div[2]/div[2]/div/div/div[1]/div");

    public SelenideElement number = Selenide.$x("//*[@name='phones.0.number']");

    public SelenideElement lastName = Selenide.$x("//*[@name='lastName']");

    public SelenideElement address1 = Selenide.$x("//*[@name='address1']");

    public SelenideElement city = Selenide.$x("//*[@name='city']");

    public SelenideElement state = Selenide.$x("//*[@id='create-taxpayer-representative-form']/article/div/div/div[1]/div[7]/div[2]/div/div/p");

    public SelenideElement primaryEmail = Selenide.$x("//*[@name='primaryEmail']");

    public SelenideElement zip = Selenide.$x("//*[@name='zip']");

    public SelenideElement createButton = Selenide.$x("//*[@type='submit']");

    public SelenideElement website = Selenide.$x("//*[@data-testid='contact-website-input']");

    public SelenideElement recommendedCheckbox = Selenide.$x("(//*[@type='radio'])[2]");

    public SelenideElement continueButton = Selenide.$x("//*[text()='continue']");

    public SelenideElement taxpayerRepresentativeId = Selenide.$x("(//*[contains(@class,'text-inherit font-normal whitespace-break-spaces break-words')])[1]");

    public SelenideElement taxPayerLabel = Selenide.$x("//span[text()='Taxpayer' and contains(@class, '*')]");

    public SelenideElement taxpayerDropdown = Selenide.$x("//span[text()='Taxpayer']/../following-sibling::div");

    public ElementsCollection listOfTaxpayerRepresentativeID = Selenide.$$x("(//tr[contains(@data-testid, 'taxpayer-representative-table-row')]/td/div/div//a[@class='underline'])[1]");

    public SelenideElement taxPayerLabelName = Selenide.$x("//span[text()='taxPayer']");

    public SelenideElement editTaxpayerRepresentativeButton = Selenide.$x("//button[@data-testid='edit-block-tax-payer-representative-details']");

    public SelenideElement editRepresentativeCancelButton = Selenide.$x("//button[@data-testid='cancel-button-tax-payer-representative-details-details']");

    public SelenideElement editRepresentativeSaveButton = Selenide.$x("//button[@data-testid='save-button-tax-payer-representative-details-details']");

    public SelenideElement headerOfTaxpayerRepresentativeDetails = Selenide.$x("//span[@title='Taxpayer Representative']");

    public SelenideElement timeZoneTaxpayerRepresentativeDropDown = Selenide.$x("//form[@id='tax-payer-representative-details']//span[text()='timezone']/../following::div/div/div");

    public SelenideElement taxpayerRepresentativeTimezoneValue = Selenide.$x("(//article[@data-testid='tax-payer-representative-details']//span[text()='timezone']/../following::div/span)[1]");
}
