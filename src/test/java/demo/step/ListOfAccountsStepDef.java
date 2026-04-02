package demo.step;


import demo.new_helper.SelenideElementActions;
import demo.new_util.Config;
import demo.new_util.SideBar;
import demo.page.AccountsPage;
import demo.page.AdministrationPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.Cookie;
import com.codeborne.selenide.Selenide;
import java.time.Duration;
import java.util.Set;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static demo.steps.common.CommonStepDef.waitForLoadingSpinnerToDisappear;

public class ListOfAccountsStepDef {
    SideBar sideBar = new SideBar();
    AccountsPage accountsPage = new AccountsPage();
    AdministrationPage administrationPage = new AdministrationPage();
    SelenideElementActions actions = new SelenideElementActions();

    @Given("Click on account management button")
    public void click_on_account_management_button() {
        actions.click(administrationPage.accountManagementButton.shouldBe(clickable, Duration.ofSeconds(20)));
    }

    @Given("Click on accounts button")
    public void click_on_accounts_button() {
        actions.click(administrationPage.accountsButton.shouldBe(clickable, Duration.ofSeconds(20)));
    }
    
    @When("enable the feature")
    public void enable_the_feature() {
        com.codeborne.selenide.WebDriverRunner.getWebDriver().manage().deleteCookieNamed("FeatureFlags0");
        String key = Config.getProperty("FEATURE_FLAG");
        Cookie cookie = new Cookie.Builder("FeatureFlags0", key)
                .domain(".ctitechnology.com")
                .path("/")
                .isSecure(true)
                .build();
        com.codeborne.selenide.WebDriverRunner.getWebDriver().manage().addCookie(cookie);
        Set<Cookie> cookies = com.codeborne.selenide.WebDriverRunner.getWebDriver().manage().getCookies();
        System.out.println(cookies);
        Selenide.sleep(1000);
    }
    
    @When("User refresh page")
    public void user_refresh_page() {
        Selenide.refresh();
    }
    
    @When("Expend {string} on side bar button")
    public void expend_on_side_bar_button(String expend) {
        sideBar.expendButtons(expend);
    }
    
    @Given("Click on {string} on side bar button")
    public void click_on_on_side_bar_button(String button) {
        sideBar.buttonClick(button);
    }
    
    @When("Admin enters value on search {string} on entities page")
    public void admin_enters_value_on_search_on_entities_page(String value) {

        actions.input(accountsPage.quickSearchInputBox.shouldBe(visible, Duration.ofSeconds(15)), value);
    }
    
    @When("Select on client account")
    public void select_on_client_account() {
        actions.click(accountsPage.listOfAccountNameLink.get(0).shouldBe(clickable, Duration.ofSeconds(15)));
        waitForLoadingSpinnerToDisappear();
    }
    
    @When("Click on {string} button nav bar on client accounts")
    public void click_on_button_nav_bar_on_client_accounts(String button) {
        sideBar.navBarOnClient(button);
    }


 
}