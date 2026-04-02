package demo.new_util;


import demo.new_helper.SelenideElementActions;
import demo.page.AdministrationPage;
import java.time.Duration;
import static com.codeborne.selenide.Condition.clickable;

public class SideBar {
    AdministrationPage administrationPage = new AdministrationPage();
    SelenideElementActions actions = new SelenideElementActions();

    public void buttonClick(String buttons) {
        switch (buttons) {
            case "Users" -> actions.click(administrationPage.userButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Roles" -> actions.click(administrationPage.rolesButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Division" -> actions.click(administrationPage.divisionButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Department" -> actions.click(administrationPage.departmentButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Service Area" -> actions.click(administrationPage.serviceAreaButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Teams" -> actions.click(administrationPage.teamsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Job Titles" -> actions.click(administrationPage.jobTitleButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Programs" -> actions.click(administrationPage.programsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Accounts" -> actions.click(administrationPage.accountsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Client Prospects" -> actions.click(administrationPage.clientProspectButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Referral Prospects" -> actions.click(administrationPage.referralProspectsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Clients" -> actions.click(administrationPage.clientsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Referral Partners" -> actions.click(administrationPage.referralPartnersButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Contacts" -> actions.click(administrationPage.contactsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Opportunities" -> actions.click(administrationPage.opportunitiesButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Projects" -> actions.click(administrationPage.allProject.shouldBe(clickable, Duration.ofSeconds(10)));
        }
    }

    public void expendButtons(String buttons) {
        switch (buttons) {
            case "Administration" -> actions.click(administrationPage.administrationButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Organization" -> actions.click(administrationPage.organizationButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Account Management" -> actions.click(administrationPage.accountManagementButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Accounts" -> actions.click(administrationPage.accountsExpendButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Prospects" -> actions.click(administrationPage.prospectButton.shouldBe(clickable, Duration.ofSeconds(10)));
        }
    }

    public void navBarOnClient(String buttons) {
        switch (buttons) {
            case "Accounts" -> actions.click(administrationPage.clientAccountsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Contacts" -> actions.click(administrationPage.clientContactsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Entities" -> actions.click(administrationPage.entitiesButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Locations" -> actions.click(administrationPage.locationsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Documents" -> actions.click(administrationPage.documentsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Agreement" -> actions.click(administrationPage.agreementButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Opportunity" -> actions.click(administrationPage.accountOpportunityButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Projects" -> actions.click(administrationPage.projectsButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Info Request" -> actions.click(administrationPage.infoRequestButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Documents Type" -> actions.click(administrationPage.requestedDocumentButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Files" -> actions.click(administrationPage.filesButton.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Documents Type on request details" -> actions.click(administrationPage.documentsTypeOnRequestDetails.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Files on request details" -> actions.click(administrationPage.filesOnRequestDetails.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Project Team" -> actions.click(administrationPage.projectTeam.shouldBe(clickable, Duration.ofSeconds(10)));
            case "W2-Forms" -> actions.click(administrationPage.w2FormsTab.shouldBe(clickable, Duration.ofSeconds(10)));
        }
    }

    public void navBarOnProjectDetails(String buttons) {
        switch (buttons) {
            case "Project Overview" -> actions.click(administrationPage.projectOverview.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Business Background" -> actions.click(administrationPage.businessBackground.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Project Milestones" -> actions.click(administrationPage.projectMilestones.shouldBe(clickable, Duration.ofSeconds(10)));
            case "RFI" -> actions.click(administrationPage.rfiTab.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Tasks" -> actions.click(administrationPage.tasksTab.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Documents" -> actions.click(administrationPage.documentsTab.shouldBe(clickable, Duration.ofSeconds(10)));
        }
    }

    public void milestonesOnProjectMilestonesTab(String buttons) {
        actions.click(administrationPage.projectMilestoneTabs(buttons).shouldBe(clickable, Duration.ofSeconds(10)));
    }



    public void tabsOnConfirmQRAMilestone(String buttons){
        actions.click(administrationPage.confirmQRATabs(buttons).shouldBe(clickable, Duration.ofSeconds(10)));
    }

  public void tabsOnProjectPlanningMilestone(String buttons) {
        switch (buttons) {
            case "Credit Utilization" -> actions.click(administrationPage.creditUtilization.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Assessment" -> actions.click(administrationPage.assessment.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Methodology" -> actions.click(administrationPage.methodology.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Sales Intake" -> actions.click(administrationPage.salesIntake.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Work Plan" -> actions.click(administrationPage.workPlan.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Tasks" -> actions.click(administrationPage.tasks.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Documents" -> actions.click(administrationPage.documentsMilestone.shouldBe(clickable, Duration.ofSeconds(10)));
        }
    }

    public void tabsOnBusinessBackground(String buttons) {
        switch (buttons) {
            case "Background" -> actions.click(administrationPage.backgroundTab.shouldBe(clickable, Duration.ofSeconds(10)));
            case "Tax Information" -> actions.click(administrationPage.taxInfoTab.shouldBe(clickable, Duration.ofSeconds(10)));
        }
    }


}
