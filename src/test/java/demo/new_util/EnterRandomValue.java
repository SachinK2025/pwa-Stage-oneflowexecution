package demo.new_util;

import com.codeborne.selenide.SelenideElement;
import net.datafaker.Faker;

public class EnterRandomValue {
    public EnterRandomValue() {
        // Constructor for initializing EnterRandomValue class
    }

    public void enterValue(SelenideElement element, String value, Faker faker) {
        if (value.isEmpty()) {
            element.setValue(faker.name().fullName());
        } else {
            element.clear();
            element.setValue(value);
        }
    }
}
