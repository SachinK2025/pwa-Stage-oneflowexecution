@FullRegressions @AddWorkClassification

Feature: Add work classification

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
    Given Admin enters project value on search "P0000318" on projects page
    And Click on the searched project
    When Admin clicks on Wage Document submenu option
    And User pause for 1000
    When User clicks on Wd number
    And User pause for 1000
    When Admin clicks on Wage Code
    And User pause for 1000


  Scenario: User open Add Work Classification form
    When User clicks on Add Work Classification
    Then the "Add Work Classification" form should be displayed


  Scenario: User should be able to verify labels for creating Work Classification
    When User clicks on Add Work Classification
    Then Work Classification details page has label
      | locator             | value               |
      | Workgroup           | Workgroup           |
      | Work Classification | Work Classification |
      | Wage                | Wage                |
      | fringe              | Fringe              |
      | note                | Note                |
    Then Verify Create button is on Add Work Classification page
    Then Verify Cancel button is on Add Work Classification page


  Scenario: User should be able to create a Work Classification
    When User clicks on Add Work Classification
    And Click on "Workgroup" dropdown
    And Select 3 value from "Workgroup"
    And Click on "Work Classification" dropdown
    And Select 0 value from "Work Classification"
    And Enter wage rate
    And Enter fringe rate
    And Enter note
    And Click on create button
    Then Verify Work Classification is created


  Scenario: User should be able to fill data and cancel an Add work classification
    When User clicks on Add Work Classification
    And Click on "Workgroup" dropdown
    And Select 0 value from "Workgroup"
    And Click on "Work Classification" dropdown
    And Select 0 value from "Work Classification"
    And Enter wage rate
    And Enter fringe rate
    And Enter note
    And Click on cancel button
    Then Verify unsave data popup
    And Click on Yes button
    Then Form should be close without save


  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When User clicks on Add Work Classification
    And Click on "Workgroup" dropdown
    And Select 0 value from "Workgroup"
    And Click on "Work Classification" dropdown
    And Select 0 value from "Work Classification"
    And Enter wage rate
    And Enter fringe rate
    And Enter note
    And Click on cancel button
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"


  Scenario: User should be able to create without fill data on apprentice program
    When User clicks on Add Work Classification
    And Click on "Workgroup" dropdown
    And Select 3 value from "Workgroup"
    And Click on create button
    Then Verify empty required field
      | index | value                     |
      | 0     | Please enter wage rate.   |
      | 1     | Please enter fringe rate. |








