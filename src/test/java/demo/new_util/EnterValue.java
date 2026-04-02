package demo.new_util;


import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class EnterValue {
    public EnterValue() {
        // Constructor for initializing EnterValue class
    }

    public void enterNumber(SelenideElement element, String value) {
        Selenide.executeJavaScript("arguments[0].value='" + value + "';", element);
        System.out.println("Value entered is: " + element.getAttribute("value"));
    }
}