@FullRegression @listOfMissingWorkClassification

Feature: list of Missing work classification

  Background: login
    Given user is on the login page of Tax Beacon system
    And Click on login button
    And Click on Tax beacon login button
    And Enter correct username
    And Enter correct password
    And Click on submit button
    And Click on yes button
    Given Click on account management button
    When enable the feature
    When User refresh page
    When Expend "Account Management" on side bar button
    When Click on "Accounts" on side bar button
    When Admin enters value on search "One Flow Execution" on entities page
    When User pause for 1000
    When Select on client account
    When Click on "Projects" button nav bar on client accounts
    Given Admin enters project value on search "P0000318" on projects page
    And Click on the searched project
    When Admin clicks on Wage Document submenu option
    And User pause for 1000
    When User clicks on Wd number
    When Click on missing work classification
    And User pause for 1000


  Scenario: Missing Work Clasification table header verification
    Then Verify column header "project-wagesData-table-header"
      | column | value               |
      | 0      | Wage Code           |
      | 1      | Workgroup           |
      | 2      | Work Classification |
      | 3      | Facility            |
      | 4      | Wage                |
      | 5      | Fringe              |
    Then The "workGroup" column value should be "-"
    Then The "workClassification" column value should be "-"
    Then The "wage" column value should be "-"
    Then The "fringe" column value should be "-"


  Scenario: Work classification wage code sort
    When Click 0 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 1 column "ascending" sort
    When Click 0 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 1 column "descending" sort


  Scenario: Enter no matching value
    When Admin enters value on search "Abc" on entities page
    Then Admin is able to see the error message No Items To Display


  Scenario: Work Classification export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page


  Scenario: Work Classification export file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Work Classification CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded


  Scenario: Verify missing work classification Wage code details
    When Admin clicks on Wage Code
    Then Admin is able to see missing work classification wage details


  Scenario: Verify Missing Work Classification count matches table rows
    Then the Missing Work Classification count should match the number of rows in "workgroup" column


