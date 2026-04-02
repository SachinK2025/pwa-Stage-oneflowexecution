package demo.page;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class SupportingSitePage {

    public SelenideElement addSupportingSiteButton = Selenide.$x("//*[text()='Add Supporting Site']");

    public SelenideElement headerOfSupportingDetails = Selenide.$x("//span[@title='Supporting Site']");

    public SelenideElement facilityNameLabel = Selenide.$x("//span[text()='Facility Name' and contains(@class, '*')]");

    public SelenideElement facilityNameField = Selenide.$x("//input[@data-testid='facilityName']");

    public SelenideElement qualifiedFacilityField = Selenide.$x("//span[contains(text(),'Qualified Facility Name')]/ancestor::div[1]/following-sibling::div//div[@data-testid='select-wrapper']");

    public SelenideElement countyFieldValue = Selenide.$x("(//*[contains(@class,'text-inherit font-normal whitespace-break-spaces break-')])[1]");

    public SelenideElement constructionFieldValue = Selenide.$x("(//*[contains(@class,'text-inherit font-normal whitespace-break-spaces break-')])[2]");

    public SelenideElement supportingFacilityIDValue = Selenide.$x("//span[text()='Qualified Facility Name']/../following::div/span");

    public static boolean isDate(String text) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        sdf.setLenient(false);
        try {
            sdf.parse(text);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static boolean isString(String text) {
        return !isDate(text);
    }

}