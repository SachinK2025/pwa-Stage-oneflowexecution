package demo.page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class SubcontractorPage {

    public SelenideElement addSubContractorsButton = Selenide.$x("//*[text()='Add Sub contractor']");

    public SelenideElement contractorNameDropdown = Selenide.$x("//span[contains(text(),'Contractor Name')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement headerOfSubContractorDetails = Selenide.$x("//span[@title='subcontractor']");

    public SelenideElement subContractorNameLabel = Selenide.$x("//span[text()='subcontractor Name' and contains(@class, '*')]");

    public SelenideElement phoneLabel = Selenide.$x("//span[text()='phone ' and contains(@class, '*')]");

    public SelenideElement subContractorNameField = Selenide.$x("//*[@data-testid='contractor-name-input']");

    public SelenideElement addAliasButton = Selenide.$x("//button[@data-testid='add-items']/p");

    public SelenideElement phoneType = Selenide.$x("//*[@data-testid='phone-0-type']");

    public SelenideElement numberField = Selenide.$x("//*[@data-testid='phone-0-number']");

}
