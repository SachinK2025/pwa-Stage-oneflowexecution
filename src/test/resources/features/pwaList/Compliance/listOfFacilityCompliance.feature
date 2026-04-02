@FullRegressions @listofFacilityCompliance
Feature: Contractor Compliance list Verification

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
    #When Admin clicks on Dashboard submenu option
    And User pause for 1000
    When User Click On Compliance Section
    And User pause for 1000
    When User Click On Compliance facility tab Section


  Scenario: Verify the header title of the facility Compliance table
    And User pause for 1000
    Then Verify column header "facility-compliance-table-header"
      | column | value                   |
      | 0      | Facility                |
      | 1      | Labour Hour %           |
      | 2      | Labour Hour Penalty     |
      | 3      | Apprentice Ratio (Days) |
      | 4      | # Journeyman            |
      | 5      | # Apprentice            |

  Scenario: Facility Compliance export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page

  Scenario: Facility Compliance export XLSL file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Facility Compliance CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  Scenario: Enter no matching value in the facility search box
    When Admin enters value on search "B1 Building Solutions, Inc." on entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the facility field using the facility name.
    When Admin enters value on search "Quanta Microgrid Project" on entities page
    Then Admin is able to see the "Quanta Microgrid Project" filtered list with search value

  Scenario: Verify facility data between dashboard and facility table
    When User pause for 1000
    Then following facility data should be match with dashboard data
      | Facility                |
      | Labour Hour %           |
      | Labour Hour Penalty     |
      | Apprentice Ratio (Days) |
      | # Journeyman            |
      | # Apprentice            |


  #Labor hours % Test Cases
  @Test
  Scenario: The Compliance Facility Labour Hour table data should match the Labour Hours Percentage data in the Dashboard.
    When User pause for 1000
    Then The Compliance Facility Labour Hour table data should match the Labour Hours Percentage data in the Dashboard


  Scenario: Verify the header title of the facility labor hours Compliance table
    And User pause for 1000
    When User click on labor hour
    Then Verify column header "labor-hours-table-header"
      | column | value                            |
      | 0      | Facility                         |
      | 1      | Labor Hours                      |
      | 2      | Apprentice Labor Hours           |
      | 3      | Qualified Apprentice Labor Hours |
      | 4      | Labor Hours Percentage           |
      | 5      | Short/Extra Hours                |
      | 6      | Penalty                          |


  Scenario: Compliance facility labor hours side panel export
    When User click on labor hour
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    Then Verify "CSV Format" csv file button on the side panel page
    Then Verify "XLSX Format" xlsx file button on the side panel page


  Scenario: Compliance facility labor hours side panel export XLSL file downloaded
    When User click on labor hour
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    And Click on XLSX format side panel button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Compliance facility labor hours side panel CSV file downloaded
    When User click on labor hour
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    And Click on CSV format side panel button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  Scenario: Enter no matching value in the Compliance labor hours side panel search box
    When User click on labor hour
    When User pause for 1000
    When Admin enters value on search "Test" on side panel entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the Compliance labor hours side panel using the name.
    When User click on labor hour
    When User pause for 1000
    When Admin enters value on search "Quanta Microgrid Project" on side panel entities page
    Then Admin is able to see the "Quanta Microgrid Project" filtered list with search value

  # Apprentice ratio(days) Test cases

  Scenario: Compliance Apprentice side panle export
    When User click on apprentice ratio side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    Then Verify "CSV Format" csv file button on the side panel page
    Then Verify "XLSX Format" xlsx file button on the side panel page

  Scenario: Compliance Apprentice ratio side panel export XLSX file downloaded
    When User click on apprentice ratio side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    And Click on XLSX format side panel button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Compliance Apprentice ratio side panel CSV file downloaded
    When User click on apprentice ratio side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    And Click on CSV format side panel button
    When User pause for 1000
    Then Verify "CSV" file is downloaded


  Scenario: Enter no matching value in the Compliance apprentice ratio side panel search box
    When User click on apprentice ratio side panel
    When User pause for 1000
    When Admin enters value on search "Test" on side panel entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the Compliance apprentice ratio side panel using the name.
    When User click on apprentice ratio side panel
    When User pause for 1000
    When Admin enters value on search "Bricklayer" on side panel entities page
    Then Admin is able to see the "BRICKLAYER" filtered list with search value


  Scenario: Compliance apprentice ratio side panel filter pop verification T
    When User click on apprentice ratio side panel
    When User pause for 1000
    Then Admin is able see "add filter" button
    When Admin clicks on team member Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label


  Scenario:  Compliance apprentice ratio side panel Add filter dropdown
    When User click on apprentice ratio side panel
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    Then Admin should able to see filter options
      | column | value              |
      | 0      | Apprentice Program |
      | 1      | Date               |
      | 2      | Work Group         |


  Scenario: Compliance apprentice ratio side panel Add filter and operators
    When User click on apprentice ratio side panel
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    And Select "Work Group" on add filter
    And click operator
    Then Admin should able to see operators options
      | column | value      |
      | 0      | Equals     |
      | 1      | Not Equals |


  Scenario: Compliance apprentice ratio side panel Add filter, operators and value
    When User click on apprentice ratio side panel
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    And Select "Work Group" on add filter
    And click operator
    And Select "Equals" on add filter
    And click value
    When User pause for 1000
    Then Admin should able to see value options
      | column | value      |
      | 0      | BRICKLAYER |


  Scenario: Verify the header title of the Apprentice Ratio table
    When User click on apprentice ratio side panel
    And User pause for 1000
    Then Verify column header "payroll-table-header"
      | column | value                  |
      | 0      | Date                   |
      | 1      | Work Group             |
      | 2      | Apprentice Program     |
      | 3      | Required Ratio         |
      | 4      | # Apprentice           |
      | 5      | # Journeyman           |
      | 6      | Apprentice Ratio       |
      | 7      | Apprentice Hours       |
      | 8      | Journeyman Hours       |
      | 9      | Apprentice Ratio (Hrs) |

  Scenario: Verify Compliance apprentice ratio(Days) table details should match with dashboard data
    When User pause for 1000
    #When User click on apprentice ratio side panel
    Then Apprentice ratio all columns should match with dashboard data
