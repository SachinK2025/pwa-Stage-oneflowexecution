package demo.step;

import com.codeborne.selenide.Condition;
import demo.new_helper.SelenideElementActions;
import demo.page.ContractorPage;
import demo.page.CreateTaxPayerPage;
import demo.page.DashboardPage;
import demo.page.UsersPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

public class ListOfContractorsStepDef {
    ContractorPage contractorPage = new ContractorPage();
    SelenideElementActions actions = new SelenideElementActions();
    UsersPage usersPage = new UsersPage();
    CreateTaxPayerPage page = new CreateTaxPayerPage();

    @When("Admin clicks on contractors submenu option")
    public void Admin_clicks_on_contractors_submenu_option() throws InterruptedException {
        actions.click(contractorPage.contractorsTab.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @When("User Click on full view")
    public void User_Click_on_full_view() throws InterruptedException {
        actions.click(contractorPage.fullView.shouldBe(visible, Duration.ofSeconds(15)));
    }

    @Then("Then Verify that the contractor section is fully visible")
    public void Verify_that_the_contractor_section_is_fully_visible() throws InterruptedException {
        Assertions.assertFalse(contractorPage.clientText.isDisplayed());
        contractorPage.compactView.shouldBe(visible, Duration.ofSeconds(15));
        Assertions.assertTrue(contractorPage.compactView.isDisplayed());
    }

    @When("User clicks on {string} button")
    public void user_clicks_on_button(String buttonName) {
        if (buttonName.equalsIgnoreCase("Collapse All")) {
            contractorPage.collapseAllButton.shouldBe(Condition.enabled).click();
        } else if (buttonName.equalsIgnoreCase("Expand All")) {
            contractorPage.expandAllButton.shouldBe(Condition.enabled).click();
        }
    }

    @Then("Only L0 level rows should be visible")
    public void only_l0_level_rows_should_be_visible() {
        // Wait until table updates
        contractorPage.l0Rows.first().shouldBe(Condition.visible);

        int visibleCount = contractorPage.allRows.filter(Condition.visible).size();
        int l0Count = contractorPage.l0Rows.size();

        Assertions.assertEquals(l0Count, visibleCount,
                "Expected only L0 rows visible but found " + visibleCount + " rows visible.");
    }

    @Then("All levels should be visible")
    public void all_levels_should_be_visible() {
        // Wait until table updates
        contractorPage.allRows.first().shouldBe(Condition.visible);

        int visibleCount = contractorPage.allRows.filter(Condition.visible).size();
        int totalCount = contractorPage.allRows.size();

        Assertions.assertEquals(totalCount, visibleCount,
                "Expected all rows to be visible but found only " + visibleCount);
    }
}
