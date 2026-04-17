@FullRegressions @CreateApprenticeProgram  #@OnlyThis
Feature: Apprentice Program functionality

  Background:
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
    #When Admin enters value on search "One Flow Execution" on entities page
    #QA Admin Account
    When Admin enters value on search "Automation Testing" on entities page
    #stage
    When User pause for 1000
    When Select on client account
    When Click on "Projects" button nav bar on client accounts
    #Given Admin enters project value on search "P0000326" on projects page
      #QA env given project  P0000326
    Given Admin enters project value on search "P0000080" on projects page
    #stage env given project  P0000080
    And Click on the searched project
    When Admin clicks on Apprentice Program submenu option
    And User pause for 1000
    Then the Add Apprentice Program button should be displayed
    And User pause for 1000


  Scenario: User open Add Apprentice Program form
    When user clicks on Add Apprentice Program Button
    Then the Add Apprentice Program form should be displayed


  Scenario: User should be able to verify labels for creating Apprentice Program
    When user clicks on Add Apprentice Program Button
    Then apprentice program details page has label
      | locator            | value              |
      | Program/Union Name | Program/Union Name |
      | Workgroup          | Workgroup          |
      | county             | County             |
      | Effective Date     | Effective Date     |
      | end date           | End Date           |
      | Apprentice Ratio   | Apprentice Ratio   |
      | File Upload        | File Upload        |
    Then Verify Create button is on add apprentice program page
    Then Verify Cancel button is on add apprentice program page

  Scenario: User should be able to create a apprentice program
    When user clicks on Add Apprentice Program Button
    And Enter "" ProgramUnion name input box
    And Click on Workgroup dropdown
    And Select 0 value from "Workgroup" field
    And Click on "county" dropdown
    And Select 0 value from "county" field
    And Enter effective Month "01"
    And Enter effective day "02"
    And Enter effective year "2025"
    And Enter End Month "12"
    And Enter End day "31"
    And Enter End year "2025"
    And Enter "" apprebtice ratio
    And Click on Browse button
    Then Verify file is uploaded
    And Click on create button
    When User pause for 1000
    Then Verify apprentice program is created


  Scenario: User should be able to fill data and cancel an apprentice program
    When user clicks on Add Apprentice Program Button
    And Enter "" ProgramUnion name input box
    And Click on Workgroup dropdown
    And Select 0 value from "Workgroup" field
    And Click on "county" dropdown
    And Select 0 value from "county" field
    And Enter effective Month "01"
    And Enter effective day "02"
    And Enter effective year "2024"
    And Enter End Month "12"
    And Enter End day "31"
    And Enter End year "2025"
    And Enter "" apprebtice ratio
    And Click on Browse button
    Then Verify file is uploaded
    And Click on cancel button
    Then Verify unsave data popup
    And Click on pop up yes button
    Then Apprentice program form should be close without save


  Scenario: User should be able to open and cancel an apprentice program
    When user clicks on Add Apprentice Program Button
    And Click on cancel button
    Then Apprentice program form should be close without save


  Scenario: User should be able to create without fill data on apprentice program
    When user clicks on Add Apprentice Program Button
    And Enter "" ProgramUnion name input box
    And Click on create button
    When User pause for 1000
    Then Verify empty required field
      | index | value                                                                                                          |
      | 0     | Required field                                                                                                 |
      | 1     | This field is required. It should be in the form of 'numerator:denominator', and both values must be non-zero. |
    Then Verify empty date field
      | index | value          |
      | 0     | Required field |
      | 1     | Required field |


  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When user clicks on Add Apprentice Program Button
    And Enter "" ProgramUnion name input box
    And Click on "Workgroup" dropdown
    And Click on cancel button
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"

  # Created Apprentice level senario

  Scenario: User should be able to verify labels for creating Apprentice level
    When Select Apprentice Program Id
    And Select "Apprentice Levels" tab
    Then Verify page details has label "Level Name 1 - [%]"


  Scenario: Creating and filling apprentice level in the Apprentice Program
    When Select Apprentice Program Id
    And Select "Apprentice Levels" tab
    When Enter "" apprentice level
    When Enter "" level percentage
    And Click on create button on Apprentice level page
    And User pause for 1000
    Then Verify Apprentice level is created

  # Created fringe benefit name senario
  #@OnlyThis
  Scenario: User should be able to verify labels for creating Fringe Benefit Name
    When Select Apprentice Program Id
    And Select "Fringe Benefits" tab
    Then Verify page details has label "Fringe Benefit Name 1"

  #@Testings
  #@OnlyThis
  Scenario: Creating and filling Fringe Benefit Name in the Apprentice Program
    When Select Apprentice Program Id
    And Select "Fringe Benefits" tab
    When Enter "" Fringe Benefit Name
    And Click on create button on Fringe Benefit Name page
    When User pause for 1000
    Then Verify Fringe Benefit Name is created
    When User pause for 2000

  # Create wage

  Scenario: User should be able to verify UI component on wages
    When Select Apprentice Program Id
    And Select "Wages" tab
    Then Verify user is on the wages tab
    And heading should be "Journeyman And Others" and "Apprentice"
    And No job title are created, "No items to display" message should appear

  #@Testings
  #@OnlyThis
  Scenario: User should be able to verify labels of add job title
    When Select Apprentice Program Id
    And Select "Wages" tab
    And Click on "Add Job Title" buttons
    Then Add job title details page has label
      | locator   | value     |
      | Job Title | Job Title |
      | Wage Rate | Wage Rate |
      | total     | Total     |
    When User pause for 1000
    Then Verify Add button is on add job title page
    Then Verify Cancel button is on add job title page

  #need to change logic
  #@Testings
  @Testq
  Scenario: Adding Job Title
    When Select Apprentice Program Id
    And Select "Wages" tab
    And Click on "Add Job Title" buttons
    Then Verify Add job title side panel
    When Click on wage "Job Title" dropdown
    And Select 0 value from "Job Title" dropdown
    When User pause for 2000
    When Click on wage "Work Classification" dropdown
    When User pause for 1000
    And Select 0 value from "Work Classification"
    When User pause for 1000
  # And Enter journeyman and others wage rate
  #When User pause for 1000
    And Enter journeyman and others fringe rate
    When User pause for 1000
    Then Verify total value
    When User pause for 1000
    When Click on Add button
    When User pause for 1000
    Then Verify Job title is created
    When User pause for 2000


   #@Testq
     Scenario: verify Delete title heading message and button
     When Select Apprentice Program Id
     And Select "Wages" tab
     When User pause for 1000
     When Click on delete buttun
     Then verify pop up message "You are going to delete this Job Title. Proceed? Confirming the action will delete the Apprentice Program object from the system."


  @Testq #@OnlyThis
    Scenario: Delete add job title
      When Select Apprentice Program Id
      And Select "Wages" tab
      When User pause for 1000
      When Click on delete buttun
      Then Verify Job title should be deleted


  Scenario: Upload Files button display
    When Select Apprentice Program Id
    And Select "Primary Info" tab
    Then The Upload Files button should be displayed


  Scenario: User should be able to verify labels for Upload Document
    When Select Apprentice Program Id
    And Select "Primary Info" tab
    And Click on "upload files" buttons
    Then Upload Document details page has browser button
    Then Verify Upload button is on Upload Apprentice page
    Then Verify Cancel button is on Upload Apprentice page

  #@OnlyThis
  Scenario: File Upload
    When Select Apprentice Program Id
    And Select "Primary Info" tab
    And Click on "upload files" buttons
    Then Verify Upload Document title side panel
    And Click on Browse button
    Then Verify file is uploaded
    And Click on create button
    Then Verify File is uploaded


  Scenario: User should be able to upload file and cancel upload document
    When Select Apprentice Program Id
    And Select "Primary Info" tab
    And Click on "upload files" buttons
    And Click on Browse button
    Then Verify file is uploaded
    And Click on cancel button
    Then Verify unsave data popup
    And Click on pop up yes button
    Then Upload document should be close without save


  Scenario: User should be able to open and cancel an upload document
    When Select Apprentice Program Id
    And Select "Primary Info" tab
    And Click on "upload files" buttons
    And Click on cancel button
    Then Upload document should be close without save


  Scenario: Cancelling with unsaved data - confirmation error pop-up
    When Select Apprentice Program Id
    And Select "Primary Info" tab
    And Click on "upload files" buttons
    And Click on Browse button
    And Click on cancel button
    Then Verify confirmation "Yes" button is on pop up
    Then Verify discard "No" button is on pop up
    Then The confirmation pop-up about unsaved data is shown on association: "are you sure you want to discard changes?"


