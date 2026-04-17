@FullRegressions @listOfFailedApprenticeRatio

Feature: Dashboard Failed Apprentice Ratio Verification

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
    When User Click On Failed Apprentice Ratio Section


  Scenario: Verify the header title of the Failed Apprentice Ratio table
    And User pause for 1000
    Then Verify column header "project-failedapprenticeRatio-table-header"
      | column | value                        |
      | 0      | Date                         |
      | 1      | Facility                     |
      | 2      | Workgroup                    |
      | 3      | Apprentice Program           |
      | 4      | Required Ratio               |
      | 5      | Apprentice Count             |
      | 6      | Journeyman Count             |
      | 7      | Apprentice Ratio             |
      | 8      | Apprentice Hours             |
      | 9      | Journeyman Hours             |
      | 10     | Apprentice Ratio Hours       |
      | 11     | Unqualified Apprentice Hours |
     # | 12     | Short Payment                |
  #currently after new changes Shortpayment removed

  Scenario: Dates in the Failed Apprentice Ratio table are sorted in ascending and descending order
    When Click 0 table header to sort element "project-failedapprenticeRatio-table-header"
    When User pause for 1000
    Then Verify 1 column "ascending" sort
    When Click 0 table header to sort element "project-failedapprenticeRatio-table-header"
    When User pause for 1000
    Then Verify 1 column "descending" sort

  Scenario: Failed Apprentice Ratio export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page


  Scenario: Failed Apprentice Ratio export XLSL file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Failed Apprentice Ratio CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  Scenario: Failed Apprentice Ratio filter pop verification T
    Then Admin is able see "add filter" button
    When Admin clicks on Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label

  Scenario:  Failed Apprentice Ratio Add filter dropdown
    When Admin clicks on Add filter button
    And Click filter dropdown
    Then Admin should able to see filter options
      | column | value              |
      | 0      | Apprentice Program |
      | 1      | Date               |
      | 2      | Facility           |
      | 3      | Work Group         |


  Scenario: Failed Apprentice Ratio Add filter and operators
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Facility" on add filter
    And Click operator dropdown
    Then Admin should able to see operators options
      | column | value      |
      | 0      | Equals     |
      | 1      | Not Equals |

  Scenario: Failed Apprentice Ratio Add filter, operators and value
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Facility" on add filter
    And Click operator dropdown
    And Select "Equals" on add filter
    And Click value dropdown
    Then Admin should able to see value options
      | column | value                    |
      | 0      | Quanta Microgrid Project |

  #@Testings
  #@Tested
  Scenario: Verify data displayed in Failed Apprentice Ratio table
    And User pause for 1000
    Then User should see the following Failed Apprentice Ratio data
      | Date       | Facility                 | Workgroup  | Apprentice Program            | Required Ratio | Apprentice Count | Journeyman Count | Apprentice Ratio | Apprentice Hours | Journeyman Hours | Apprentice Ratio Hours | Unqualified Apprentice Hours | Short Payment |
      | 08/23/2025 | Quanta Microgrid Project | BRICKLAYER | Bricklayer Apprentice program | 1:4            | 1                | 3                | 1:3              | 8                | 24               | 1:3                    | 8                            | $ 335.52      |
      | 08/24/2025 | Quanta Microgrid Project | BRICKLAYER | Bricklayer Apprentice program | 1:4            | 1                | 2                | 1:2              | 8                | 16               | 1:2                    | 8                            | $ 671.04      |

  #@Tests
  Scenario: Verify count and short pay value in Failed Apprentice Ratio section
    And User pause for 1000
    Then User should see 2 rows in the table
    And The short pay value should match the total from the table

  Scenario: Enter no matching value in the failed apprentice ratio search box
    When Admin enters value on search "Carpenters" on entities page
    Then Admin is able to see the error message No Items To Display

  #@Testings
  Scenario: Search values in the failed apprentice ratio field using the facility name.
    When Admin enters value on search "Quanta Microgrid Project" on entities page
    Then Admin is able to see the "Quanta Microgrid Project" filtered list with search value