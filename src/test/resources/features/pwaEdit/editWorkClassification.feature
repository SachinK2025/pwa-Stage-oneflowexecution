@FullRegressions @editWorkClassification
Feature: Edit Work Classification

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

  #@Testings
  Scenario: User should be able to verify labels for Edit Work Classification
    When Select any work classification
    When Click on edit work classification page
    When User pause for 1000
    Then Edit work classification page has label
      | locator             | value               |
      | Workgroup           | Workgroup           |
      | Work Classification | Work Classification |
      | Wage                | Wage                |
      | fringe              | Fringe              |
      | Alias Name          | Alias Name          |

  #@Testings
  Scenario: Edit Work Classification
    When Select any work classification
    And Click on edit button on work classification page
    When Edit wage rate
    When Edit fring rate
    And Click on save button of work classification edit page
    And User pause for 1000
    Then Verify wage rate is updated
    Then Verify fringe rate is updated


  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When Select any work classification
    And Click on edit button on work classification page
    When Edit wage rate
    When Edit fring rate
    And Click on cancel button of work classification edit page
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  Scenario: Cancelling work classification edit
    When Select any work classification
    And Click on edit button on work classification page
    And Click on cancel button of work classification edit page
    When User pause for 1000
    Then the edit mode should be disabled


  Scenario: Cancelling with unsaved data - Back to edit mode
    When Select any work classification
    And Click on edit button on work classification page
    When Edit wage rate
    And Click on cancel button of work classification edit page
    And Click on No button
    Then Verify work classification edit page should be opened


  Scenario: Cancelling with unsaved data - Back to work classification edit mode disable
    When Select any work classification
    And Click on edit button on work classification page
    When Edit wage rate
    And Click on cancel button of work classification edit page
    And Click on Yes button
    Then The work classification value should remain unchanged


  Scenario: Verify wage/fringe edit is saved and reflected in Activity Log
    When Select any work classification
    And Click on edit button on work classification page
    When Edit wage rate
    When Edit fring rate
    And Click on save button of work classification edit page
    Then Verify wage rate is updated
    Then Verify fringe rate is updated
    Then the activity log should show Wage rate modified
    Then the activity log should show Fringe rate modified
    Then the activity log should contain entry by any user


  Scenario: Cancel wage/fringe edit and verify no activity is logged
    When Select any work classification
    And Click on edit button on work classification page
    When Edit wage rate
    When Edit fring rate
    And Click on cancel button of work classification edit page
    And Click on Yes button
    Then The work classification value should remain unchanged
    And the activity log should NOT contain any new entries