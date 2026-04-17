@FullRegressions @listOfContractors #@OnlyThis
Feature: list of Contractor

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
    Given Admin enters project value on search "P0000330" on projects page
    And Click on the searched project
    Given Admin clicks on contractors submenu option
    And User pause for 1000


  Scenario: Contractors table header verification
    Then Verify column header "contractor-table-header"
      | column | value         |
      | 1      | Name          |
      | 2      | Contractor ID |
      | 3      | Taxpayer      |
      | 4      | Address       |
      | 5      | Contract Date |
      | 6      | Start Date    |
      | 7      | End Date      |
      | 8      | Contact       |
      | 9      | Status        |


  Scenario: projects filter pop verification T
    Then Admin is able see "add filter" button
    When Admin clicks on Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label

  Scenario:  Contractor Add filter dropdown
    When Admin clicks on Add filter button
    And Click filter dropdown
    Then Admin should able to see filter options
      | column | value           |
      | 0      | Contractor Name |
      | 1      | Date            |
      | 2      | Status          |

  #@Testings
  Scenario: Contractor Add filter and operators
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Contractor Name" on add filter
    And click operator
    #And Click operator dropdown
    Then Admin should able to see operators options
      | column | value      |
      | 0      | Equals     |
      | 1      | Not Equals |

  #@Testings
  #@Tests
  Scenario: Contractor Add filter, operators and value
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Contractor Name" on add filter
    And click operator
    #And Click operator dropdown
    And Select "Equals" on add filter
    And click value
    #And Click value dropdown
    Then Admin should able to see value options
      | column | value          |
      | 0      | SubContractor  |
      | 1      | SubContractor1 |
      | 2      | test2          |

  Scenario: Enter no matching value in the contractor search box
    When Admin enters value on search "B1 Building Solutions, Inc." on entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the contractor using the facility name.
    When Admin enters value on search "Test2" on entities page
    Then Admin is able to see the "Test2" filtered list with search value

  Scenario: Contractor export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page

  Scenario: Contractor export XLSL file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Contractor CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  Scenario: Verify full view
    When User pause for 1000
    When User Click on full view
    Then Then Verify that the contractor section is fully visible

  Scenario: User can collapse contractor table rows
    When User clicks on "Collapse All" button
    Then Only L0 level rows should be visible

  Scenario: User can collapse and expand contractor table rows
    When User clicks on "Expand All" button
    Then All levels should be visible

