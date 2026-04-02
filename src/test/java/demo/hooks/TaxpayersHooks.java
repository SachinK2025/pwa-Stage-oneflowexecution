package demo.hooks;

import com.codeborne.selenide.Selenide;
import demo.new_util.RetryUtils;
import demo.services.LoginService;
import demo.services.TaxpayerService;
import demo.step.CreateTaxPayerStepDef;
import demo.step.ListOfAccountsStepDef;
import demo.step.LoginStepDef;
import io.cucumber.java.Before;

public class TaxpayersHooks {
    private final LoginService loginService = new LoginService();
    private final CreateTaxPayerStepDef createTaxPayerStepDef = new CreateTaxPayerStepDef();
    private final ListOfAccountsStepDef listOfAccountsStepDef = new ListOfAccountsStepDef();
    private final LoginStepDef loginStepDef = new LoginStepDef();
    private final TaxpayerService taxpayerService = new TaxpayerService(createTaxPayerStepDef, listOfAccountsStepDef, loginStepDef);

    @Before("@createAtLeastPredefinedTenTaxpayers")
    public void beforeCreateAtLeastPredefinedTenTaxpayers() {
           System.out.println("Before Create Taxpayer Step Def Hook access");
           taxpayerService.loginForList();
           taxpayerService.getAccount();
           taxpayerService.getProjectDetails();
           taxpayerService.taxpayerMenu();
           Selenide.sleep(2000);

        try {
            RetryUtils.retry(() -> {

                int taxpayerCount = taxpayerService.getTaxpayerCount();
                System.out.printf("Current account count: %d%n", taxpayerCount);

                while (taxpayerCount < 10) {
                    try {
                        taxpayerService.createMultipleTaxpayer();
                        taxpayerService.backToListOfTaxpayers();
                        taxpayerCount = taxpayerService.getTaxpayerCount();
                        System.out.printf("Taxpayer count updated to: %d%n", taxpayerCount);
                    } catch (Throwable innerEx) {
                        System.err.printf("Error while creating or counting accounts: %s%n", innerEx.getMessage());
                        innerEx.printStackTrace();
                        Selenide.closeWebDriver();
                        throw new RuntimeException("Error occurred inside the while loop during taxpayer creation. Retrying...", innerEx);
                    }
                }

                return true;

            }, "Ensure at least 10 predefined taxpayer exist");

        } catch (Throwable ex) {
            System.err.printf("Error in retry logic: %s%n", ex.getMessage());
            ex.printStackTrace();
            Selenide.closeWebDriver();

        } finally {
            System.out.println("Closing WebDriver...");
            //Selenide.closeWebDriver();
        }
    }

}
