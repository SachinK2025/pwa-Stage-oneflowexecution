@FullRegressions @listOfMissedPayroll
Feature: List of missed Payroll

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
    When User Click On missed payroll Section

  Scenario: Verify When user click on missed payroll, the user should able to view the data in the form of table
    And User pause for 1000
    Then User should see the missed payroll table

  Scenario: Verify the header title of the missed payroll table
    And User pause for 1000
    Then Verify column header "project-missing-table-header"
      | column | value           |
      | 0      | Contractor Name |
      | 1      | Weekending Date |
      | 2      | Payroll Contact |
      | 3      | Phone Number    |
      | 4      | Email           |
      | 5      | Contact         |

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

  Scenario: Enter no matching value in the failed apprentice search box
    When Admin enters value on search "B1 Building Solutions, Inc." on entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the failed apprentice participation using the facility name.
    When Admin enters value on search "A1 Building Solutions, Inc." on entities page
    Then Admin is able to see the "A1 Building Solutions, Inc." filtered list with search value

  Scenario: Missed payroll filter pop verification T
    Then Admin is able see "add filter" button
    When Admin clicks on Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label

  Scenario:  Missed payroll Add filter dropdown
    When Admin clicks on Add filter button
    And Click filter dropdown
    Then Admin should able to see filter options
      | column | value           |
      | 0      | Contractor Name |
      | 1      | Weekending Date |

  Scenario: Missed payroll Add filter and operators
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Contractor Name" on add filter
    And click operator
    #And Click operator dropdown
    Then Admin should able to see operators options
      | column | value      |
      | 0      | Equals     |
      | 1      | Not Equals |


  Scenario: Missed payroll Add filter, operators and value
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Contractor Name" on add filter
    And click operator
    #And Click operator dropdown
    And Select "Equals" on add filter
    And click value
    #And Click value dropdown
    Then Admin should able to see value options
      | column | value                       |
      | 0      | A1 Building Solutions, Inc. |


  Scenario: Verify Missed Payroll table data is displayed correctly across pages
    When User pause for 1000
    Then User verifies missed payroll table data

  Scenario: Verify preview team member button should be display
    When User pause for 1000
    Then User verifies preview team member button


  Scenario: Verify Team member side panel open
    When User click on preview team member button
    When User pause for 1000
    Then User verifies Team member side panel open


  Scenario: Enter no matching value in the team member search box
    When User click on preview team member button
    When User pause for 1000
    When Admin enters value on search "B1 Building Solutions, Inc." on entities page
    Then Admin is able to see the error message No Items To Display

  Scenario: Search values in the team member using the name.
    When User click on preview team member button
    When User pause for 1000
    When Admin enters value on search "Riley Adams" on entities page
    Then Admin is able to see the "Riley Adams" filtered list with search value

  Scenario: Team Member filter pop verification T
    When User click on preview team member button
    When User pause for 1000
    Then Admin is able see "add filter" button
    When Admin clicks on team member Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label

  Scenario:  Team member Add filter dropdown
    When User click on preview team member button
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    Then Admin should able to see filter options
      | column | value |
      | 0      | Role  |

  #@Testings
  Scenario: Team Member Add filter and operators
    When User click on preview team member button
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    And Select "Role" on add filter
    And click operator
    #And Click operator dropdown
    Then Admin should able to see operators options
      | column | value      |
      | 0      | Equals     |
      | 1      | Not Equals |

  #@Testings
  Scenario: Team Member Add filter, operators and value
    When User click on preview team member button
    When User pause for 1000
    When Admin clicks on team member Add filter button
    And Click filter dropdown
    And Select "Role" on add filter
    And click operator
    #And Click operator dropdown
    And Select "Equals" on add filter
    And click value
    #And Click value dropdown
    Then Admin should able to see value options
      | column | value           |
      | 0      | Project Manager |
      | 1      | HR              |
      | 2      | Payroll         |
      | 3      | Other           |


  Scenario: Verify the header title of the Team member table
    When User click on preview team member button
    And User pause for 1000
    Then Verify column header "team-member-list-header"
      | column | value     |
      | 1      | Name      |
      | 2      | Roles     |
      | 3      | Phone     |
      | 4      | Time Zone |
      | 5      | Email     |


    Scenario: Verify team member data
      When User click on preview team member button
      And User pause for 1000
      Then Verify table "Team Members" data:
        | Name        | Roles   | Phone                  | Time Zone             | Email                |
        | Riley Adams | Payroll | Mobile: (546) 464-6464 | Eastern Standard Time | rileyadams@gmail.com |

  #@Testings
  Scenario: Verify send email popup
    When User click on preview team member button
    When User Select team member
    When Click on Send Mail button
    And User pause for 1000
    #Then Send Mail popup should be visible

  #@Tested
  Scenario: Verify Missing Payroll count
    When the user views the missing payroll section
    Then The correct missing payroll count should be displayed