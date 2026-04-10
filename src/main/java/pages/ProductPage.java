package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;

    By addToCartButton   = By.id("button-cart");
    By successAlert      = By.cssSelector("div.alert.alert-success");
    By cartQuantityBadge = By.cssSelector("#cart-total");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public String getSuccessMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successAlert))
                .getText();
    }

    public String getCartBadgeText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartQuantityBadge))
                .getText();
    }
}
