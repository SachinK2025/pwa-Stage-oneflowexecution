package demo.new_page.common;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class GridElements {

    public ElementsCollection previewButtons
            = Selenide.$$x("//button/img[@alt='OpenPreviewIcon'] | //img[@alt='VisibilityIcon']");

    public ElementsCollection downloadButtons
            = Selenide.$$x("//button/img[@alt='DownloadIcon']");


    public ElementsCollection deleteButtons
            = Selenide.$$x("//button/img[@alt='DeleteIcon']");

    /**
     * Retrieves all elements from a specific column in a grid based on the provided column index.
     *
     * @param columnIndex the index of the column to retrieve elements from
     * @return an ElementsCollection containing all elements in the specified column
     */
    public ElementsCollection getGridRowsByColumnIndex(String tableName, String columnIndex) {
        return Selenide.$$x(String.format("//*[contains(@data-testid, '%s')]//table/tbody/tr/td[%s]", tableName, columnIndex));
    }

    public ElementsCollection getGridColumnNames(String tableName){
        return Selenide.$$x(
                String.format(
                        "(//*[contains(@data-testid, '%s')]//table//thead//th//div/div/div/div)", tableName)
        );
    }

    public SelenideElement sortElement(String tableName, String columnName) {
        return Selenide.$x(
                String.format("//*[contains(@data-testid, '%s')]//div[text() = '%s']/../..//*[local-name()='svg' " +
                        "and @data-testid='icon-table-sort']", tableName, columnName));
    }

}
