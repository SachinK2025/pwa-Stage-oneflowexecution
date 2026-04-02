@FullRegression @CreateTaxpayerRepresentative
Feature: Create Taxpayer representative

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
    When Admin enters value on search "Automation Testing" on entities page
    When User pause for 1000
    When Select on client account
    When Click on "Projects" button nav bar on client accounts
    #Given Admin enters project value on search "P0000612" on projects page
    Given Admin enters project value on search on projects page
    And Click on the searched project

  Scenario: Create taxpayer representative details view verification
    Given Admin clicks on tax payer submenu option
    And User pause for 1000
    When Admin clicks on create a new taxpayer representative button
    Then Verify taxpayer label is displayed
    Then Verify first name label is displayed
    Then Verify last name label is displayed
    Then Verify address label is displayed
    Then Verify time zone label is displayed
    Then Verify phone label is displayed
    When Click on phone drop down
    When Select value from dropdown "Mobile"
    Then Verify Create button is on create taxpayer page
    Then Verify Cancel button is on create taxpayer page

  @OneFlowExecution
  Scenario: Verify User creates a Taxpayer representative with valid details
    Given Admin clicks on tax payer submenu option
    When User pause for 1000
    And Add Taxpayer Representative button should be display
    When Click on Add TaxPayer Representative
    #And Click on dropdown "Taxpayer"
    #And Select 1 value
    When Enter correct firstname "Olivia"
    When Enter correct lastname "Lewis"
    When Click on Time zone dropdown
    #When Click on Time zone dropdown of representative
    When Select value from dropdown "Atlantic Time (ADT/AST) GMT-4"
    When Click on phone drop down of representative
    When Select value from dropdown "Mobile"
    And Enter correct contact number ""
    When Enter correct Address "3421 Polley Dr San Marcos, California(CA)"
    And Select 1 value from address dropdown
    And Enter correct email
    When Click on create button
    Then Verify Taxpayer is created and it should starts with "PC"

  Scenario: Cancelling with unsaved data - confirmation error pop-up
    Given Admin clicks on tax payer submenu option
    And User pause for 1000
    When Click on Add TaxPayer Representative
    #When Click on taxpayer drop down
    #And Select 1 value
    When Enter correct firstname "Jessica"
    When Enter correct lastname "Parker"
    When Enter correct Address "3421 Polley Dr San Marcos, California(CA)"
    And Select 1 value from address dropdown
    When Click on Time zone dropdown
    When Select value from dropdown "Eastern Time (EDT/EST) GMT-5"
    When Click on phone drop down
    When Select value from dropdown "Mobile"
    And Enter correct contact number ""
    When Click on cancel button on taxpayer representative page
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  Scenario: Cancelling taxpayer representative creation
    Given Admin clicks on tax payer submenu option
    When Click on Add TaxPayer Representative
    When Click on cancel button on taxpayer representative page
    Then Verify taxpayer page is appeared
