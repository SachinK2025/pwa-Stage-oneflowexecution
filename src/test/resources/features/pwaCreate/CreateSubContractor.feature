@FullRegression @CreateSubContractor #@OnlyThis
Feature: Add Sub Contractors in the project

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
      #QA testing Given Project
    Given Admin enters project value on search "P0000078" on projects page
    #Stage testing Given Project
    Given Admin enters project value on search on projects page
    And Click on the searched project
    When Admin clicks on contractor submenu option


  Scenario: Verify Add subcontractor pop-up
    Then Admin is able to see "Add Sub contractor" button on contractor page
    And User pause for 1000
    When Admin clicks on add sub contractor button
    Then Verify new subcontractor page opened "Subcontractor"


  Scenario: Add subcontractor details view verification
    When Admin clicks on add sub contractor button
    Then Verify Contractor Name label is displayed
    Then Verify Sub Contractor Name label is displayed
    Then Verify Weekending Day label is displayed
    Then Verify address label is displayed
    Then Verify website label is displayed
    Then Verify phone label is displayed
    Then Verify start date label is displayed
    Then Verify status label is displayed
    When User enters the sub contractor name ""
    Then Verify Create button is on add sub contractor page
    Then Verify Cancel button is on add sub contractor page

  @OneFlowExecutions #@OnlyThis
  Scenario: Verify User add subcontractor with valid details
    When Admin clicks on add sub contractor button
    And User pause for 1000
    When User clicks on contractor name dropdown
    And Select 1 values
    When User enters the sub contractor name ""
    And User pause for 1000
    When User click on status dropdown
    And Select random value
    When Click on weekending day dropdown
    And Select random value
    When Enter correct Address "123 William Street, New York, NY, USA"
    And Select 1 value from address dropdown
    And Enter "" website input box
    When Click on phone drop down
    When Select value from dropdown "Mobile"
    And Enter correct contact number ""
    And User pause for 1000
    When Enter month of date for start date "04"
    And Enter day of date for start date "17"
    And Enter year of date for start date "2026"
    And User pause for 1000
    And Click on create button on sub contractor page
    And User pause for 5000
    Then Admin is able to see "Add Sub contractor" button on contractor page


  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When Admin clicks on add sub contractor button
    And User pause for 1000
    When User clicks on contractor name dropdown
    And Select 1 values
    When User enters the sub contractor name ""
    And User pause for 1000
    When User click on status dropdown
    And Select random value
    When Click on weekending day dropdown
    And Select random value
    When Enter correct Address "123 William Street, New York, NY, USA"
    And Select 1 value from address dropdown
    And Enter "" website input box
    When Click on phone drop down
    When Select value from dropdown "Mobile"
    And Enter correct contact number ""
    And User pause for 1000
    When Enter month of date for start date "17"
    And Enter day of date for start date "04"
    And Enter year of date for start date "2026"
    And User pause for 1000
    And Click on cancel button on sub contractor page
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"


  Scenario: Cancelling subcontractor creation
    When Admin clicks on add sub contractor button
    And Click on cancel button on sub contractor page
    Then Verify add subcontractor page is appeared
