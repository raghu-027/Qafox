package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    By cartButton      = By.id("cart");
    By cartItems       = By.cssSelector("#cart-dropdown tbody tr");
    By removeButtons   = By.cssSelector(".btn.btn-danger");
    By emptyCartMsg    = By.cssSelector("#cart-dropdown p");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartButton)).click();
    }

    public int getCartItemCount() {
        openCart();
        List<WebElement> items = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(cartItems));
        return items.size();
    }

    public void removeFirstItem() {
        openCart();
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(removeButtons));
        if (!buttons.isEmpty()) buttons.get(0).click();
    }

    public boolean isCartEmpty() {
        openCart();
        try {
            String msg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(emptyCartMsg))
                    .getText();
            return msg.contains("Your shopping cart is empty");
        } catch (Exception e) {
            return false;
        }
    }
}
