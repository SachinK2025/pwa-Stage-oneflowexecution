@FullRegression @EditTaxpayer
Feature: edit taxpayer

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
    #Given Admin enters project value on search "P0000467" on projects page
    Given Admin enters project value on search on projects page
    And Click on the searched project
    Given Admin clicks on tax payer submenu option
    And User pause for 2000

  Scenario: Cancelling with unsaved data - Back to edit mode
    #When Select on taxpayer
    And Click on edit button on taxpayer details page
    When Click on Time zone dropdown of Edit Taxpayer
    When Select value from dropdown "Eastern Time (EDT/EST) GMT-5"
    And Click on cancel button on edit taxpayer mode
    Then Verify taxpayer details page opened "Taxpayer"

  Scenario: Cancelling with unsaved data - - confirmation error pop-up
    #When Select on taxpayer
    And Click on edit button on taxpayer details page
    When Click on Time zone dropdown of Edit Taxpayer
    When Select value from dropdown "Hawaii Time (HST) GMT-10"
    And Click on cancel button on edit taxpayer mode
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  @OneFlowExecution
  Scenario: Taxpayer updated verification
    #When Select on taxpayer
    And Click on edit button on taxpayer details page
    And User pause for 1000
    When Click on Time zone dropdown of Edit Taxpayer
    When Select value from dropdown "Hawaii Time (HST) GMT-10"
    And Get updated timezone values
    And Click on save button on edit taxpayers mode
    And User pause for 1000
    Then Verify taxpayer timezone value is updated "Hawaiian Standard Time"
