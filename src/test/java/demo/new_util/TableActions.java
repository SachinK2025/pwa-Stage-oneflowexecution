package demo.new_util;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import demo.new_helper.SelenideElementActions;
import org.junit.jupiter.api.Assertions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class TableActions {
    static SelenideElementActions actions = new SelenideElementActions();


    public static void ascendingOrder(ElementsCollection list) {
        List<String> originalList = new ArrayList<>();
        List<Object> parsedList = new ArrayList<>();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH);

        for (SelenideElement eachElement : list) {
            String text = eachElement.getText().trim();

            if (!text.isEmpty()) {  // ✅ Remove empty strings before processing
                originalList.add(text);

                if (text.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {  // Date format MM/DD/YYYY
                    parsedList.add(LocalDate.parse(text, dateFormatter));
                } else if (text.matches("-?\\d+(\\.\\d+)?")) {  // Numeric values (integer or decimal)
                    parsedList.add(Double.parseDouble(text));
                } else {  // Treat as a string
                    parsedList.add(text.toLowerCase());
                }
            }
        }

        List<Object> sortedList = new ArrayList<>(parsedList);
        sortedList.sort((o1, o2) -> {
            if (o1 instanceof LocalDate && o2 instanceof LocalDate) {
                return ((LocalDate) o1).compareTo((LocalDate) o2);
            } else if (o1 instanceof Double && o2 instanceof Double) {
                return Double.compare((Double) o1, (Double) o2);
            } else {
                return o1.toString().compareTo(o2.toString());
            }
        });

        // ✅ Print detailed debugging info
        System.out.println("Original List (Filtered): " + originalList);
        System.out.println("Parsed List: " + parsedList);
        System.out.println("Sorted List: " + sortedList);

        // ✅ Improved error messages
        Assertions.assertEquals(parsedList, sortedList,
                "Sorting mismatch! Expected sorted list but found: " + sortedList);
        Assertions.assertFalse(sortedList.isEmpty(),
                "The sorted list should not be empty!");
    }

    public static void descendingOrder(ElementsCollection list) {
        List<String> originalList = new ArrayList<>();
        List<Object> parsedList = new ArrayList<>();
        Map<Object, String> originalCaseMap = new HashMap<>(); // Preserve original case

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH);

        for (SelenideElement eachElement : list) {
            String text = eachElement.getText().trim();

            if (!text.isEmpty()) { // ✅ Remove empty strings before processing
                originalList.add(text);

                Object parsedValue;
                if (text.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {  // Date format MM/DD/YYYY
                    parsedValue = LocalDate.parse(text, dateFormatter);
                } else if (text.matches("-?\\d+(\\.\\d+)?")) {  // Numeric values (integer or decimal)
                    parsedValue = Double.parseDouble(text);
                } else {  // String values (normalized for sorting)
                    parsedValue = text.toLowerCase().replace("-", " "); // Normalize hyphen for sorting
                }

                parsedList.add(parsedValue);
                originalCaseMap.put(parsedValue, text); // Store original text
            }
        }

        // Sort in descending order
        List<Object> sortedList = new ArrayList<>(parsedList);
        sortedList.sort((o1, o2) -> {
            if (o1 instanceof LocalDate && o2 instanceof LocalDate) {
                return ((LocalDate) o2).compareTo((LocalDate) o1);  // Descending order for dates
            } else if (o1 instanceof Double && o2 instanceof Double) {
                return Double.compare((Double) o2, (Double) o1);  // Descending order for numbers
            } else {
                return o2.toString().compareTo(o1.toString());  // Descending order for strings
            }
        });

        // Convert back to original case
        List<String> sortedOriginalCaseList = sortedList.stream()
                .map(obj -> originalCaseMap.getOrDefault(obj, obj.toString()))
                .collect(Collectors.toList());

        // ✅ Print detailed debugging info
        System.out.println("Original List (Filtered): " + originalList);
        System.out.println("Parsed List: " + parsedList);
        System.out.println("Sorted List (Descending): " + sortedOriginalCaseList);

        // ✅ Improved error messages
        Assertions.assertEquals(sortedOriginalCaseList, originalList,
                "Sorting failed! Expected descending order but found: " + sortedOriginalCaseList);
        Assertions.assertFalse(sortedOriginalCaseList.isEmpty(),
                "The sorted list should not be empty!");
    }

    public static void ascendingOrderNew(ElementsCollection list) {
        List<Integer> sorted = new ArrayList<>();
        List<Integer> notSorted = new ArrayList<>();

        for (SelenideElement eachElement : list) {
            String text = eachElement.getText().toLowerCase();
            // Извлекаем числовую часть строки и преобразуем её в Integer
            int number = Integer.parseInt(text.replaceAll("[^\\d]", ""));
            sorted.add(number);
            notSorted.add(number);
        }

        System.out.println("not sorted  " + notSorted);
        Collections.sort(sorted);
        System.out.println("sorted      " + sorted);

        Assertions.assertEquals(notSorted, sorted);
        Assertions.assertFalse(sorted.isEmpty());
    }

    public static void descendingOrderNew(ElementsCollection list) {
        List<Integer> sorted = new ArrayList<>();
        List<Integer> notSorted = new ArrayList<>();

        for (SelenideElement eachElement : list) {
            String text = eachElement.getText().toLowerCase();
            // Извлекаем числовую часть строки и преобразуем её в Integer
            int number = Integer.parseInt(text.replaceAll("[^\\d]", ""));
            sorted.add(number);
            notSorted.add(number);
        }

        Collections.sort(sorted);
        Collections.reverse(sorted);

        System.out.println("sorted      " + sorted);
        System.out.println("not sorted  " + notSorted);

        Assertions.assertEquals(notSorted, sorted);
        Assertions.assertFalse(sorted.isEmpty());
    }
    public static void sortNew(String order, Integer int1) {
        ElementsCollection list = Selenide.$$x("//td[@class='relative truncate border-b-[1px] border-border py-[6px] text-xs pl-2 pr-3'][" + int1 + "]");
        switch (order) {
            case "ascending" -> ascendingOrderNew(list);
            case "descending" -> descendingOrderNew(list);
        }
    }















    public static void sort(String order, Integer int1) {
        ElementsCollection list = Selenide.$$x(
                "//td[@class='relative truncate border-b-[1px] border-border py-[6px] text-xs pl-2 pr-3'][" + int1 + "]" +
                        "| //td[" + int1 + "]");
        switch (order) {
            case "ascending" -> ascendingOrder(list);
            case "descending" -> descendingOrder(list);
        }
    }

    public static void sortInDetails(String order, Integer int1, Integer table) {
        ElementsCollection list = Selenide.$$x("(//tbody[@class='relative'])[" + table + "]/tr/td[" + int1 + "]");
        switch (order) {
            case "ascending" -> ascendingOrder(list);
            case "descending" -> descendingOrder(list);
        }
    }

    public static void tableHeader(Map<String, String> expectedHeaders, String rowTestId) {
        // Retrieve all table header elements for the given row
        ElementsCollection headers
                = Selenide.$$x("//tr[contains(@data-testid,'" + rowTestId + "')]/th");
        // Iterate over the expected headers
        expectedHeaders.forEach((key, expectedValue) -> {
            if (expectedValue != null) {
                try {
                    // Parse the index from the map key
                    int index = Integer.parseInt(key);

                    // Validate index is within bounds
                    if (index < 0 || index >= headers.size()) {
                        throw new IndexOutOfBoundsException(
                                "Index " + index + " is out of bounds for headers of size " + headers.size()
                        );
                    }

                    // Get the actual header text and perform the assertion
                    String actualHeader = headers.get(index).getText();
                    System.out.println("Header at index " + index + ": " + actualHeader);
                    Assertions.assertEquals(expectedValue, actualHeader,
                            "Mismatch at header index " + index + ": Expected '" + expectedValue + "', but got '" + actualHeader + "'");
                } catch (NumberFormatException e) {
                    System.err.println("Invalid key format, expected an integer but got: " + key);
                }
            }
        });
    }


    public static void tableHeaderClickToSort(Integer int1, String str) {
        Selenide.sleep(500);
        ElementsCollection listOfElements = Selenide.$$x("//tr[@data-testid='" + str + "']/th");
        actions.click(listOfElements.get(int1));
    }

    public static void ascendingOrderList(ElementsCollection list) {
        List<String> originalList = new ArrayList<>();
        for (SelenideElement eachElement : list) {
            originalList.add(eachElement.getText());
        }

        System.out.println("Original List: " + originalList);

        // Create a copy and sort it in ascending order (Case-Insensitive)
        List<String> sortedList = new ArrayList<>(originalList);
        sortedList.sort(String.CASE_INSENSITIVE_ORDER);  // Case-insensitive sorting

        System.out.println("Expected Sorted List (Ascending Order, Case-Insensitive): " + sortedList);

        // Validate if the original list is already in ascending order (case-insensitive)
        if (originalList.equals(sortedList)) {
            System.out.println("✅ The list is correctly sorted in ascending order (case-insensitive).");
        } else {
            System.out.println("❌ The list is NOT sorted in ascending order.");
        }

        // Assert to fail the test only if the list is not sorted correctly
        Assertions.assertEquals(sortedList, originalList, "The list is not sorted in ascending order (case-insensitive)!");
    }

    public static void descendingOrderList(ElementsCollection list) {
        List<String> originalList = new ArrayList<>();
        for (SelenideElement eachElement : list) {
            originalList.add(eachElement.getText());
        }

        System.out.println("Original List: " + originalList);

        // Create a copy and sort it in descending order (Case-Insensitive)
        List<String> sortedList = new ArrayList<>(originalList);
        sortedList.sort(String.CASE_INSENSITIVE_ORDER.reversed());

        System.out.println("Expected Sorted List (Descending Order, Case-Insensitive): " + sortedList);

        // Validate if the original list is already in descending order (case-insensitive)
        if (originalList.equals(sortedList)) {
            System.out.println("✅ The list is correctly sorted in descending order (case-insensitive).");
        } else {
            System.out.println("❌ The list is NOT sorted in descending order.");
        }

        // Assert to fail the test if it's not sorted
        Assertions.assertEquals(sortedList, originalList, "The list is not sorted in descending order (case-insensitive)!");
    }
/// sdf
//public static void verifyTableHeaders(Map<String, String> expectedHeaders, String tableTestId) {
//    ElementsCollection headers = Selenide.$$x("//div[@data-testid='" + tableTestId + "']//th");
//
//    for (Map.Entry<String, String> entry : expectedHeaders.entrySet()) {
//        int index = Integer.parseInt(entry.getKey());
//
//        // Ensure the header exists
//        if (index >= headers.size()) {
//            throw new AssertionError("Index " + index + " is out of bounds for actual headers size " + headers.size());
//        }
//
//        String actualText = headers.get(index).getText().trim();
//        String expectedText = entry.getValue().trim();
//
//        Assertions.assertEquals(expectedText, actualText,
//                "Mismatch at index " + index + ": Expected '" + expectedText + "', but got '" + actualText + "'");
//    }
//}


}

