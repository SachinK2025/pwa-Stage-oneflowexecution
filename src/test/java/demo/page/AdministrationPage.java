package demo.page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class AdministrationPage {

    public SelenideElement administrationButton = Selenide.$x("//button[@data-testid='administration-section-chevron-button']");

    public SelenideElement administrationButtonText = Selenide.$x("//p[contains(text(), 'administration')]");

    public SelenideElement userButton = Selenide.$x("//a[@data-testid='subItem-users']");

    public SelenideElement rolesButton = Selenide.$x("//a[@data-testid='subItem-roles']");

    public SelenideElement organizationButton = Selenide.$x("//button[@data-testid='organization-section-chevron-button']");

    public SelenideElement teamsButton = Selenide.$x("//a[@data-testid='subItem-teams']");

    public SelenideElement departmentButton = Selenide.$x("//a[@data-testid='subItem-departments']");

    public SelenideElement divisionButton = Selenide.$x("//a[@data-testid='subItem-divisions']");

    public SelenideElement serviceAreaButton = Selenide.$x("//a[@data-testid='subItem-serviceAreas']");

    public SelenideElement jobTitleButton = Selenide.$x("//a[@data-testid='subItem-jobTitles']");

    public SelenideElement programsButton = Selenide.$x("//a[@data-testid='subItem-programs']");

    public SelenideElement programsButtonOnAdmin = Selenide.$x("//a[@data-testid='subItem-programs']");

    public SelenideElement accountManagementButton = Selenide.$x("//button[@data-testid='accountManagement-section-chevron-button']");

    public SelenideElement accountsExpendButton = Selenide.$x("//button[@data-testid='accounts-section-chevron-button']");

    public SelenideElement accountsButton = Selenide.$x("//a[@data-testid='subItem-accounts']");

    public SelenideElement contactsButton = Selenide.$x("//a[@data-testid='subItem-contacts']");

    public SelenideElement prospectButton = Selenide.$x("//button[@data-testid='prospects-section-chevron-button']");

    public SelenideElement clientProspectButton = Selenide.$x("//a[@data-testid='subItem-clientProspects']");

    public SelenideElement referralPartnersButton = Selenide.$x("(//a[@data-testid='subItem-referralPartners'])");

    public SelenideElement referralProspectsButton = Selenide.$x("//a[@data-testid='subItem-referralProspects']");

    public SelenideElement clientsButton = Selenide.$x("//a[@data-testid='subItem-clients']");

    public SelenideElement clientAccountsButton = Selenide.$x("//span[contains(text(), 'account details')]/../..");

    public SelenideElement clientContactsButton = Selenide.$x("//span[contains(text(), 'contacts')]/../..");

    public SelenideElement entitiesButton = Selenide.$x("//span[contains(text(), 'entities')]/../..");

    public SelenideElement locationsButton = Selenide.$x("//span[contains(text(), 'locations')]/../..");

    public SelenideElement documentsButton = Selenide.$x("//span[contains(text(), 'documents')]/../..");

    public SelenideElement opportunitiesButton = Selenide.$x("//p[contains(text(), 'opportunities')]/..");

    public SelenideElement agreementButton = Selenide.$x("//span[contains(text(), 'agreements')]/../..");

    public SelenideElement accountOpportunityButton = Selenide.$x("//span[contains(text(), 'opportunities')]/../..");

    public SelenideElement projectsButton = Selenide.$x("//span[contains(text(), 'projects')]/../..");

    public SelenideElement infoRequestButton = Selenide.$x("//span[contains(text(), 'RFI')]/../..");

    public SelenideElement requestedDocumentButton = Selenide.$x("//button[@data-testid='tab-documentTypes']");

    public SelenideElement filesButton = Selenide.$x("//button[@data-testid='tab-files']");

    public SelenideElement documentsTypeOnRequestDetails = Selenide.$x("//button[@data-testid='tab-documentTypes']");

    public SelenideElement filesOnRequestDetails = Selenide.$x("//button[@data-testid='tab-files']");

    public SelenideElement projectTeam = Selenide.$x("//button[@data-testid='tab-team']");

    public SelenideElement allProject = Selenide.$x("//a[@data-testid='subItem-projects']");

    public SelenideElement projectOverview = Selenide.$x("//p[text() ='project overview']");

    public SelenideElement businessBackground = Selenide.$x("//p[text() ='business background']");

    public SelenideElement projectMilestones = Selenide.$x("//p[text() ='project milestones']");

    public SelenideElement rfiTab = Selenide.$x("//p[text() ='RFI']");

    public SelenideElement tasksTab = Selenide.$x("//img[@alt ='TasksIcon']/parent::a");

    public SelenideElement documentsTab = Selenide.$x("//p[text() ='documents']");

    public SelenideElement projectKickOff = Selenide.$x("//span[text() ='Project Kick-off']");
    public SelenideElement projectManagement = Selenide.$x("//span[text() ='Project Management']");
    public SelenideElement projectPlanning = Selenide.$x("//span[text() ='Project Planning']");
    public SelenideElement projectMilestoneTabs(String name){
        return Selenide.$x("//span[text() ='"+ name +"']");
    }
    public SelenideElement confirmQRATabs(String name){
        return Selenide.$x("//p[text() ='"+ name +"']");
    }

    public SelenideElement creditUtilization = Selenide.$x("//p[text() ='credit utilization']");

    public SelenideElement assessment = Selenide.$x("//p[text() ='assessment']");

    public SelenideElement methodology = Selenide.$x("//p[text() ='methodology']");

    public SelenideElement salesIntake = Selenide.$x("//p[text() ='sales intake']");

    public SelenideElement workPlan = Selenide.$x("//p[text() ='workplan']");

    public SelenideElement tasks = Selenide.$x("//p[text() ='tasks']");

    public SelenideElement documentsMilestone = Selenide.$x("//span[text() ='Documents']");

    public SelenideElement backgroundTab = Selenide.$x("//p[text()='background']/..");

    public SelenideElement taxInfoTab = Selenide.$x("//p[text()='tax information']/..");

    public SelenideElement w2FormsTab = Selenide.$x("//a[contains(@href,'w2form')]");

}