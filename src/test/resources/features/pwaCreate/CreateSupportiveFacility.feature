@FullRegression @CreateSupportingSite
Feature: Add supportive facility in the project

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
    Given Admin enters project value on search "P0000329" on projects page
    And Click on the searched project
    When Admin clicks on Facilities submenu option
    And User pause for 1000

  Scenario: Create supportive facility pop-up
    Then Admin is able to see "Add Supporting Site" button on facility page for supporting site
    When Admin clicks on add a new Supporting facility button
    Then Verify new Supporting facility page opened "Supporting Site"

  Scenario: Add supportive facility details view verification
    When Admin clicks on add a new Supporting facility button
    Then Verify Qualified Facility Name label is displayed
    Then Verify Facility Name label is displayed
    Then Verify Construction Type label is displayed
    Then Verify address label is displayed
#    Then Verify Construction Date label is displayed
    When User clicks on qualified facility name dropdown
    And Select 1 values
    Then Verify Create button is on add qualified facility page
    Then Verify Cancel button is on add qualified facility page

  Scenario: Verify fetched construction date and county
    When Admin clicks on add a new Supporting facility button
    And User pause for 1000
    When User clicks on qualified facility name dropdown
    And Select 1 values
    When Enter correct Address "123 William Street, New York, NY, USA"
    And Select 1 value from address dropdown
    Then Verify constuction date is fetched after selecting the facility name
    Then Verify county is fetched after selecting the address

  Scenario: Verify User add supporting facility with valid details
    When Admin clicks on add a new Supporting facility button
    And User pause for 1000
    When User clicks on qualified facility name dropdown
    And User pause for 1000
    And Select 1 values
    And User pause for 2000
    When User clicks on qualified facility name dropdown
    When User enters the supporting facility name ""
    When Click on Construction type dropdown
    And User pause for 1000
    When Select value from dropdown "Building"
    And User pause for 2000
    When Click on Construction type dropdown
    When Enter correct Address "123 William Street, New York, NY, USA"
    And Select 1 value from address dropdown
    And User pause for 1000
    And Click on create button on facility create page
    And User pause for 3000
    Then Verify created supporting facility ID starts with "F"

  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When Admin clicks on add a new Supporting facility button
    And User pause for 1000
    When Enter Qualified Facility Name ""
    And Click on cancel button on supporting facility page
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  Scenario: Cancelling supporting facility creation
    When Admin clicks on add a new Supporting facility button
    And Click on cancel button on supporting facility page
    Then Verify add supporting facility page is appeared
