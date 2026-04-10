package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchPage {
    WebDriver driver;
    WebDriverWait wait;

    By productResults = By.cssSelector(".product-thumb");
    By noResultsMsg   = By.cssSelector("#content p");
    By firstProduct   = By.cssSelector(".product-thumb h4 a");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getResultsCount() {
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productResults));
            List<WebElement> results = driver.findElements(productResults);
            return results.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public String getNoResultsMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(noResultsMsg))
                .getText();
    }

    public ProductPage clickFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        return new ProductPage(driver);
    }

    public boolean isNoResultsDisplayed() {
        return getNoResultsMessage().contains("There is no product");
    }
}
