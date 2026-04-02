package demo.page;


import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class NotePage {

    public SelenideElement expendIcon = Selenide.$x("(//*[@class='size-6 '])[1]");

    public SelenideElement createNoteButton = Selenide.$x("(//p[contains(text(),'create note')])");

    public SelenideElement title = Selenide.$x("//textarea[@placeholder='title']");

    public SelenideElement textArea = Selenide.$x("//form[contains(@id, 'create-note-form') or contains(@id, 'edit-note')]//div[@contenteditable='true']");

    public SelenideElement saveButton = Selenide.$x("(//button[@type='submit'])");

    public SelenideElement cancelButton = Selenide.$x("(//button[@form='create-note-form' or contains(@form, 'edit-note')] )[2]");

    public SelenideElement header = Selenide.$x("//article[contains(@data-testid, 'notes')]//header");

    public ElementsCollection titleValue = Selenide.$$x("(//ul/li/article/header/p)");

    public SelenideElement textareaValue = Selenide.$x("//ul/li/article/header/following::div/div/p");

    public SelenideElement ellipses = Selenide.$x("//article/header/p/following::button");

    public SelenideElement editButton = Selenide.$x("//p[contains(text(),'edit')]");

    public SelenideElement deleteButton = Selenide.$x("//li/p[contains(text(),'delete')]");

    public SelenideElement confirmDeleteButton = Selenide.$x("//button[@data-testid='delete-button']");

    public SelenideElement confirmCancelButton = Selenide.$x("//button[@data-testid='cancel-button']");

    public SelenideElement confirmText = Selenide.$x("(//div[@data-testid='delete-note-modal-content'])/div/p");

    public SelenideElement valueDropDownFilter = Selenide.$x("(//div[@data-testid='select-wrapper'])[3]");

    public ElementsCollection listOfCheckboxes = Selenide.$$x("//input[@type='checkbox']");

    public SelenideElement confirmOnCreation = Selenide.$x("//button[@data-testid='unsaved-data-continue']");

    public SelenideElement discardOnCreation = Selenide.$x("//button[@data-testid='unsaved-data-discard']");

    public SelenideElement popUpMessageOnCreation = Selenide.$x("//div[@data-testid='unsaved-data-modal-content']/div/p");

}
