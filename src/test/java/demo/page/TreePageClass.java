package demo.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;


public class TreePageClass {

    
	public ElementsCollection expandIcons = Selenide.$$x("//*[@alt='RightCaretIcon']");
    
	public SelenideElement firstRow = Selenide.$x("//*[@data-testid='contractor-table-row-0']");
    
	public ElementsCollection rowsCommon = Selenide.$$x("//*[contains(@data-testid,'contractor-table-row-')]");
 

}