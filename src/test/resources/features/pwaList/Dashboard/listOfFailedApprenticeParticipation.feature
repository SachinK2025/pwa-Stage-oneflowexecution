@FullRegressions @listOfFailedApprenticeParticipation

Feature: Dashboard Failed Apprentice Participation Verification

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
    Given Admin enters project value on search "P0000317" on projects page
    And Click on the searched project
    When Admin clicks on Dashboard submenu option
    And User pause for 1000
    When User Click On failed apprentice participation Section

  Scenario: Verify When user click on failed apprentice participation, the user should able to view the data in the form of table
    And User pause for 1000
    Then User should see the Failed Apprentice Participation table

  Scenario: Verify the header title of the underpaid days table
    And User pause for 1000
    Then Verify column header "project-failed-apprentice-table-header"
      | column | value                  |
      | 0      | Contractor Name        |
      | 1      | Non-Apprentice Workers |
      | 2      | Apprentice             |
      | 3      | Total Labor Hours      |
      | 4      | Penalty                |

  Scenario: Failed Apprentice Participation export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page

  Scenario: Failed Apprentice Participation export XLSL file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Failed Apprentice Participation CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded


  Scenario: Validate contractor data and penalty calculation
    When User pause for 1000
    Then User verify the table contains the following data:
      | Contractor Name             | Non-Apprentice Workers | Apprentice | Total Labor Hours |
      | A1 Building Solutions, Inc. | 5                      | 0          | 200               |
    And User verify the penalty calculation is correct with rate 50


  Scenario: Validate contractor data and penalty calculation matches with table data
    When User pause for 1000
    Then Contractor count should be "1"
    And Penalty value should match penalty in table

  Scenario: Enter no matching value in the failed apprentice search box
    When Admin enters value on search "B1 Building Solutions, Inc." on entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the failed apprentice participation using the facility name.
    When Admin enters value on search "A1 Building Solutions, Inc." on entities page
    Then Admin is able to see the "A1 Building Solutions, Inc." filtered list with search value