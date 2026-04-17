@FullRegression @editProjectTeam #@OnlyThis

Feature: edit project team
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
    Given Admin enters project value on search "P0000079" on projects page
    And Click on the searched project
    When Click on "Project Team" button nav bar on client accounts
    And Click on edit button on project team page


  Scenario: Project Team edit Project verification
    Then Verify project Add Team Member button is shown
    Then Verify client Add Team Member button is shown
    And Select "Project Team Member" roles value
    Then Verify project Add Role button is enable
    When Click on client team Add Team Member additional button
    When Click on edit client team member drop down
    And Select "Client Team Member" roles value
    Then Verify client Add Role button is enable

  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When Click client team roles drop down
    And Select "Client Sponsor" roles value
    And Click on cancel button on edit project team
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"


  Scenario: Cancelling with unsaved data - Continue
    When Click on edit project team member drop down
    And Select random value
    When Click project team roles drop down
    And Select "Quality Control" roles value
    And User pause for 1000
    When Click on edit client team member drop down
    And Select random value
    When Click client team roles drop down
    And Select "Client Team Member" roles value
    And User pause for 1000
    And Click on cancel button on edit project team
    And Click on Continue
    Then Verify project team page opened "Project Team"

  Scenario: Cancelling with unsaved data - Back to edit mode
    When Click on edit project team member drop down
    And Select random value
    When Click project team roles drop down
    And Select "Project Team Member" roles value
    And Click on cancel button on edit project team
    And Click on Discard
    Then Verify project team page opened "Project Team"
  #@OnlyThis
  Scenario: Verify roles error message
    When Click project team roles drop down
    And Select "Quality Control" roles value
    And Click on save button on edit project team
    Then Verify error message is shown "The Team Lead or a Project Manager must be assigned to the Project Team."

  @Smoke @Regression #@OnlyThis
  Scenario: Editing Project Team
    When Click on edit project team member drop down
    When Select different "Project Team Member" option At index "1" than selected option from dropdown
    When Click project team roles drop down
    And Select "Project Manager" roles value
    When Click on edit client team member drop down
    When Select different "Client Team" option At index "3" than selected option from dropdown
    When Click client team roles drop down
    And Select "Client Manager" roles value
    And Get selected roles and members
    And Click on save button on edit project team
    Then Verify project team member is selected
    Then Verify project team "Project Manager" role is selected
    Then Verify client team member is selected
    Then Verify client team "Client Manager" role is selected

  @Regression
  Scenario: Verify second project and client team members and roles options
    When Click on project team Add Team Member additional button
    Then Verify additional project team member drop down is appeared
    And Click on second project team member drop down
    And Select random value
    Then Verify project add role button is appeared
    And Click on project second add role drop down
    Then Verify list of project team roles are shown
      | list | value               |
      | 0    | Project Lead        |
      | 1    | Project Manager     |
      | 2    | Project Team Member |
      | 3    | Quality Control     |
      | 4    | Team Lead           |
    When Click on client team Add Team Member additional button
    Then Verify additional client team member drop down is appeared
    And Click on second client team member drop down
    #And Select 1 value
    And Select random value
    Then Verify project add role second button is appeared
    And Click on client second add role button
    And Click on second client add role drop down
    Then Verify list of client team roles are shown
      | list | value              |
      | 0    | Client Manager     |
      | 1    | Client Sponsor     |
      | 2    | Client Team Member |