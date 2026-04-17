@FullRegression #@OnlyThis
Feature: Create project
  Background: login
    Given user is on the login page of Tax Beacon system
    And Click on login button
    And Click on Tax beacon login button
    And Enter correct username
    And Enter correct password
    And Click on submit button
    And Click on yes button
    When User pause for 1000
    Given Click on account management button
    When enable the feature
    When User refresh page
    When Expend "Account Management" on side bar button
    When Click on "Accounts" on side bar button
    When Admin enters value on search "Automation Testing" on entities page
    When User pause for 2000
    When Select on client account
    When User pause for 1000
    When Click on "Projects" button nav bar on client accounts
    When User pause for 1000


  Scenario: Create project pop-up
    Then Admin is able to see "Create Project" button on project page
    When Admin clicks on create a new project button
    Then Verify new project page opened "Project Details"


  Scenario: Create project details
    When Admin clicks on create a new project button
    Then Verify Agreement label is displayed
    Then Verify Opportunity label is displayed
    Then Verify NAICS Industry label is displayed
    Then Verify Project Period label is displayed
    Then Verify Primary Entity label is displayed
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    When User pause for 1000
    And Select random value
    And Verify Create button is on project page
    And Verify Cancel button is on project page
    When Click on project team member drop down
    And Select random value
    Then Verify project team add member additional button is displayed
    Then Verify project team add role additional button is displayed
    When Click on client team member drop down
    And Select random value
    Then Verify client team add member additional button is displayed
    Then Verify client team add role additional button is displayed

  #@OnlyThis
  Scenario: Drop down values verification
    When Admin clicks on create a new project button
    When User pause for 1000
    When Click on project team member drop down
    And Select random value
    When Click on project team member roles drop down
    Then Verify list of project team roles are shown
      | list | value               |
      | 0    | Project Lead        |
      | 1    | Project Manager     |
      | 2    | Project Team Member |
      | 3    | Quality Control     |
      | 4    | Team Lead           |
    When Click on client team member drop down
    And Select random value
    When Click on client team member roles drop down
    Then Verify list of client team roles are shown
      | list | value              |
      | 0    | Client Manager     |
      | 1    | Client Sponsor     |
      | 2    | Client Team Member |
  #@OnlyThis
  Scenario: Verify project period is entered not correct error
    When Admin clicks on create a new project button
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    When User pause for 1000
    And Select random value
    And Enter moth of date from  period "12"
    And Enter day of date from  period "01"
    And Enter year of date from  period "2027"
    And Enter moth of date to period "12"
    And Enter day of date to period "11"
    And Enter year of date to period "2024"
    And Click on agreement drop down
    And Select random value
    And Click on primary entity drop down
    And Select random value
    When Click on project team member drop down
    And Select random value
    When Click on project team member roles drop down
    And Select "Project Manager" role
    When Click on client team member drop down
    And Select random value
    When Click on client team member roles drop down
    And Select "Client Manager" role
    And User pause for 1000
    And Click on create button on project create page
    Then Verify entered project period error message "Must be greater than or equal to 'From' date"


  Scenario: Verify role error message
    When Admin clicks on create a new project button
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    When User pause for 1000
    And Select random value
    And Enter moth of date from  period "12"
    And Enter day of date from  period "01"
    And Enter year of date from  period "2024"
    And Enter moth of date to period "12"
    And Enter day of date to period "11"
    And Enter year of date to period "2025"
    And Click on agreement drop down
    And Select random value
    And Click on primary entity drop down
    And Select random value
    When Click on project team member drop down
    When User pause for 1000
    And Select random value
    When Click on project team member roles drop down
    And Select "Quality Control" role
    When Click on client team member drop down
    And Select random value
    When Click on client team member roles drop down
    And Select "Client Manager" role
    And Get creating project values
    And User pause for 1000
    And Click on create button on project create page
    Then Verify error message is shown "The Team Lead or a Project Manager must be assigned to the Project Team."


  Scenario: Verify project is created with auto-generated project id
    When Admin clicks on create a new project button
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    When User pause for 1000
    And Select random value
    And Enter moth of date from  period "12"
    And Enter day of date from  period "01"
    And Enter year of date from  period "2024"
    And Enter moth of date to period "12"
    And Enter day of date to period "11"
    And Enter year of date to period "2025"
    And Click on agreement drop down
    And Select random value
    And Click on primary entity drop down
    And Select random value
    When Click on project team member drop down
    And Select random value
    When Click on project team member roles drop down
    And Select "Project Manager" role
    When Click on client team member drop down
    And Selects option "random" from dropdown
    When Click on client team member roles drop down
    And Select "Client Manager" role
    And Get creating project values
    And User pause for 1000
    And Click on create button on project create page
    And User pause for 3000
    Then Verify created project ID starts with "P"
    And User pause for 3000
    Then Verify created project has opportunity value

  @OneFlowExecution
  Scenario: Verify project id is created with auto-generated project id
    When Admin clicks on create a new project button
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    When User pause for 1000
    And Select random value
    And Enter month "01" in the Project Period From field
    And Enter day "01" in the Project Period From field
    And Enter year "2025" in the Project Period From field
    And Enter month "12" in the Project Period To field
    And Enter day "12" in the Project Period To field
    And Enter year "2025" in the Project Period To field
    And Click on agreement drop down
    And Select random value
    And Click on primary entity drop down
    And Select random value
    When Click on project team member drop down
    And Select random value
    When Click on project team member roles drop down
    And Select "Project Manager" role
    When Click on client team member drop down
    And Selects option "random" from dropdown
    When Click on client team member roles drop down
    And Select "Client Manager" role
    And Get creating project values
    And User pause for 1000
    And Click on create button on project create page
    And User pause for 5000
    Then Verify created project ID starts with "P"
    And User pause for 3000
    Then Verify created project has opportunity value

  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When Admin clicks on create a new project button
    And User pause for 1000
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    And Select random value
    And Click on agreement drop down
    And Select random value
    And Enter moth of date from  period "12"
    And Enter day of date from  period "01"
    And Enter year of date from  period "2024"
    And Click on cancel button on project page
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  Scenario: Cancelling project creation TestRail
    When Admin clicks on create a new project button
    And Click on cancel button on project page
    And User pause for 1000
    Then Verify project page appeared

  #@OnlyThis
  Scenario: Cancelling with unsaved data - Back to creation mode Discard
    When Admin clicks on create a new project button
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    And Select random value
    And Click on agreement drop down
    And Select random value
    And Click on primary entity drop down
    And Select random value
    And Click on cancel button on project page
    And Click on Discard
    Then Verify user is on create project page


  Scenario: Cancelling with unsaved data - Back to account page continue
    When Admin clicks on create a new project button
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    When User pause for 1000
    And Select random value
    And Click on agreement drop down
    And Select random value
    And Click on cancel button on project page
    And Click on Continue
    Then Admin is able to see "Create Project" button on project page


  Scenario: Required field validation create project page
    When Admin clicks on create a new project button
    And Click on dropdown "program type"
    When Selects option "PW&A" from dropdown
    And Click on opportunity drop down
    When User pause for 1000
    And Select random value

    And Click on create button on project create page
    Then Verify empty required field error message
      | index | value          |
      | 0     | Required field |
      | 1     | Required field |
    Then Verify empty required field
      | index | value          |
      | 0     | Required field |
      | 1     | Required field |
      | 2     | Required field |
      | 3     | Required field |
