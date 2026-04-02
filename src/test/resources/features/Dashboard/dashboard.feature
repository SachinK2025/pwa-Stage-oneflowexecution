@FullRegressions

Feature: Dashboard Verification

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

  #@Testings

  Scenario: Verify Project Period count and date
    When the user is on the Dashboard page
    When the user views the Project Period section
    And the correct date should be displayed


  Scenario: Verify Qualified Facility count
    When the user is on the Dashboard page
    When the user views the Qualified Facility section
    Then The correct Qualified Facility count should be displayed

#@Testings
  Scenario: Verify Support Site count
    When the user views the Qualified Facility section
    And User pause for 1000
    Then The correct Support Site count should be displayed


  Scenario: Verify Taxpayer count
    When the user views the Taxpayer section
    Then The correct Taxpayer count should be displayed

  #@Testings
  Scenario: Verify Contractor count
    When the user views the Contractor section
    Then The correct Contractor count should be displayed


  Scenario: Verify Wage File count
    When the user views the Wage File section
    Then The correct Wage File count should be displayed


  Scenario: Verify Apprentice Program count
    When the user views the Apprentice Program section
    Then The correct Apprentice Program count should be displayed


#  Scenario: Verify RFI count
#    When the user views the open itam section
#    Then The correct RFI count should be displayed

#  Scenario: Verify Task count
#    When the user views the open itam section
#    Then The correct Task count should be displayed


