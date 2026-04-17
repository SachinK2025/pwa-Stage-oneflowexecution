@FullRegressions @listOfApprenticeProgram #@OnlyThis
Feature: List of Apprentice Program

  Background:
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
    #When Admin enters value on search "One Flow Execution" on entities page
    #QA
    When Admin enters value on search "Automation Testing" on entities page
    #stage
    When User pause for 1000
    When Select on client account
    When Click on "Projects" button nav bar on client accounts
    #Given Admin enters project value on search "P0000326" on projects page
    #QA
    Given Admin enters project value on search "P0000080" on projects page
    #stage
    And Click on the searched project
    When Admin clicks on Apprentice Program submenu option
    And User pause for 1000
    Then the Add Apprentice Program button should be displayed


  Scenario: Apprentice Program table header verification
    And User pause for 1000
    Then Verify column header "project-apprenticeProgram-table-header"
      | column | value              |
      | 1      | Program ID         |
      | 2      | Program/Union Name |
      | 3      | WD Number          |
      | 4      | Workgroup          |
      | 5      | County             |
      | 6      | Effective Date     |
      | 7      | End Date           |
      | 8      | Apprentice Ratio   |
      | 9      | Status             |

  #Scenario: Program Id sort
  #When Click 2 table header to sort element "project-apprenticeProgram-table-header"
  #When User pause for 1000
  #Then Verify 2 column "ascending" sort
  #When Click 2 table header to sort element "project-apprenticeProgram-table-header"
  #When User pause for 1000
  #Then Verify 2 column "descending" sort


  Scenario: Apprentice Program filter pop verification
    Then Admin is able see "add filter" button
    When Admin clicks on Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label


  Scenario: Apprentice Program Add filter dropdown
    When Admin clicks on Add filter button
    And Click filter dropdown
    Then Admin should able to see filter options
      | column | value     |
      | 0      | Status    |
      | 1      | Workgroup |


  Scenario: Apprentice program Add filter and operators
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Status" on add filter
    And click operator
    #And Click operator dropdown
    Then Admin should able to see operators options
      | column | value      |
      | 0      | Equals     |
      | 1      | Not Equals |


  Scenario: Apprentice program Add filter, operators and value
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Status" on add filter
    And click operator
      #And Click operator dropdown
    And Select "Equals" on add filter
    And click value
    #And Click value dropdown
    Then Admin should able to see value options
      | column | value     |
      | 0      | Pending   |
      | 1      | In Review |
      | 2      | Completed |


  Scenario: Apprentice program cancel button verification
    When Admin clicks on Add filter button
    Then Admin should able to see Cancel button


  Scenario: Apprentice program Apply button verification
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Status" on add filter
    And click operator
    #And Click operator dropdown
    And Select "Equals" on add filter
    And click value
    And Click on filter values
    And Select "Pending" on add filter
    Then Admin should able to see Apply button


  Scenario: Filter Apprentice program list by status
    When Admin clicks on Add filter button
    And Click filter dropdown
    And Select "Status" on add filter
    And click operator
    #And Click operator dropdown
    And Select "Equals" on add filter
    And click value
      #And Click on filter values
    And Select "Pending" on add filter
    And Click apply button
    Then Only records with status "Pending" should be displayed


  Scenario: Apprentice program export
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page


  Scenario: Apprentice program export file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Apprentice program CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  # Verify list of Wage
  #@Testings
  Scenario: Journeyman and Others table header verification
    When Select Apprentice Program Id
    And Select "Wages" tab
    And User pause for 1000
    Then Verify column header "project-wagesData-table-header"
      | column | value               |
      | 0      | Job Title           |
      | 1      | Work Classification |
      | 2      | Wage Rate           |

  Scenario: Journeyman and Others export
    When Select Apprentice Program Id
    And Select "Wages" tab
    And User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page

  Scenario: Journeyman and Others export XLSX file downloaded
    When Select Apprentice Program Id
    And Select "Wages" tab
    And User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Journeyman and Others export csv file downloaded
    When Select Apprentice Program Id
    And Select "Wages" tab
    And User pause for 1000
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

#  # Verify list of Apprentice
#  Scenario: Apprentice table header verification
#    When Select Apprentice Program Id
#    And Select "Wages" tab
#    Then Verify column header "project-apprentice-table-header"
#      | column | value     |
#      |      0 | %         |
#      |      1 | Wage Rate |
#      |      4 | Total     |


  Scenario: Apprentice export
    When Select Apprentice Program Id
    And Select "Wages" tab
    Then Verify "Export Data" button on the apprentice section
    And Click on Export data button of apprentice section
    Then Verify "CSV Format" csv file button on the apprentice section
    Then Verify "XLSX Format" xlsx file button on the apprentice section


  Scenario: Apprentice export XLSX file downloaded
    When Select Apprentice Program Id
    And Select "Wages" tab
    Then Verify "Export Data" button on the apprentice section
    And Click on Export data button of apprentice section
    And Click on XLSX format button on the apprentice section
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Apprentice export csv file downloaded
    When Select Apprentice Program Id
    And Select "Wages" tab
    Then Verify "Export Data" button on the apprentice section
    And Click on Export data button of apprentice section
    And Click on CSV format button on the apprentice section
    When User pause for 1000
    Then Verify "CSV" file is downloaded

#  #Verify list of Program Document
  Scenario: Program Document table header verification
    When Select Apprentice Program Id
    And User pause for 1000
    And Select "Primary Info" tab
    And User pause for 1000
    Then Verify column header "account-apprenticeProgram-file-table-header"
      | column | value         |
      | 0      | Type          |
      | 1      | File Name     |
      | 2      | File Size     |
      | 3      | Uploaded Date |
      | 4      | Uploaded By   |


#  Scenario: User Should be able to download file from apprentice program document
#    When Select Apprentice Program Id
#    And Select "Primary Info" tab
#    And Side scroll
#    When Click on preview icon

#  @ListProj
#  Scenario: User Should be able to view file from apprentice program document
#    When Select Apprentice Program Id
#    And Select "Primary Info" tab
#    When Click on preview icon
#    And User pause for 1000



