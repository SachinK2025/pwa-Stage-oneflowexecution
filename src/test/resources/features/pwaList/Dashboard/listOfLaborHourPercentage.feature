@FullRegressions @listOfLaborHourPercentage

Feature: Dashboard Labor Hours Percentage Verification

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
    When User Click On Labor Hour Percentage Section

  #@Testings

  Scenario: Verify the header title of the Labor Hour Percentage table
    When User is on the Labor Hour Percentage table section
    And User pause for 1000
    Then Verify column header "project-apprentice-table-header"
      | column | value                            |
      | 0      | Contractor Name                  |
      | 1      | Labor Hours                      |
      | 2      | Apprentice Labor Hours           |
      | 3      | Qualified Apprentice Labor Hours |
      | 4      | Labor Hours Percentage           |
      | 5      | Short Hours/Extra Hours          |

  Scenario: Contractor Name in the Labor Hour Percentage table are sorted in ascending and descending order
    When Click 0 table header to sort element "project-apprentice-table-header"
    When User pause for 1000
    Then Verify 1 column "ascending" sort
    When Click 0 table header to sort element "project-apprentice-table-header"
    When User pause for 1000
    Then Verify 1 column "descending" sort

  Scenario: Labor Hour Percentage export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page


  Scenario: Labor Hour Percentage export XLSL file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Labor Hour Percentage CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded


  Scenario: Verify data displayed in Contractor Labor Hour Percentage table
    And User pause for 1000
    Then User should see the following Contractor Labor Hour Percentage data
      | Contractor Name             | Labour Hours | Apprentice Labor Hours | Qualified Apprentice Labor Hours | Labor Hours Percentage | Short Hours/Extra Hours |
      | A1 Building Solutions, Inc. | 200          | 40                     | 24                               | 12.00 %                | 6                       |


    Scenario: Enter no matching value in the labour hours percentage search box
    When Admin enters value on search "B1 Building Solutions, Inc." on entities page
    Then Admin is able to see the error message No Items To Display


  Scenario: Search values in the labour hours percentage field using the facility name.
    When Admin enters value on search "A1 Building Solutions, Inc." on entities page
    Then Admin is able to see the "A1 Building Solutions, Inc." filtered list with search value

  #@Tests
  Scenario: Verify data displayed in Qualified Facilities Labor Hour Percentage table
    And User pause for 1000
    When User Click on qualified facility tab
    Then User should see the following Qualified Facilities Labor Hour Percentage data
      | Facility                 | Labour Hours | Apprentice Labor Hours | Qualified Apprentice Labor Hours | Labor Hours Percentage | Short Hours/Extra Hours | Penalty  |
      | Quanta Microgrid Project | 200          | 40                     | 24                               | 12.00 %                | 6                       | $ 300.00 |


  Scenario: Enter no matching value in the qualified facilities labour hours percentage search box
    When User Click on qualified facility tab
    When Admin enters value on search "A1 Building Solutions, Inc." on entities page
    Then Admin is able to see the error message No Items To Display


  Scenario: Search values in the qualified facilities labour hours percentage field using the facility name.
    When User Click on qualified facility tab
    When Admin enters value on search "Quanta Microgrid Project" on entities page
    Then Admin is able to see the "Quanta Microgrid Project" filtered list with search value

  Scenario: Verify the header title of the Qualified Facilities Labor Hour Percentage table
    And User pause for 1000
    When User Click on qualified facility tab
    When User pause for 1000
    Then Verify column header "project-apprentice-table-header"
      | column | value                            |
      | 0      | Facility                         |
      | 1      | Labor Hours                      |
      | 2      | Apprentice Labor Hours           |
      | 3      | Qualified Apprentice Labor Hours |
      | 4      | Labor Hours Percentage           |
      | 5      | Short Hours/Extra Hours          |
      | 6      | Penalty                          |

  Scenario: Facility in the Labor Hour Percentage table are sorted in ascending and descending order
    When User Click on qualified facility tab
    When User pause for 1000
    When Click 0 table header to sort element "project-apprentice-table-header"
    When User pause for 1000
    Then Verify 1 column "ascending" sort
    When Click 0 table header to sort element "project-apprentice-table-header"
    When User pause for 1000
    Then Verify 1 column "descending" sort

  Scenario: Qualified Facilities Labor Hour Percentage export
    When User Click on qualified facility tab
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page


  Scenario: Qualified Facilities Labor Hour Percentage export XLSL file downloaded
    When User Click on qualified facility tab
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Qualified Facilities Labor Hour Percentage CSV file downloaded
    When User Click on qualified facility tab
    When User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  Scenario: Verify all Labor Hour Percentage card values match with table values
    When User on the Labor Hour Percentage dashboard
    Then User verify the following values match between card and table
      | Labor Hour % |
      | Short Hours  |
      | Penalty      |