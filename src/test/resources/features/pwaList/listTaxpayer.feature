@FullRegression @createAtLeastPredefinedTenTaxpayers #@OneFlowExecution   #@Testing
Feature: list of taxpayer

#  Background: login
#    Given user is on the login page of Tax Beacon system
#    And Click on login button
#    And Click on Tax beacon login button
#    And Enter correct username
#    And Enter correct password
#    And Click on submit button
#    And Click on yes button
#    Given Click on account management button
#    When enable the feature
#    When User refresh page
#    When Expend "Account Management" on side bar button
#    When Click on "Accounts" on side bar button
#    When Admin enters value on search "Automation Testing" on entities page
#    When User pause for 1000
#    When Select on client account
#    When Click on "Projects" button nav bar on client accounts
#    #Given Admin enters project value on search "P0000470" on projects page
#    #Given Admin enters project value on search on projects page
#    And Click on the searched project
#    Given Admin clicks on tax payer submenu option
#    And User pause for 1000


  Scenario: taxpayer table header verification
    Then Verify column header "taxpayer-representative-table-header"
      | column | value             |
      | 1      | Name              |
      | 2      | Id                |
      | 3      | Address           |
      | 4      | Timezone          |
      | 5      | Email/Website     |


  Scenario: projects sort
    When Click 1 table header to sort element "taxpayer-representative-table-header"
    When User pause for 1000
    Then Verify 2 column "ascending" sort
    When Click 1 table header to sort element "taxpayer-representative-table-header"
    When User pause for 1000
    Then Verify 2 column "descending" sort

  Scenario: projects filter pop verification T
    Then Admin is able see "add filter" button
    When Admin clicks on Add filter button
    Then Admin should able to see "filter parameters" pop up
    Then Admin should able to see "filter" label
    Then Admin should able to see "operator" label
    Then Admin should able to see "value" label

  Scenario: Projects export tenants
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page

  Scenario: Select the checkbox and send mail
    Given Admin select the checkbox
    When Admin clicks on send mail button
     
  
    