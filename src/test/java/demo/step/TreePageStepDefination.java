package demo.step;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static com.codeborne.selenide.Condition.visible;
import com.codeborne.selenide.SelenideElement;
import demo.page.TreePageClass;
import io.cucumber.java.en.When;

public class TreePageStepDefination {

    TreePageClass treePage = new TreePageClass();

    @When("Admin expands row {string} to view the tree structure")
    public void expandTreeNodeByName(String rowName) {
        while (true) {
            boolean found = false;

            for (SelenideElement row : treePage.rowsCommon) {
                try {
                    String name = row.findElement(By.xpath(".//td[contains(@class,'truncate')][2]")).getText().trim();
                    if (name.equalsIgnoreCase(rowName)) {
                        List<WebElement> rightCarets = row.findElements(By.xpath(".//*[@alt='RightCaretIcon']"));

                        if (!rightCarets.isEmpty()) {
                            rightCarets.get(0).click();
                            row.$("[alt='DownCaretIcon']").shouldBe(visible, Duration.ofSeconds(5));
                            Thread.sleep(500);
                        }

                        String nextName = getNextRowNameAfter(row);
                        if (nextName != null) {
                            expandTreeNodeByName(nextName);  
                        }

                        found = true;
                        break;
                    }
                } catch (Exception e) {
                    System.out.println("Error processing row: " + e.getMessage());
                }
            }

            if (!found) {
                break; 
            } else {
                break; 
            }
        }
    }

    private String getNextRowNameAfter(SelenideElement currentRow) {
        boolean found = false;

        for (SelenideElement row : treePage.rowsCommon) {
            if (found) {
                try {
                    return row.findElement(By.xpath(".//td[contains(@class,'truncate')][2]")).getText().trim();
                } catch (Exception e) {
                    return null;
                }
            }
            if (row.equals(currentRow)) {
                found = true;
            }
        }
        return null;
    }

    	
    }
    	
      
            

    


  

