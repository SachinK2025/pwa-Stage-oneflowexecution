package demo.new_page.common;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class UnsavedDataPopUp {

    public SelenideElement popUpUnsavedDataContinueButton =
            Selenide.$x("//button[@data-testid='unsaved-data-continue']");
}
