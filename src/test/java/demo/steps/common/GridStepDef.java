package demo.steps.common;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import demo.new_page.common.GridElements;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;


public class GridStepDef {

    private Map<String, List<String>> beforeTableUpdate = new HashMap<>();
    private Map<String, List<String>> afterTableUpdate = new HashMap<>();

    GridElements gridElements = new GridElements();
    SelenideElementActions actions = new SelenideElementActions();

    List<String> storeTableColumnValues = new ArrayList<>();


    @When("Click on grid first row by column index {string} of table {string}")
    public void ClickFirstRowByColumnIndex(String columnIndex, String tableName) {
        actions.clickByAction(gridElements.getGridRowsByColumnIndex(tableName,columnIndex).get(0).shouldBe(
                clickable, Duration.ofSeconds(10)));

    }

    @When("Click a link on column {string} of table {string}")
    public void clickLinkOnGrid(String columnName, String tableName) {
        ElementsCollection columnNames = gridElements.getGridColumnNames(tableName);
        int columnIndex = findColumnIndex(columnNames, columnName);
        SelenideElement firstElementInGrid
                = gridElements.getGridRowsByColumnIndex(tableName, Integer.toString(columnIndex)).get(0);
        actions.clickByAction(firstElementInGrid.$x(".//a").shouldBe(
                visible, Duration.ofSeconds(10))
        );

    }

    @When("Click a {string} on column {string} of table {string}")
    public void clickElementOnGrid(String elementType, String columnName, String tableName) {
        ElementsCollection columnNames = gridElements.getGridColumnNames(tableName);

        int columnIndex = findColumnIndex(columnNames, columnName);
        SelenideElement firstElementInGrid
                = gridElements.getGridRowsByColumnIndex(tableName, Integer.toString(columnIndex)).get(0);

        SelenideElement elementToClick;

        // Determine whether to click a link or text based on elementType
        if ("link".equalsIgnoreCase(elementType)) {
            elementToClick = firstElementInGrid.$x(".//a").shouldBe(visible, Duration.ofSeconds(10));
        } else if ("text".equalsIgnoreCase(elementType)) {
            // Try finding the <span> element first
            if (firstElementInGrid.$x(".//span").exists()) {
                elementToClick = firstElementInGrid.$x(".//span").shouldBe(visible, Duration.ofSeconds(10));
            } else {
                // If <span> is not found, fallback to <div>
                elementToClick = firstElementInGrid.$x(".//div").shouldBe(visible, Duration.ofSeconds(10));
            }

            actions.clickByAction(elementToClick);
            return; // Exit after clicking to avoid unnecessary execution
        } else {
            throw new IllegalArgumentException("Invalid elementType: " + elementType + ". Must be 'link' or 'text'.");
        }

        actions.clickByAction(elementToClick);
    }


    @When("Click sort column {string} of table {string}")
    public void clickSortColumn(String columnName, String tableName) {
        actions.click(gridElements.sortElement(tableName, columnName).shouldBe(
                clickable, Duration.ofSeconds(10)));
    }

    @When("Click on preview icon")
    public void clickOnPreviewIcon() {
        actions.click(gridElements.previewButtons.get(0).shouldBe(
                visible, Duration.ofSeconds(10)));
    }

    @When("Click on delete icon on grid")
    public void clickOnDeleteIcon() {
        actions.click(gridElements.deleteButtons.get(0).shouldBe(
                visible, Duration.ofSeconds(10)));
    }

    @When("Store table {string} values of column {string} into array")
    public void storeValuesIntoArray(String tableName, String columnName){
        storeTableColumnValues = fetchColumnValues(tableName, columnName);
    }

    @When("Store table {string} content as {string}")
    public void storeTableContent(String tableName, String tableAlias) {
        Map<String, List<String>> tableContent = new HashMap<>();

        // Get all column names
        ElementsCollection columnNames = gridElements.getGridColumnNames(tableName);

        // Loop through each column and fetch its values
        for (SelenideElement column : columnNames) {
            String columnName = column.getText();
            List<String> columnValues = fetchColumnValues(tableName, columnName);
            tableContent.put(columnName, columnValues);
        }

        // Store the table content based on the alias
        if (tableAlias.equalsIgnoreCase("before update")) {
            beforeTableUpdate = tableContent;
        } else if (tableAlias.equalsIgnoreCase("after update")) {
            afterTableUpdate = tableContent;
        } else {
            throw new IllegalArgumentException("Invalid table alias: " + tableAlias);
        }

        System.out.println("Stored " + tableAlias + " table content: " + tableContent);
    }

    @Then("Verify that table before update and after update are {string}")
    public void verifyTablesComparison(String condition) {
        if ("equal".equalsIgnoreCase(condition)) {
            Assertions.assertEquals(beforeTableUpdate, afterTableUpdate, "Tables should be equal after the update!");
        } else if ("not equal".equalsIgnoreCase(condition)) {
            Assertions.assertNotEquals(beforeTableUpdate, afterTableUpdate, "Tables should not be equal after the update!");
        } else {
            throw new IllegalArgumentException("Invalid condition: " + condition + ". Use 'equal' or 'not equal'.");
        }
    }

    @Then("Verify that table {string} is sorted by column {string} in {string} order")
    public void verifySorting(String tableName, String columnName, String sortingOrder) {
        // Fetch column data
        List<String> rowValues = fetchColumnValues(tableName, columnName);

        // Parse the column data
        List<Object> parsedList = parseValues(rowValues);

        // Validate the sorting order
        validateSorting(parsedList, sortingOrder);

        System.out.println("Original List: " + rowValues);
        System.out.println("Parsed & Sorted List: " + parsedList);
    }


    @Then("Verify {string} grid column contains:")
    public void verifyGridColumnContains(String tableName, DataTable dataTable) {
        ElementsCollection columnNames = gridElements.getGridColumnNames(tableName);

        // Get the rows of the DataTable as a List<List<String>>
        List<List<String>> tableData = dataTable.asLists(String.class);

        // The first row is the header: ["Column Name", "Value"]
        List<String> headerRow = tableData.get(0);
        if (headerRow.size() < 2 || !"Column Name".equals(headerRow.get(0)) || !"Value".equals(headerRow.get(1))) {
            throw new IllegalArgumentException("DataTable must have 'Column Name' and 'Value' as the first row headers.");
        }

        // Iterate through the rows (skipping the header row)
        for (int i = 1; i < tableData.size(); i++) {
            List<String> row = tableData.get(i);

            if (row.size() < 2) {
                throw new IllegalArgumentException("Each DataTable row must have two columns: 'Column Name' and 'Value'.");
            }

            String expectedColumnName = row.get(0); // First column in the row: "Column Name"
            String expectedColumnValue = row.get(1); // Second column in the row: "Value"

            // Find the index of the column by name
            int columnIndex = findColumnIndex(columnNames, expectedColumnName);

            // If no column is found, skip this entry
            if (columnIndex == -1) {
                System.out.println(String.format("Column '%s' not found in the grid. Skipping verification.", expectedColumnName));
                continue;
            }

            // Fetch the values of the column at the determined index
            ElementsCollection gridRows = gridElements.getGridRowsByColumnIndex(tableName, Integer.toString(columnIndex));
            List<String> rowValues = gridRows.stream().map(SelenideElement::getText).toList();

            // Assert that the expected value is present in the column values
            Assertions.assertTrue(rowValues.contains(expectedColumnValue),
                    String.format("Expected value '%s' not found in column '%s'",
                            expectedColumnValue, expectedColumnName));
        }
    }

    @Then("Verify that table {string} of column {string} is {string}")
    public void verifyTableColumnStatus(String tableName, String columnName, String status) {
        // Fetch column data
        List<String> rowValues = fetchColumnValues(tableName, columnName);

        // Perform the comparison based on the status (either 'updated' or 'remained')
        if ("updated".equals(status)) {
            Assertions.assertNotEquals(storeTableColumnValues, rowValues, "Table column values should be updated.");
        } else if ("remained".equals(status)) {
            Assertions.assertEquals(storeTableColumnValues, rowValues, "Table column values should remain the same.");
        } else {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
    }


    /**
     * Helper method to find the index of a column by its name.
     *
     * @param columnNames ElementsCollection of column headers
     * @param expectedColumnName The name of the column to find
     * @return The 1-based index of the column, or -1 if not found
     */
    private int findColumnIndex(ElementsCollection columnNames, String expectedColumnName) {
        for (int i = 0; i < columnNames.size(); i++) {
            if (columnNames.get(i).getText().equals(expectedColumnName)) {
                return i + 1; // Convert to 1-based index
            }
        }
        return -1; // Return -1 if the column name is not found
    }

    /**
     * Fetches the values of a specific column from a grid.
     *
     * @param tableName  the name of the table to fetch values from
     * @param columnName the name of the column to fetch values from
     * @return a list of strings representing the values in the specified column
     */

    private List<String> fetchColumnValues(String tableName, String columnName) {
        ElementsCollection columnNames = gridElements.getGridColumnNames(tableName);
        int columnIndex = findColumnIndex(columnNames, columnName);
        ElementsCollection gridRows = gridElements.getGridRowsByColumnIndex(tableName, Integer.toString(columnIndex));
        return gridRows.stream().map(SelenideElement::getText).toList();
    }

    /**
     * Parses a list of string values into a list of objects, attempting to convert
     * each value into a date or numeric value if possible, and falling back to a
     * string otherwise.
     *
     * @param rowValues the list of string values to parse
     * @return a list of objects representing the parsed values
     */
    private List<Object> parseValues(List<String> rowValues) {
        List<Object> parsedList = new ArrayList<>();

        // Define possible date formats
        List<DateTimeFormatter> dateFormatters = List.of(
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a z", Locale.ENGLISH),  // Example: 02/18/2025 12:39:57 PM GMT+6
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a", Locale.ENGLISH),    // Example: 02/18/2025 12:39:57 PM
                DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH),               // Example: 02/18/2025
                DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH)     // ISO-8601 format
        );

        for (String value : rowValues) {
            Object parsedValue = parseValue(value, dateFormatters);
            parsedList.add(parsedValue);
            System.out.println("Parsing value: " + value);
            System.out.println("Parsed as: " + parsedValue.getClass() + " -> " + parsedValue);
        }

        return parsedList;
    }

    /**
     * Attempts to parse a string value into a date or numeric value, and falls back to a string if parsing is not possible.
     *
     * @param value the string value to parse
     * @param dateFormatters a list of DateTimeFormatter objects to use for date parsing
     * @return the parsed value as a Date, Number, or String object
     */
    private Object parseValue(String value, List<DateTimeFormatter> dateFormatters) {
        // Normalize the input
        value = value.replace("gmt", "GMT").toUpperCase(); // Ensure "gmt" -> "GMT" and AM/PM is uppercase

        // Try parsing as a date with a time zone
        for (DateTimeFormatter formatter : dateFormatters) {
            try {
                return ZonedDateTime.parse(value, formatter); // Parse as ZonedDateTime
            } catch (Exception ignored) {
                try {
                    return LocalDateTime.parse(value, formatter); // Parse as LocalDateTime
                } catch (Exception ignored2) {
                    try {
                        return LocalDate.parse(value, formatter); // Parse as LocalDate
                    } catch (Exception ignored3) {
                        // Continue trying other formats
                    }
                }
            }
        }

        // Try parsing as a numeric value
        if (value.matches("-?\\d+(\\.\\d+)?")) { // Numeric values (integer or decimal)
            return Double.parseDouble(value);
        }

        // Fallback to string
        return value.toLowerCase();
    }

    /**
     * Validates the sorting order of a list of parsed values.
     *
     * @param parsedList the list of parsed values to validate
     * @param sortingOrder the expected sorting order (either "ascending" or "descending")
     */
    private void validateSorting(List<Object> parsedList, String sortingOrder) {
        // Create a sorted copy of the parsed list
        List<Object> sortedList = new ArrayList<>(parsedList);

        Collections.sort(sortedList, (o1, o2) -> {
            if (o1 instanceof ZonedDateTime && o2 instanceof ZonedDateTime) {
                return ((ZonedDateTime) o1).compareTo((ZonedDateTime) o2); // Compare ZonedDateTime
            } else if (o1 instanceof LocalDateTime && o2 instanceof LocalDateTime) {
                return ((LocalDateTime) o1).compareTo((LocalDateTime) o2); // Compare LocalDateTime
            } else if (o1 instanceof LocalDate && o2 instanceof LocalDate) {
                return ((LocalDate) o1).compareTo((LocalDate) o2); // Compare LocalDate
            } else if (o1 instanceof Double && o2 instanceof Double) {
                return Double.compare((Double) o1, (Double) o2); // Compare Numbers
            } else {
                return o1.toString().compareTo(o2.toString()); // Compare Strings
            }
        });

        // Reverse the list if descending order is specified
        if ("descending".equalsIgnoreCase(sortingOrder)) {
            Collections.reverse(sortedList);
        }

        // Validate the order
        Assertions.assertEquals(sortedList, parsedList, "The list is not sorted in the specified order: " + sortingOrder);
        Assertions.assertFalse(sortedList.isEmpty(), "The sorted list is empty.");
    }

}

