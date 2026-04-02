package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;


public class AccountsPage {

    SelenideElementActions actions = new SelenideElementActions();

    //    input boxes labels
    public SelenideElement accountsPageHeader = Selenide.$x("//h1[contains(text(),'accounts')]");

    public ElementsCollection listOfHeaderOfTable = Selenide.$$x("//tr[@data-testid='accounts-table-header']/th/div");

    public SelenideElement accountNameHeaderOfTable = Selenide.$x("//div[contains(text(), 'Account ID')]");

    public SelenideElement accountTypeHeaderOfTable = Selenide.$x("//div[contains(text(), 'account name')]");

    public ElementsCollection listOfAccountName = Selenide.$$x("//tbody/tr/td[2]");

    public ElementsCollection listOfAccountType = Selenide.$$x("//tbody/tr/td[2]");

    public SelenideElement accountNameDropdownAddFilter = Selenide.$x("//li[@title='Account name']");

    public SelenideElement accountTypeDropdownAddFilter = Selenide.$x("//li[@title='Account type']");

    public SelenideElement cityDropdownAddFilter = Selenide.$x("//li[@title='City']");

    public SelenideElement stateDropdownAddFilter = Selenide.$x("//li[@title='State']");

    public ElementsCollection listOfAccountNameLink = Selenide.$$x("//div[contains(@data-testid, 'table')]/div/a");
    
    public SelenideElement AccountNameLink = Selenide.$x("//div[contains(@data-testid, 'table')]/div/a");

    public SelenideElement accountNameLabel = Selenide.$x("//span[contains(text(),'account name')]");

    public SelenideElement editIcon = Selenide.$x("//button[@data-testid='edit-block-account-details']");

    public SelenideElement cancelButton = Selenide.$x("//button[@data-testid='cancel-button-account-details-details']");

    public SelenideElement saveButton = Selenide.$x("//button[@data-testid='save-button-account-details-details']");

    public SelenideElement accountNameInputBox = Selenide.$x("//input[@data-testid='account-name-input']");

    public SelenideElement countryDropdown = Selenide.$x("(//span[text()='country']/../following::div/div/div)[1]//div[@data-testid='icon-wrapper']");
    public SelenideElement countryValue = Selenide.$x("//span[text()='country']/../following-sibling::div");

    public SelenideElement counryValueInReadMode = Selenide.$x("(//span[text()='country']/../following::div)[1]");

    public SelenideElement usCountry = Selenide.$x("//li[@title='United States']");

    public SelenideElement internationalCountry = Selenide.$x("//li[@title='International']");

    public SelenideElement addressInputBox = Selenide.$x("//textarea[@data-testid='address-input']");

    public SelenideElement websiteInputBox = Selenide.$x("//input[@data-testid='account-website-input']");

    public SelenideElement linkedInInputBox = Selenide.$x("//input[@data-testid='account-linkedInUrl-input']");

    public SelenideElement accountNameValue = Selenide.$x("//span[text()='account name']/../following-sibling::div/span");

    public SelenideElement websiteValue = Selenide.$x("//span[text()='website']/../following-sibling::div//a");

    public SelenideElement addressValue = Selenide.$x("//span[text()='address 1']/../following::div/span");

    public SelenideElement internationalAddressValue = Selenide.$x("(//span[text()='address']/../following::div/span)[1]");

    public SelenideElement countryEditValue = Selenide.$x("(//span[text()='country']/../following::div)[1]");

    public SelenideElement dbaValue = Selenide.$x("//span[text()='DBA']/../following::div/span");

    public SelenideElement editYesButton = Selenide.$x("//button[@data-testid='submit-button']");

    public SelenideElement editNoButton = Selenide.$x("//button[@data-testid='cancel-button']");

    public ElementsCollection emptyRequiredField = Selenide.$$x("//p[@role='alert']");

    public SelenideElement alert = Selenide.$x("//p[@role='alert']");

    public SelenideElement addPhoneButton = Selenide.$x("//button[@data-testid='add-phone']");

    public SelenideElement firstPhoneInputBoxValue = Selenide.$x("((//*[contains(text(),'phone')])/following::div/div)[1]");

    public SelenideElement secondPhoneInputBoxValue = Selenide.$x("((//*[contains(text(),'phone 2')])/following::div/div)[1]");

    public SelenideElement thirdPhoneInputBoxValue = Selenide.$x("((//*[contains(text(),'phone 3')])/following::div/div)[1]");

    public SelenideElement phoneNumberValue(String type) {
        return Selenide.$x("//p[contains(text(), '"+ type +"')]");
    }
    public SelenideElement firstPhoneValue = Selenide.$x("((//*[contains(text(),'phone ')])/following::div/div/p)[1]");

    public SelenideElement secondPhoneValue = Selenide.$x("((//*[contains(text(),'phone ')])/following::div/div/p)[2]");

    public SelenideElement thirdPhoneValue = Selenide.$x("((//*[contains(text(),'phone ')])/following::div/div/p)[3]");

    public SelenideElement addExtensionButton = Selenide.$x("//button[@data-testid='add-phone-1-extension-button']");

    public SelenideElement extensionInputBox = Selenide.$x("//input[@data-testid='phone-1-extension']");

    public SelenideElement clientProspect = Selenide.$x("(//td[2]/div/div/div/ul/li/span[contains(text(),'Client prospect')])");

    public SelenideElement addAccountTypeButton = Selenide.$x("//button[@data-testid='add-account-type-button']");

    public SelenideElement clientAccountButton = Selenide.$x("//button[@data-testid='add-account-type-button']/following::div/ul/button");

    public SelenideElement referralProspectButton = Selenide.$x("//button[@data-testid='add-account-type-button']/following::div/ul/button");

    public SelenideElement createButtonOnClientProspect = Selenide.$x("//button[@data-testid='save-button']");

    public SelenideElement cancelButtonOnClientProspect = Selenide.$x("//button[@data-testid='cancel-button']");

    public SelenideElement clientProspectValue = Selenide.$x("(//li[@role='button'])[1]");
    
    public SelenideElement quickSearchInputBox = Selenide.$x("//input[@id='table-search']");


    //this is a dynamic method to select type of phone
    public SelenideElement selectPhone(String dropdown) {
        switch (dropdown) {
            case "Mobile", "Fax", "Office":
                SelenideElement element = phoneDropdown(dropdown);
                actions.click(element);
                return element;
            default:
                System.out.println("No such phone type: " + dropdown);
                return null;
        }
    }
    public SelenideElement phoneDropdown(String dropdown) {
        return Selenide.$x("//li[@title='"+ dropdown +"']");
    } //Mobile
      //Office
      //Fax

    //it is a dynamic web element to have one method to input values
    public SelenideElement phoneWebElement(String index) {
        return Selenide.$x("//input[@data-testid='phone-"+index+"-number']");
    }

    //it is a dynamic web element to have one method to click phone type
    public SelenideElement phoneTypeWebElement(String index) {
        return Selenide.$x("//div[@data-testid='phone-"+index+"-type']/div/div");
    }

}