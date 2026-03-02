
package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    private By contactLink = By.linkText("Contact");
    private By cartLink = By.id("cartur");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickContact() {
        wait.until(ExpectedConditions.elementToBeClickable(contactLink)).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public boolean productExists(String productName) {
        return driver.getPageSource().contains(productName);
    }
}