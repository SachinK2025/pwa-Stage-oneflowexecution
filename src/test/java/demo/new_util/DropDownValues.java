package demo.new_util;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import io.cucumber.datatable.DataTable;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Map;

public class DropDownValues {
    public DropDownValues() {
        // Constructor for initializing DropDownValues class
    }

    public void dropDownAction(DataTable dataTable) {
        ElementsCollection listOfElements = Selenide.$$x("//ul[@data-testid='select-options-list']/li");
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> columns : data) {
            String expectedValue = columns.get("value");
            String actualValue = getListElementText(listOfElements, Integer.parseInt(columns.get("list")));
            Assertions.assertEquals(expectedValue, actualValue);
        }
    }

    private String getListElementText(ElementsCollection list, int index) {
        return list.get(index).getText();
    }
}
