package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private By deleteButton = By.linkText("Delete");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDeleteButtonPresent() {
        return driver.findElements(deleteButton).size() > 0;
    }
}