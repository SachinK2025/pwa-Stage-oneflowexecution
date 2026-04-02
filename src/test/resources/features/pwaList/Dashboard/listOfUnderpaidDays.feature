@FullRegressions @listOfUnderpaidDays

Feature: Dashboard underpaid days Verification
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
    Given Admin enters project value on search "P0000315" on projects page
    And Click on the searched project
    When Admin clicks on Dashboard submenu option
    And User pause for 1000
    When User Click On Underpaid days Section


  Scenario: Verify the header title of the underpaid days table
    And User pause for 1000
    Then Verify column header "project-underpaid-table-header"
      | column | value                  |
      | 0      | Weekending Date        |
      | 1      | Contractor Name        |
      | 2      | Employee Name          |
      | 3      | Job Title              |
      | 4      | Work Classification    |
      | 5      | Prevailing Wage Rate   |
      | 6      | Wage Paid              |
      | 7      | Prevailing Fringe Rate |
      | 8      | Fringe Paid            |
      | 9      | Total Wage             |
      | 10     | Total Wage Paid        |
      | 11     | Short Pay              |
      | 12     | Resolve By             |
      | 13     | Penalty                |

  Scenario: Weekending date sort
    When Click 0 table header to sort element "project-underpaid-table-header"
    When User pause for 1000
    Then Verify 1 column "ascending" sort
    When Click 0 table header to sort element "project-underpaid-table-header"
    When User pause for 1000
    Then Verify 1 column "descending" sort

  Scenario: Underpaid days export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page


  Scenario: Underpaid days export XLSL file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Underpaid days CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  Scenario: Underpaid days filter pop verification T
    Then Admin is able see "add filter" button
    When Admin clicks on Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label

  Scenario:  Underpaid days Add filter dropdown
    When Admin clicks on Add filter button
    And Click filter dropdown
    Then Admin should able to see filter options
      | column | value              |
      | 0      | Contractor Name    |
      | 1      | Employee Name      |
      | 2      | Job Title          |
      | 3      | WorkClassification |


  Scenario: Underpaid days Add filter and operators
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Job Title" on add filter
    And Click operator dropdown
    Then Admin should able to see operators options
      | column | value      |
      | 0      | Equals     |
      | 1      | Not Equals |

  Scenario: Underpaid days Add filter, operators and value
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Job Title" on add filter
    And Click operator dropdown
    And Select "Equals" on add filter
    And Click value dropdown
    Then Admin should able to see value options
      | column | value      |
      | 0      | Apprentice |
      | 1      | Journeyman |


  Scenario: Verify all employee data in the underpaid days table
    And User pause for 1000
    Then User should see the following employee data
      | Weekending Date | Contractor Name             | Employee Name  | Job Title  | Work Classification |
      | 08/26/2025      | A1 Building Solutions, Inc. | Daniel Bachand | Apprentice | BRICKLAYER          |
      | 08/26/2025      | A1 Building Solutions, Inc. | Emily Johnson  | Journeyman | BRICKLAYER          |
      | 08/26/2025      | A1 Building Solutions, Inc. | John Smith     | Journeyman | BRICKLAYER          |


  Scenario: Verify all underpaid wage data
    And User pause for 1000
    Then User should see the following wage data
      | Prevailing Wage Rate | Wage Paid | Prevailing Fringe Rate | Fringe Paid | Resolve By | Penalty   |
      | $17.08               | $15.00    | $5.00                  | $10.00      | 10/31/2025 | $5,000.00 |
      | $56.94               | $50.28    | $26.28                 | $40.28      | 10/31/2025 | $5,000.00 |
      | $56.94               | $37.28    | $26.28                 | $26.28      | 10/31/2025 | $5,000.00 |


  Scenario: Verify Short Pay, Penalty, and Incurred totals on dashboard
    And User pause for 1000
    When User calculates total Short Pay and Penalty from the table
    Then User verifies the totals match the values in the Underpaid Days section


  Scenario: Enter no matching value in the Underpaid days search box
    When Admin enters value on search "Carpenters" on entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the failed apprentice ratio field using the facility name.
    When Admin enters value on search "A1 Building Solutions, Inc." on entities page
    Then Admin is able to see the "A1 Building Solutions, Inc." filtered list with search value