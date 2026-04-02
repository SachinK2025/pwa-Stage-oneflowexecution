package demo.new_helper;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.interactions.Actions;


import java.time.Duration;

import static com.codeborne.selenide.Condition.*;

public class SelenideElementActions {

        public SelenideElementActions click(SelenideElement element) {
            Selenide.sleep(1100);
            element.shouldBe(visible, Duration.ofSeconds(20))
                    .shouldBe(interactable)
                    .click();
            Selenide.sleep(1100);
            return this;
        }

        public SelenideElementActions input(SelenideElement element, String text) {
            Selenide.sleep(1100);
            element.shouldBe(visible, Duration.ofSeconds(20))
                    .setValue(text); // setValue заменяет sendKeys, чтобы очистить и ввести текст
            Selenide.sleep(1100);
            return this;
        }

        public SelenideElementActions sendKeyboardActions(SelenideElement element, CharSequence... keysToSend){
            Actions actions = Selenide.actions();
            actions.moveToElement(element).click().sendKeys(keysToSend).perform();
            return this;
        }

        public void sendTextByActions(SelenideElement element, String inputText){
            Actions actions = Selenide.actions();
            actions.sendKeys(element, inputText).perform();
        }

        public SelenideElementActions clickByAction(SelenideElement element){
            Actions actions = Selenide.actions();
            actions.moveToElement(element).click().perform();
            return this;
        }

        public void mouseHover(SelenideElement element){
            element.hover();
        }

        public SelenideElementActions scrollElement(SelenideElement element){
            Selenide.executeJavaScript(
                    "arguments[0].scrollTop = arguments[0].scrollHeight", element
            );
            return this;
        }

    public SelenideElementActions scrollIntoView(SelenideElement targetElement){
        targetElement.scrollIntoView(true); // Scrolls the element into view
        return this;
    }
}
