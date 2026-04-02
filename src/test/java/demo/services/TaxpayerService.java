package demo.services;

import demo.new_helper.SelenideElementActions;
import demo.new_page.common.PageElements;
import demo.new_util.ProjectIdValue;
import demo.page.AdministrationPage;
import demo.page.ContractorPage;
import demo.page.CreateProjectPage;
import demo.page.CreateTaxPayerPage;
import demo.step.CreateTaxPayerStepDef;
import demo.step.ListOfAccountsStepDef;
import demo.step.*;
import net.datafaker.Faker;
import org.openqa.selenium.devtools.v127.page.Page;


import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;

public class TaxpayerService {
    private final CreateTaxPayerStepDef createTaxPayerStepDef;
    private final ListOfAccountsStepDef listOfAccountsStepDef;
    private final LoginStepDef loginStepDef;
    CreateTaxPayerPage page = new CreateTaxPayerPage();
    PageElements pageElements = new PageElements();
    ContractorPage contractorPage = new ContractorPage();
    SelenideElementActions actions = new SelenideElementActions();
    Faker faker = new Faker();

    String fullName;
    String contactNumber;
    String  website;
    public TaxpayerService(CreateTaxPayerStepDef createTaxPayerStepDef, ListOfAccountsStepDef  listOfAccountsStepDef, LoginStepDef loginStepDef) {
        this.createTaxPayerStepDef = createTaxPayerStepDef;
        this.listOfAccountsStepDef = listOfAccountsStepDef;
        this.loginStepDef = loginStepDef;
    }

    public void loginForList() {
        loginStepDef.userIsOnTheLoginPageOfTaxBeaconSystem();
        loginStepDef.click_on_login_button();
        loginStepDef.click_on_Tax_beacon_login_button();
        loginStepDef. enter_correct_username();
        loginStepDef. enter_correct_password();
        loginStepDef. click_on_submit_button();
        loginStepDef.click_on_yes_button();
    }


    public  void getAccount(){
        listOfAccountsStepDef.click_on_account_management_button();
        listOfAccountsStepDef.enable_the_feature();
        listOfAccountsStepDef.user_refresh_page();
        listOfAccountsStepDef.expend_on_side_bar_button("Account Management");
        listOfAccountsStepDef.click_on_on_side_bar_button("Accounts");
        listOfAccountsStepDef. admin_enters_value_on_search_on_entities_page("Automation Testing");
        listOfAccountsStepDef.select_on_client_account();
        listOfAccountsStepDef.click_on_button_nav_bar_on_client_accounts("Projects");
    }

    public void getProjectDetails() {
        createTaxPayerStepDef.admin_enters_project_value_on_search_on_projects_page();
        createTaxPayerStepDef.Click_on_the_searched_project();
    }

    public  void taxpayerMenu(){
        createTaxPayerStepDef.Click_on_taxpayer_submenu();
    }

    public void createMultipleTaxpayer(){
        createTaxPayerStepDef.click_on_Add_Tax_Payer();
        createTaxPayerStepDef.click_on_Type_drop_down();
        createTaxPayerStepDef.select_value_from_dropdown("Entity");
        createTaxPayerStepDef.click_on_Time_zone_dropdown();
        createTaxPayerStepDef.select_value_from_dropdown("Eastern Time (EDT/EST) GMT-5");
        enter_First_name("");
        createTaxPayerStepDef.click_on_phone_drop_down();
        createTaxPayerStepDef.select_value_from_dropdown("Mobile");
        enter_correct_contact_number("(930) 235-8294");
        createTaxPayerStepDef.enter_correct_Address("3421 Polley Dr San Marcos, California(CA)");
        select_value(1);
        enter_website_input_box("");
        createTaxPayerStepDef. click_on_create_button();
        createTaxPayerStepDef.verify_created_project_id_starts_with("PC");
    }

    public void createSingleTaxpayer(){
        createTaxPayerStepDef.click_on_Type_drop_down();
        createTaxPayerStepDef.select_value_from_dropdown("Entity");
        createTaxPayerStepDef.click_on_Time_zone_dropdown();
        createTaxPayerStepDef.select_value_from_dropdown("Eastern Time (EDT/EST) GMT-5");
        enter_First_name("");
        createTaxPayerStepDef.click_on_phone_drop_down();
        createTaxPayerStepDef.select_value_from_dropdown("Mobile");
        enter_correct_contact_number("(930) 235-8294");
        createTaxPayerStepDef.enter_correct_Address("3421 Polley Dr San Marcos, California(CA)");
        select_value(1);
        enter_website_input_box("");
        createTaxPayerStepDef. click_on_create_button();
        createTaxPayerStepDef.verify_created_project_id_starts_with("PC");
    }

    public void enter_First_name(String string){
        actions.input(page.fullName.shouldBe(visible, Duration.ofSeconds(15)),faker.name().firstName());
        fullName = page.fullName.getAttribute("value");
    }

    public void enter_correct_contact_number(String string) {
        actions.input(page.number.shouldBe(visible, Duration.ofSeconds(15)),string);
        contactNumber = page.number.getAttribute("value");
    }

    public void select_value(Integer int1) {
        actions.click(pageElements.addressdropDownValues.get(int1).shouldBe(clickable, Duration.ofSeconds(15)));
    }

    public void enter_website_input_box(String value) {
        String urlValue = "";
        if(value.equalsIgnoreCase("https://www.linkedin.com/")){
            urlValue = value;
        }else {
            urlValue = "https://" + faker.company().url();
        }
        actions.input(contractorPage.websiteInputBox.shouldBe(visible, Duration.ofSeconds(15)), urlValue);
        website = contractorPage.websiteInputBox.getAttribute("value");
    }

    public void backToListOfTaxpayers(){
        actions.click(page.backToTaxpayerList.shouldBe(visible, Duration.ofSeconds(15)));
    }

    public int getTaxpayerCount(){
        // Multiple taxpayers in table view
        System.out.println(page.taxpayerTableRowCount.size());
        if (!page.taxpayerTableRowCount.isEmpty()) {
            System.out.println(page.taxpayerTableRowCount.size());
            return page.taxpayerTableRowCount.size();
        }else {
            // No taxpayer present
            return 0;
        }

    }

}

