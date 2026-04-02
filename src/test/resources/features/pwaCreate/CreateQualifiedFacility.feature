@FullRegression @CreateQualifiedFacility
Feature: Add qualified facility in the project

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

  Scenario: Create qualified facility pop-up
    Then Admin is able to see "Add Qualified Facility" button on facility page
    When Admin clicks on add a new qualified facility button
    Then Verify new qualified facility page opened "Qualified Facilities"

  Scenario: Add qualified facility details view verification
    When Admin clicks on add a new qualified facility button
    Then Verify Qualified Facility Name label is displayed
    Then Verify Energy Program label is displayed
    Then Verify IRA Energy Credit label is displayed
    Then Verify Construction Type label is displayed
    Then Verify address label is displayed
    Then Verify Construction Date label is displayed
    When User enters value "" on Qualified Facility Name
    Then Verify Create button is on add qualified facility page
    Then Verify Cancel button is on add qualified facility page

  @Test
  Scenario: Verify User add qualified facility with valid details
    When Admin clicks on add a new qualified facility button
    And User pause for 1000
    When Enter Qualified Facility Name ""
    When Click on Energy Program dropdown
    And User pause for 2000
    When Select value from dropdown "48 Energy Credit"
    When Click on Energy Program dropdown
    And Enter construction month of date from period "12"
    And Enter construction day of date from period "01"
    And Enter construction year of date from period "2025"
    When Click on Construction type dropdown
    When Select value from dropdown "Heavy"
    And User pause for 2000
    When Click on Construction type dropdown
    When Enter correct Address "123 William Street, New York, NY, USA"
    And Select 1 value from address dropdown
    And User pause for 1000
    And Click on create button on facility create page
    And User pause for 3000
    Then Verify created qualified facility ID starts with "F"

  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When Admin clicks on add a new qualified facility button
    And User pause for 1000
    When Enter Qualified Facility Name ""
    When Click on Energy Program dropdown
    And User pause for 1000
    When Select value from dropdown "48 Energy Credit"
    When Click on Energy Program dropdown
    And Enter construction month of date from period "12"
    And Enter construction day of date from period "01"
    And Enter construction year of date from period "2025"
    When Click on Construction type dropdown
    When Select value from dropdown "Heavy"
    And User pause for 2000
    When Click on Construction type dropdown
    When Enter correct Address "123 William Street, New York, NY, USA"
    And Select 1 value from address dropdown
    And User pause for 1000
    And Click on cancel button on qualified facility page
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  Scenario: Cancelling qualified facility creation
    When Admin clicks on add a new qualified facility button
    And Click on cancel button on qualified facility page
    Then Verify add qualified facility page is appeared
