package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class ClientPage {

    public SelenideElement clientButton = Selenide.$x("(//a[@data-testid='subItem-clients'])");

    public ElementsCollection listOfHeaderOfTable = Selenide.$$x("//tr[@data-testid='clients-table-header']/th");

    public SelenideElement clientAccountManagerHeaderOfTable = Selenide.$x("//tr[@data-testid='client-table-header']/th[2]");

    public SelenideElement cityHeaderOfTable = Selenide.$x("//tr[@data-testid='client-table-header']/th[3]");

    public ElementsCollection listOfClientAccountManager = Selenide.$$x("//td[@class='relative truncate border-b-[1px] border-border text-xs p-2'][2]");

    public ElementsCollection listOfCity = Selenide.$$x("//td[@class='relative truncate border-b-[1px] border-border text-xs p-2'][3]");

}