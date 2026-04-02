@FullRegression @EditTaxpayerRepresentative
Feature: edit taxpayer Representative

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
    #Given Admin enters project value on search "P0000602" on projects page
    Given Admin enters project value on search on projects page
    And Click on the searched project
    Given Admin clicks on tax payer submenu option

  Scenario: Cancelling with unsaved data - Back to edit mode
    #Given Admin expands row "taxpayer Ak" to view the tree structure
    #When Select on taxpayer representative
    And Click on edit button on taxpayer representative details page
    When Click on taxpayer representative Time zone dropdown
    When Select value from dropdown "Eastern Time (EDT/EST) GMT-5"
    And Click on cancel button on edit taxpayer representative mode
    Then Verify taxpayer representative details page opened "Taxpayer Representative"

  Scenario: Cancelling with unsaved data - - confirmation error pop-up
    #Given Admin expands row "taxpayer Ak" to view the tree structure
    #When Select on taxpayer representative
    And Click on edit button on taxpayer representative details page
    When Click on taxpayer representative Time zone dropdown
    When Select value from dropdown "Hawaii Time (HST) GMT-10"
    And Click on cancel button on edit taxpayer representative mode
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  @OneFlowExecution
  Scenario: Taxpayer representative updated verification
    #Given Admin expands row "taxpayer Ak" to view the tree structure
    #When Select on taxpayer representative
    And Click on edit button on taxpayer representative details page
    When Click on taxpayer representative Time zone dropdown
    When Select value from dropdown "Hawaii Time (HST) GMT-10"
    And Get updated timezone values
    And Click on save button on edit taxpayer representative mode
    And User pause for 1000
    Then Verify taxpayer representative timezone value is updated "Hawaiian Standard Time"
