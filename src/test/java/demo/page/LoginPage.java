package demo.page;


import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class LoginPage {

    public SelenideElement logInToTaxBeaconLabel = Selenide.$x("//h1[@class='text-2xl font-bold text-secondary']");

    public SelenideElement logInButton = Selenide.$x("//button[@data-testid='login-button']");

    public SelenideElement mCusernameInputBox = Selenide.$x("//input[@type='email']");

    public SelenideElement mCusernameNextButton = Selenide.$x("//input[@id='idSIButton9']");

    public SelenideElement mCpasswordInputBox = Selenide.$x("//input[@type='password']");

    public SelenideElement mCSignInButton = Selenide.$x("//input[@type='submit']");

    public SelenideElement mCYesButton = Selenide.$x("//input[@id='idSIButton9']");

    public SelenideElement mCNextButton = Selenide.$x("//input[@id='idSubmit_ProofUp_Redirect']");

    public SelenideElement secureNextButton = Selenide.$x("//button[@class='ms-Button ms-Button--primary root-157']");

    public SelenideElement authNextButton = Selenide.$x("//button[@class='ms-Button ms-Button--primary root-157']");

    public SelenideElement skipForForTeenDays = Selenide.$x("(//div[@class='form-group']/a)[1]");

    public SelenideElement microsoftLabel = Selenide.$x("//img[@class='logo']");

    public SelenideElement mCUsernameErrorMessage = Selenide.$x("//div[@id='usernameError']");

    public SelenideElement mCPasswordErrorMessage = Selenide.$x("//div[@id='passwordError']");

    public SelenideElement emailInputBox = Selenide.$x("//input[@id='signInName']");

    public SelenideElement passwordInputBox = Selenide.$x("//input[@id='password']");

    public SelenideElement signInButton = Selenide.$x("//button[@id='AzureADCommonExchange']");

    public SelenideElement signInButtonTenant = Selenide.$x("//button[@id='next']");

}
