@FullRegression @EditProj #@OnlyThis
Feature: edit project
  Background: login
    Given user is on the login page of Tax Beacon system
    And Click on login button
    And Click on Tax beacon login button
    And Enter correct username
    And Enter correct password
    And Click on submit button
    And Click on yes button

    #  ↓ ** This block of login for super admin check ** ↓ #
#    Given user is on the login page of Tax Beacon system
#    And Click on login button
#    When Enter username "TENANT_USERNAME"
#    And Enter password "TENANT_PASSWORD"
#    And Click on sign in button
#    And Click on System Administration button
#    And Click on Tenant Button
#    Given User select view tenant details
#    When Click on switch to tenant button
#  ↑ ** This block of login for super admin check ** ↑ #

    Given Click on account management button
    When enable the feature
    When User refresh page
    When Expend "Account Management" on side bar button
    When Click on "Accounts" on side bar button
    When Admin enters value on search "One Flow Execution" on entities page
    When Select on client account
    When Click on "Projects" button nav bar on client accounts
    #Given Admin enters project value on search "P0000330" on projects page
        #QA environment Given steps
    Given Admin enters project value on search "P0000079" on projects page
    #Stage environment Given steps

    And Click on the searched project


  Scenario: Cancelling with unsaved data - Continue
    And Get project values before edit
    And Click on edit button on project details page
    And Click on cross clear button on data from
    And Enter moth of date from  period "12"
    And Enter day of date from  period "01"
    And Enter year of date from  period "2025"
    And User pause for 1000
    And Click on cancel button on edit project mode
    And Click on Continue
    Then Verify project opportunity value is not updated
    Then Verify period date is not updated


  Scenario: Cancelling with unsaved data - Back to edit mode
    And Click on edit button on project details page
    And Click on cross clear button on data from
    And Enter moth of date from  period "12"
    And Enter day of date from  period "01"
    And Enter year of date from  period "2026"
    And Click on cancel button on edit project mode
    And Click on Discard
    Then Verify project details page opened "Project Details"

  #@OnlyThis
  Scenario: Cancelling with unsaved data - - confirmation error pop-up
    And Click on edit button on project details page
    And Click on cross clear button on data from
    And Enter moth of date from  period "12"
    And Enter day of date from  period "01"
    And Enter year of date from  period "2026"
    And Click on cancel button on edit project mode
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  Scenario: Verify project period is entered not correct error
    And Click on edit button on project details page
    And Click on cross clear button on data from
    And Enter moth of date from  period "11"
    And Enter moth of date from  period "11"
    And Enter day of date from  period "29"
    And Enter year of date from  period "2027"
    And Enter moth of date to period "12"
    And Enter moth of date to period "12"
    And Enter day of date to period "18"
    And Enter year of date to period "2026"
    And Click on save button on edit project mode
    Then Verify entered project period error message "Must be greater than or equal to 'From' date"

  Scenario: Project updated verification
    And Click on edit button on project details page
    And Click on cross clear button on data from
    #And Enter moth of date from  period "11"
    And Enter moth of date from  period "11"
    And Enter day of date from  period "29"
    And Enter year of date from  period "2024"
    And Click on cross clear button on data to
    #And Enter moth of date to period "12"
    And Enter moth of date to period "12"
    And Enter day of date to period "28"
    And Enter year of date to period "2025"
    And Get updated project values
    And Click on save button on edit project mode
    And User pause for 10000
    #Then Verify project opportunity value is updated

