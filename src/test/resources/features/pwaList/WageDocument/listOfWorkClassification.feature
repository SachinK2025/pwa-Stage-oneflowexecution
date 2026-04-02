@FullRegression @listOfWorkClassification

Feature: List of Missing Work Classification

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


  Scenario: Wage Document table header verification
    Then Verify column header "project-wagesData-table-header"
      | column | value               |
      | 0      | Wage Code           |
      | 1      | Workgroup           |
      | 2      | Work Classification |
      | 3      | Facility            |
      | 4      | Wage                |
      | 5      | Fringe              |


  Scenario: Work classification wage code sort
    When Click 0 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 1 column "ascending" sort
    When Click 0 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 1 column "descending" sort


  Scenario: Work classification Workgroup sort
    When Click 1 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 2 column "ascending" sort
    When Click 1 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 2 column "descending" sort


  Scenario: Work classification Work Classification sort
    When Click 2 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 3 column "ascending" sort
    When Click 2 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 3 column "descending" sort


  Scenario: Search values in the Work Classification field using the Work Classification name.
    When Admin enters value on search "BRICKLAYER" on entities page
    When User pause for 1000
    Then Admin is able to see the "workClassification" filtered list with search value

  #@Testings
  Scenario: Search values in the Work Classification field using the Work Group name.
    When Admin enters value on search "Diver" on entities page
    When User pause for 1000
    Then Admin is able to see the "workGroup" filtered list with search value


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

  #@Testings
  Scenario: Verify Wage details
    When Admin enters value on search "Diver" on entities page
    Then Admin is able to see the "workGroup" filtered list with search value
    When Admin clicks on Wage Code
    Then Admin is able to see the wage details


  Scenario: Verify Wage details workgroup List
    When Admin enters value on search "Diver" on entities page
    When Admin clicks on Wage Code
    When Click 0 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 1 column "ascending" sort
    When Click 0 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 1 column "descending" sort


  Scenario: Verify Wage details work classification List
    When Admin enters value on search "Carpenters" on entities page
    When Admin clicks on Wage Code
    When Click 1 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 2 column "ascending" sort
    When Click 1 table header to sort element "project-wagesData-table-header"
    When User pause for 1000
    Then Verify 2 column "descending" sort


  Scenario: Search values in the Work Classification field using the Work Classification name in Wage details section.
    When Admin enters value on search "Carpenters" on entities page
    When Admin clicks on Wage Code
    When Admin enters "workClassification" on search field
    Then Admin is able to see the "workClassification" filtered list with search value


  Scenario: Search values in the Work Classification field using the workgroup name in Wage details section.
    When Admin enters value on search "Diver" on entities page
    When Admin clicks on Wage Code
    When Admin enters "workGroup" on search field
    Then Admin is able to see the "workGroup" filtered list with search value


  Scenario: Enter no matching value
    When Admin enters value on search "Diver" on entities page
    When Admin clicks on Wage Code
    When Admin enters value on search "Abc" on entities page
    Then Admin is able to see the error message No Items To Display


  Scenario: Wage details Work Classification export
    When Admin enters value on search "Diver" on entities page
    When Admin clicks on Wage Code
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page


  Scenario: Wage details Work Classification export file downloaded
    When Admin enters value on search "Diver" on entities page
    When Admin clicks on Wage Code
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Wage details Work Classification CSV file downloaded
    When Admin enters value on search "Diver" on entities page
    When Admin clicks on Wage Code
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded


  Scenario: Delete confirmation pop up of wage details Work Classification Delete confirmation pop up
    When Admin enters value on search "Carpenters" on entities page
    When Admin clicks on Wage Code
    When User pause for 1000
    When Click on delete work classification
    Then Verify "Delete" confirm button is on work classification page
    Then Verify "Cancel" discard button is on work classification page
    Then The confirmation pop-up about deleting data is shown on work classification page: "You are going to delete this Work classification. Proceed?"


  Scenario: Verify work classification is deleted when click on delete
    When Admin enters value on search "Carpenters" on entities page
    When Admin clicks on Wage Code
    When User pause for 1000
    When Click on delete work classification
    When User pause for 1000
    And Click on delete button on work classification delete
    When User pause for 1000
    Then Verify work classification is deleted


  Scenario: Verify work classification is not deleted when click on cancel
    When Admin enters value on search "Carpenters" on entities page
    When Admin clicks on Wage Code
    When User pause for 1000
    When Click on delete work classification
    When Click on cancel button on work classification delete
    When User pause for 1000
    Then Verify work classification is not deleted

