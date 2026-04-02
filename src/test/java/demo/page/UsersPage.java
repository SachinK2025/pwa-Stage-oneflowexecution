package demo.page;


import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class UsersPage {

    public SelenideElement usersTitle = Selenide.$x("//div[@class='mt-3 flex w-full flex-row items-center gap-2']/h1");
    public ElementsCollection listOfNames = Selenide.$$x("//div[contains(@data-testid, 'fullName')]");
    public SelenideElement apprenticeexportFileButton = Selenide.$x("//div[contains(., 'apprentice')]/following::button[@data-testid='export-data-button'][1]");
    public SelenideElement apprenticecsvFormatButton = Selenide.$x("//div[contains(., 'apprentice')]/following::button[@data-testid='export-in-csv-button'][1]");
    public SelenideElement apprenticexlsxFormatButton = Selenide.$x("//div[contains(., 'apprentice')]/following::button[@data-testid='export-in-xlsx-button'][1]");

    public SelenideElement emailColumn = Selenide.$x("(//tr[@data-testid='users-table-header']/th/div)[1]");
    public SelenideElement nameColumn = Selenide.$x("//div[text()='Name']");
    public SelenideElement roleColumn = Selenide.$x("(//tr[@data-testid='users-table-header']/th/div)[5]");
    public SelenideElement lastLoginColumn = Selenide.$x("//div[text()='last login']");
    public SelenideElement userStatusColumn = Selenide.$x("(//tr[@data-testid='users-table-header']/th/div)[7]");
    public SelenideElement refProspStatusColumn = Selenide.$x("//div[text()='status']/../../../parent::th");


    public ElementsCollection listOfEmails = Selenide.$$x("//div[starts-with(@data-testid, 'cell-content-') and contains(@data-testid, '@')]");
    public ElementsCollection listOfRows = Selenide.$$x("//tr[@role='button']");
    public ElementsCollection listOfLastLoginTime = Selenide.$$x("//div[contains(@data-testid, 'lastLoginDateTimeUtc')]");


    public SelenideElement sortingEmail = Selenide.$x("//div[text()='email']");


    public SelenideElement taxBeaconButton = Selenide.$x("//a[@class='flex w-56 shrink-0 items-center px-4']");
    public SelenideElement lastLoginSortButton = Selenide.$x("//div[text()='last login']");


    public SelenideElement paginationButtonOne = Selenide.$x("//nav[contains(@class, 'isolate')]//button[text()='1']");
    public SelenideElement paginationButtonTwo = Selenide.$x("//nav[contains(@class, 'isolate')]//button[text()='2']");
    public SelenideElement pageSizeInput = Selenide.$x("//input[@data-testid='roles-table-page-size-input']");
    public SelenideElement pageSizeChangeBtn = Selenide.$x("//button[@data-testid='roles-table-change-button']");
    public SelenideElement quickSearch = Selenide.$x("//input[@placeholder='Search by Email or Name']");
    public SelenideElement quickSearchAssignUser = Selenide.$x("//h2[text()='assign user']/../..//input");


    public SelenideElement exportFileButton = Selenide.$x("//button[@data-testid='export-data-button']");
    public SelenideElement csvFormatButton = Selenide.$x("//button[@data-testid='export-in-csv-button']");
    public SelenideElement xlsxFormatButton = Selenide.$x("//button[@data-testid='export-in-xlsx-button']");


    public SelenideElement addFilterButton = Selenide.$x("//*[contains(text(),'add filter')]");


    public SelenideElement filterDropDownOfAddFilter = Selenide.$x("//label[text()='filter']/../div/div");
    public SelenideElement emailDropDownOfAddFilter = Selenide.$x("//*[contains(text(),'Email')]");
    public SelenideElement nameDropDownOfAddFilter = Selenide.$x("//li[@title='Name']");
    public SelenideElement roleDropDownOfAddFilter = Selenide.$x("//li[@title='Role']");
    public SelenideElement statusDropDownOfAddFilter = Selenide.$x("//*[contains(text(),'Status')]");
    public SelenideElement creationDateDropdownAddFilter = Selenide.$x("//li[@title='Creation Date']");
    public SelenideElement teamDropdownAddFilter = Selenide.$x("//*[contains(text(),'Team')]");
    public SelenideElement creationDateDropdownAddFilterOnTeams = Selenide.$x("//*[contains(text(),'Creation date')]");
    public SelenideElement tenantNameDropdownAddFilter = Selenide.$x("//*[contains(text(),'Tenant name')]");
    public SelenideElement operatorDropDownOfAddFilter = Selenide.$x("//label[text()='operator']/following::div/div");

    public SelenideElement filterValues = Selenide.$x("//label[text()='value']/following-sibling::div");

    public ElementsCollection listOfDropdownAddFilter = Selenide.$$x("//li[@role='button']");
    public SelenideElement jobTitleDropdownAddFilter = Selenide.$x("//*[contains(text(),'Job Title')]");
    public SelenideElement valueInputBoxOfAddFilter = Selenide.$x("(//input[@data-testid='input-filter-value'])");
    public SelenideElement filterNameInputBox = Selenide.$x("(//input[@data-testid='input-filterName'])");



    public SelenideElement headerOfAddFilterPage = Selenide.$x("//*[contains(text(),'filter parameters')]");
    public SelenideElement filterLabelOfAddFilter = Selenide.$x("//label[contains(text(),'filter')]");
    public SelenideElement operatorsLabelOfAddFilter = Selenide.$x("//label[contains(text(),'operator')]");
    public SelenideElement valueLabelOfAddFilter = Selenide.$x("//label[contains(text(),'value')]"); //label[text()='value']/following::div/div
    public SelenideElement applyButtonOfAddFilter = Selenide.$x("//button[@type='submit']");
    public SelenideElement applyButtonOfAddFilterTwo = Selenide.$x("(//button[@type='submit'])[2]");
    public SelenideElement cancelButtonOfAddFilter = Selenide.$x("(//button[contains(text(),'cancel')])[1]");
    public SelenideElement startsWithOperator = Selenide.$x("//*[contains(text(),'Starts With')]");
    public SelenideElement equalsOperator = Selenide.$x("(//*[contains(text(),'Equals')])[1]");
    public SelenideElement addFilterEnable = Selenide.$x("(//button[@data-testid='save-filter-button'])[1]");
    public SelenideElement filterValue = Selenide.$x("(//div[@class='relative'])[4]");
    public SelenideElement addFilterEnableSecond = Selenide.$x("(//p[@class='truncate'])[3]");
    public SelenideElement addFilterCrossButton = Selenide.$x("//span[contains(@data-testid, 'remove') and contains(@data-testid, 'filter-icon')]");


    public SelenideElement saveFilterButton = Selenide.$x("//button[@data-testid='save-filter-button']");
    public SelenideElement saveFilterSaveButton = Selenide.$x("//button[@data-testid='confirm-save-filter-button']");
    public SelenideElement saveFilterCancelButton = Selenide.$x("//button[@data-testid='cancel-save-filter-button']");
    public SelenideElement saveFilterHeader = Selenide.$x("(//*[contains(text(),'save filter')])[2]");
    public SelenideElement saveFilterRequiredFiled = Selenide.$x("(//*[contains(text(),'Required field')])");
    public SelenideElement saveFilterMaxLength = Selenide.$x("//p[@role='alert']");
    public SelenideElement saveFilterFilterNameInputBox = Selenide.$x("//input[@name='filterName']");
    public SelenideElement saveFilterFilterNameLabel = Selenide.$x("//div[@data-testid='save-table-filter-modal-header']/..//span[contains(@class, '*')]");
    public SelenideElement saveFilterSavedValue = Selenide.$x("//button[@data-testid='saved-filters-trigger-button']");




    public SelenideElement findFilterByName(String filterName){
        return Selenide.$x("//label[contains(@for, '"+ filterName +"')]");
    }

    public SelenideElement findFilterDeleteBtnByName(String filterName){
        return Selenide.$x("//label[contains(@for, '"+ filterName +"')]/following::button");
    }


    public SelenideElement activeFilterRadioButton = Selenide.$x("//label[@for='tableFilter-Active users']");
    public SelenideElement noFilterRadioButton = Selenide.$x("//label[@for='tableFilter-no filters']");
    public SelenideElement newSavedRadioButton = Selenide.$x("//label[@for='tableFilter-cucumber']");


    public ElementsCollection deleteSavedButton = Selenide.$$x("(//div[@class='flex flex-row justify-between'])/button");
    public SelenideElement applyButtonSavedFilter = Selenide.$x("//button[@data-testid='apply-saved-filter-button']");
    public SelenideElement cancelButtonSavedFilter = Selenide.$x("//button[@data-testid='cancel-button']");


    public ElementsCollection listOfStatus = Selenide.$$x("//tr[@role='button']/td[7]");

    public SelenideElement alertLabelOfSavedFilter = Selenide.$x("(//div[@data-testid='delete-table-filter-modal-content']/article/main/p)[1]");
    public SelenideElement alertDeleteButtonOfSavedFilter = Selenide.$x("(//button[@data-testid='confirm-delete-filter-button'])[1]");
    public SelenideElement alertCancelButtonOfSavedFilter = Selenide.$x("(//button[@data-testid='cancel-delete-filter-button'])[1]");
    public SelenideElement defaultSavedFilter = Selenide.$x("//button[@title='Status: equals Active']");

    public SelenideElement headerOfSavedFilterDelete = Selenide.$x("(//*[contains(text(),'saved filters')])");


    public SelenideElement valueDropdown = Selenide.$x("(//*[contains(text(),'value')])/following::div[1]");
    public SelenideElement valueDropDown = Selenide.$x("(//div[@data-testid='select-wrapper'])[3]");


    public SelenideElement defaultFilterFilterValue = Selenide.$x("(//*[contains(text(),'Status')])[1]");
    public SelenideElement defaultFilterOperatorValue = Selenide.$x("(//*[contains(text(),'Equals')])");
    public SelenideElement defaultFilterValueValue = Selenide.$x("(//*[contains(text(),'Active')])[3]");




    public static void ascendingOrderRR(ElementsCollection list) {
        Selenide.sleep(500);
        List<String> originalList = list.stream()
                .map(SelenideElement::getText)
                .toList();

        List<String> ascSortedListOfNames = originalList.stream()
                .sorted()
                .toList();
        System.out.println("Original list: " + originalList + "\n" + "Asc sorted list: " + ascSortedListOfNames);
        Assertions.assertEquals(originalList, ascSortedListOfNames);
    }
    public static void descendingOrderRR(ElementsCollection list) {
        Selenide.sleep(500);
        List<String> originalList = list.stream()
                .map(SelenideElement::getText)
                .toList();

        List<String> descSortedListOfNames = originalList.stream()
                .sorted(Collections.reverseOrder())
                .toList();
        System.out.println("Original list: " + originalList + "\n" + "Desc sorted list: " + descSortedListOfNames);
        Assertions.assertEquals(originalList, descSortedListOfNames);
    }




    public static void ascendingOrderUU(ElementsCollection list) {
        Selenide.sleep(500);
        List<Integer> originalList = list.stream()
                .map(element -> Integer.parseInt(element.getText().trim())) // Преобразуем текст в числа
                .toList();
        System.out.println("Original List (Ascending): " + originalList);
        List<Integer> ascSortedListOfUsers = originalList.stream()
                .sorted()
                .toList();
        System.out.println("Original list: " + originalList + "\n" + "Asc sorted list: " + ascSortedListOfUsers);
        Assertions.assertEquals(originalList, ascSortedListOfUsers);
    }
    public static void descendingOrderUU(ElementsCollection list) {
        Selenide.sleep(500);
        List<Integer> originalList = list.stream()
                .map(element -> Integer.parseInt(element.getText().trim())) // Преобразуем текст в числа
                .toList();
        System.out.println("Original List (Descending): " + originalList);
        List<Integer> descSortedListOfUsers = originalList.stream()
                .sorted(Collections.reverseOrder())
                .toList();
        System.out.println("Original list: " + originalList + "\n" + "Desc sorted list: " + descSortedListOfUsers);
        Assertions.assertEquals(originalList, descSortedListOfUsers);
    }

    public static List<String> ascendingOrder(ElementsCollection list) {
        List<String> originalList = list.stream().map(SelenideElement::getText).collect(Collectors.toList());
        System.out.println("Original List: " + originalList);

        // Call the getStrings method to handle parsing, sorting, and comparison
        return getStrings(originalList);
    }

    static List<String> getStrings(List<String> originalList) {
        List<Object> parsedList = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH);

        // Parse values into appropriate types (Numbers, Dates, Strings)
        for (String text : originalList) {
            text = text.trim();

            if (text.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {  // Date format MM/DD/YYYY
                parsedList.add(LocalDate.parse(text, dateFormatter));
            } else if (text.matches("-?\\d+")) {  // Integer values (e.g., 5, -10)
                parsedList.add(Integer.parseInt(text));
            } else if (text.matches("-?\\d+\\.\\d+")) {  // Decimal values (e.g., 5.5, -3.14)
                parsedList.add(Double.parseDouble(text));
            } else {  // Treat as a string (case-insensitive)
                parsedList.add(text.toLowerCase());
            }
        }

        // Sort in ascending order
        List<Object> sortedList = new ArrayList<>(parsedList);
        sortedList.sort((o1, o2) -> {
            if (o1 instanceof LocalDate && o2 instanceof LocalDate) {
                return ((LocalDate) o1).compareTo((LocalDate) o2);  // Date ascending
            } else if (o1 instanceof Integer && o2 instanceof Integer) {
                return Integer.compare((Integer) o1, (Integer) o2);  // Integer ascending
            } else if (o1 instanceof Double && o2 instanceof Double) {
                return Double.compare((Double) o1, (Double) o2);  // Decimal ascending
            } else if (o1 instanceof Integer && o2 instanceof Double) {
                return Double.compare((Integer) o1, (Double) o2);  // Integer before Decimal
            } else if (o1 instanceof Double && o2 instanceof Integer) {
                return Double.compare((Double) o1, (Integer) o2);  // Integer before Decimal
            } else {
                return o1.toString().compareTo(o2.toString());  // String ascending
            }
        });

        // Convert sorted objects back to string representation
        List<String> sortedStringList = sortedList.stream().map(Object::toString).collect(Collectors.toList());

        System.out.println("Sorted List (Ascending): " + sortedStringList);

        // Check if original list was already sorted (case-insensitive comparison)
        List<String> originalLowerCaseList = originalList.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toList());
        List<String> sortedLowerCaseList = sortedStringList.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toList());

        if (originalLowerCaseList.equals(sortedLowerCaseList)) {
            System.err.println("✅ The list is correctly sorted in ascending order.");
        } else {
            System.out.println("❌ The list is NOT sorted in ascending order.");
        }

        // Assertions with case-insensitive comparison
        Assertions.assertEquals(sortedLowerCaseList, originalLowerCaseList, "The list is not sorted in ascending order!");
        Assertions.assertFalse(sortedStringList.isEmpty(), "The list should not be empty.");
        Assertions.assertFalse(originalList.isEmpty(), "The original list should not be empty.");

        return sortedStringList;
    }

    public static List<String> descendingOrder(ElementsCollection list) {
        List<String> originalList = list.stream().map(SelenideElement::getText).collect(Collectors.toList());
        System.out.println("Original List: " + originalList);

        // Parse values into appropriate types (Numbers, Dates, Strings)
        List<Object> parsedList = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH);

        for (String text : originalList) {
            text = text.trim();

            if (text.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {  // Date format MM/DD/YYYY
                parsedList.add(LocalDate.parse(text, dateFormatter));
            } else if (text.matches("-?\\d+")) {  // Integer values
                parsedList.add(Integer.parseInt(text));
            } else if (text.matches("-?\\d+\\.\\d+")) {  // Decimal values
                parsedList.add(Double.parseDouble(text));
            } else {  // Keep strings as they are (don't lowercase)
                parsedList.add(text);
            }
        }

        // Sort in descending order, preserving original case for strings
        parsedList.sort((o1, o2) -> {
            if (o1 instanceof LocalDate && o2 instanceof LocalDate) {
                return ((LocalDate) o2).compareTo((LocalDate) o1);  // Date descending
            } else if (o1 instanceof Integer && o2 instanceof Integer) {
                return Integer.compare((Integer) o2, (Integer) o1);  // Integer descending
            } else if (o1 instanceof Double && o2 instanceof Double) {
                return Double.compare((Double) o2, (Double) o1);  // Decimal descending
            } else if (o1 instanceof Integer && o2 instanceof Double) {
                return Double.compare((Double) o2, (Integer) o1);  // Decimal before Integer
            } else if (o1 instanceof Double && o2 instanceof Integer) {
                return Double.compare((Double) o1, (Integer) o2);  // Decimal before Integer
            } else {
                return o2.toString().compareToIgnoreCase(o1.toString());  // String descending (preserving case)
            }
        });

        // Convert back to String list
        List<String> sortedList = parsedList.stream()
                .map(Object::toString)
                .collect(Collectors.toList());

        System.out.println("Sorted List (Descending, Preserving Case): " + sortedList);

        return sortedList;
    }

    static List<String> getStrings(List<String> originalList, List<String> sortedList) {
        if (originalList.equals(sortedList)) {
            System.err.println("✅ The list is correctly sorted in descending order.");
            System.err.println("Original List: " + originalList);
            System.err.println("Sorted List:   " + sortedList);
        } else {
            System.out.println("❌ The list is NOT sorted in descending order.");
        }

        Assertions.assertEquals(sortedList, originalList, "The list is not sorted in descending order!");
        return sortedList;
    }
}
