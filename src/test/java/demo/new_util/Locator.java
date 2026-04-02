package demo.new_util;


import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;


public class Locator {
    public static SelenideElement locator(String par) {
        return Selenide.$x("//span[contains(text(), '" + par + "')]");
    }
    public static SelenideElement locatorOfButtons(String par) {
        return Selenide.$x("//p[contains(text(), '" + par + "')]");
    }
    public static SelenideElement locators(String par) {
        return Selenide.$x("//span[text()='"+ par +"' and contains(@class, '*')] ");
    }
    public static SelenideElement locatorOflable(String par) {
        return Selenide.$x("//span[contains(text(), '" + par + "')]");
    }
    public static SelenideElement wageDetailslocator(String par) {
        return Selenide.$x("//article[@data-testid='wages-details']//span[contains(text(), '" + par + "')]");
    }
}
