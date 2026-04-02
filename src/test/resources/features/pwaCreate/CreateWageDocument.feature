@FullRegression @CreateWageDocument
Feature: Add Wage Document in the project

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
    When Admin clicks on Wage Document submenu option

  Scenario: Verify Add Wage Document pop-up
    Then Admin is able to see "Add Wage Document" button on Wage document page
    When Admin clicks on add wage document button
    Then Verify new Wage Document page opened "Wage Document"

  Scenario: Add Wage document details view verification
    When Admin clicks on add wage document button
    Then Verify facility label is displayed
    Then Verify Construction Type label is displayed
    Then Verify Contractor Name label is displayed

  Scenario: Verify fetch data for construction date and county
    When Admin clicks on add wage document button
    When User clicks on facility dropdown
    And Select 0 value
    Then Verify that County and Construction Date values are displayed after selecting Facility

  Scenario: Verify that after selecting contractor name, the Contract Date and Wage Determination Date values become visible
    When Admin clicks on add wage document button
    When User clicks on facility dropdown
    And Select 0 value
    And User clicks on the contractor name dropdown
    And Select 0 value
    Then Verify that Contract date and Wage Determination Date values are displayed after selecting Facility

  Scenario: Verify User add wage document with valid details
    When Admin clicks on add wage document button
    And User pause for 1000
    When User clicks on facility dropdown
    And Select 0 value
    And User clicks on the contractor name dropdown
    And Select 0 value
    When User select the radio button to fetch data from sam website
    When User selects all visible checkboxes
    And User clicks on add button
    And User pause for 3000
    Then Verify wage document is created

  Scenario: Wage document export functionality
    Then Verify "Export Data" button on the page
    And Click on Export data button
    Then Verify "CSV Format" csv file button on the page
    Then Verify "XLSX Format" xlsx file button on the page

  Scenario: Wage document export XLSL file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on XLSX format button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Wage document CSV file downloaded
    Then Verify "Export Data" button on the page
    And Click on Export data button
    And Click on CSV format button
    When User pause for 1000
    Then Verify "CSV" file is downloaded

  Scenario: Export Work Classification functionality
    Then Verify "Export Work Classification" button on the wage page
    And Click on Export work classification button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Change status functionality
    Then Verify "Export Work Classification" button on the wage page
    And Click on Export work classification button
    When User pause for 1000
    Then Verify "XLSX" file is downloaded

  Scenario: Verify change status pop-up
    Then Verify "Change Status" button on the wage page
    When Enters value on search "NY20250003" on wage document page
    Given Admin select the checkbox
    When Admin clicks on change status button
    When Select 1 value from change status dropdown
