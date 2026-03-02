package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ContactPage extends BasePage {

    private By sendButton = By.xpath("//button[text()='Send message']");

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public void clickSendEmptyForm() {
        wait.until(ExpectedConditions.elementToBeClickable(sendButton)).click();
    }
}
