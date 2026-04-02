@FullRegressions @listofContractorCompliance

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


  Scenario: Verify the header title of the Contractor Compliance table
    And User pause for 1000
    Then Verify column header "contractor-compliance-table-header"
      | column | value                  |
      | 0      | Contractor Name        |
      | 1      | Missed Payrolls        |
      | 2      | Underpaid Days         |
      | 3      | Projected              |
      | 4      | Incurred               |
      | 5      | Non-Apprentice Workers |
      | 6      | No Of Apprentice       |
      | 7      | Participation Penalty  |
      | 8      | Unqualified App Hours  |
      | 9      | Short Payment          |
      | 10     | Labor Hours            |
      | 11     | Qualified App Hours    |
      | 12     | Labor Hour %           |


  Scenario: Contractor Name in the Contractor Compliance table are sorted in ascending and descending order
    When Click 0 table header to sort element "contractor-compliance-table-header"
    When User pause for 1000
    Then Verify 1 column "ascending" sort
    When Click 0 table header to sort element "contractor-compliance-table-header"
    When User pause for 1000
    Then Verify 1 column "descending" sort

  Scenario: Contractor Compliance export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page

  Scenario: Contractor Compliance export XLSL file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Contractor Compliance CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  Scenario: Enter no matching value in the contractor search box
    When Admin enters value on search "B1 Building Solutions, Inc." on entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the contractor field using the facility name.
    When Admin enters value on search "A1 Building Solutions, Inc." on entities page
    Then Admin is able to see the "A1 Building Solutions, Inc." filtered list with search value


  Scenario: Verify contractor name in Contractor compliance list data
    When User pause for 1000
    Then contractor name should be "A1 Building Solutions, Inc."


  Scenario: Verify contractor metrics between dashboard and contractor table
    When User pause for 1000
    Then following contractor metrics should match between dashboard and table:
#      | Field                  |
      | Missed Payrolls        |
      | Underpaid Days         |
      | Projected              |
      | Incurred               |
      | Non-Apprentice Workers |
      | No Of Apprentice       |
      | Participation Penalty  |
      | Unqualified App Hours  |
      | Short Payment          |
      | Labor Hours            |
      | Qualified App Hours    |
#      | Labor Hour Ratio       |


  Scenario: Verify Compliance underpaid table details should match with dashboard data
    When User pause for 1000
    #When user opens the underpaid days side panel
    Then all columns should match between dashboard and side panel

  Scenario: Compliance Underpaid side panle filter pop verification T
    When user opens the underpaid days side panel
    When User pause for 1000
    Then Admin is able see "add filter" button
    When Admin clicks on team member Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label


  Scenario:  Compliance Underpaid side panle Add filter dropdown
    When user opens the underpaid days side panel
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    Then Admin should able to see filter options
      | column | value              |
      | 0      | Employee Name      |
      | 1      | Job Title          |
      | 2      | WorkClassification |


  Scenario: Compliance Underpaid side panle Add filter and operators
    When user opens the underpaid days side panel
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    And Select "Job Title" on add filter
    And click operator
    Then Admin should able to see operators options
      | column | value      |
      | 0      | Equals     |
      | 1      | Not Equals |


  Scenario: Compliance Underpaid side panle Add filter, operators and value
    When user opens the underpaid days side panel
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    And Select "Job Title" on add filter
    And click operator
    And Select "Equals" on add filter
    And click value
    Then Admin should able to see value options
      | column | value      |
      | 0      | Apprentice |
      | 1      | Journeyman |

  Scenario: Enter no matching value in the Compliance Underpaid side panle search box
    When user opens the underpaid days side panel
    When User pause for 1000
    When Admin enters value on search "Test" on side panel entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the Compliance Underpaid side panle using the name.
    When user opens the underpaid days side panel
    When User pause for 1000
    When Admin enters value on search "Daniel Bachand" on side panel entities page
    Then Admin is able to see the "Daniel Bachand" filtered list with search value


  Scenario: Compliance Underpaid side panle export
    When user opens the underpaid days side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    Then Verify "CSV Format" csv file button on the side panel page
    Then Verify "XLSX Format" xlsx file button on the side panel page


  Scenario: Compliance Underpaid side panle export XLSL file downloaded
    When user opens the underpaid days side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    And Click on XLSX format side panel button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded


  Scenario: Compliance Underpaid side panle CSV file downloaded
    When user opens the underpaid days side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    And Click on CSV format side panel button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  #Missed payroll Data Test cases
  Scenario: Verify Compliance missed payroll side panel data
    When User pause for 1000
    Then the compliance missed payroll contact information should match the team contact information in the dashboard


  Scenario: Compliance missed payroll side panle export
    When user opens the missed payroll side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    Then Verify "CSV Format" csv file button on the side panel page
    Then Verify "XLSX Format" xlsx file button on the side panel page


  Scenario: Compliance missed payroll side panle export XLSL file downloaded
    When user opens the missed payroll side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    And Click on XLSX format side panel button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded


  Scenario: Compliance missed payroll side panle CSV file downloaded
    When user opens the missed payroll side panel
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button of Compliance Underpaid side panle
    And Click on CSV format side panel button
    When User pause for 1000
    Then Verify "CSV" file is downloaded


  Scenario: Verify the header title of the Contractor Compliance table
    When user opens the missed payroll side panel
    And User pause for 1000
    Then Verify column header "payroll-table-header"
      | column | value           |
      | 0      | Weekending Date |

  Scenario: Verify weekending dates
    And User pause for 1000
    Then the Compliance Week Ending Date should match the Dashboard Week Ending Date