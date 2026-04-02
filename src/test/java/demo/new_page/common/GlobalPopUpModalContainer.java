package demo.new_page.common;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
public class GlobalPopUpModalContainer {

    public SelenideElement popUpModalContainerHeader(String popUpModalContainerName) {
        return Selenide.$x(String.format(
                "//div[@data-testid='%s']//h4", popUpModalContainerName)
        );
    }

    public SelenideElement popUpModalContainerSubmitButton(String popUpModalContainerName) {
        return Selenide.$x(String.format(
                "//div[@data-testid='%s']//button[@data-testid='submit-button']", popUpModalContainerName)
        );
    }
    
    public ElementsCollection allDropdownValuesRandom = Selenide.$$x("//ul[@data-testid='select-options-list']//li");

}
