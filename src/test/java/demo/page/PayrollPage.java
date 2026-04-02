package demo.page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class PayrollPage {

    public SelenideElement payrollSideMenubutton = Selenide.$x("//*[text()='Payroll']");

    public  SelenideElement contractorDropDown = Selenide.$x("//p[text()='please select...']");

    public SelenideElement dropdownValue = Selenide.$x("//span[text()='A1 Building Solutions, Inc.']");

}
