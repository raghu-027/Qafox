package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    By emailField    = By.id("input-email");
    By passwordField = By.id("input-password");
    By loginButton   = By.xpath("//input[@value='Login']");
    By errorMessage  = By.xpath("//div[contains(@class,'alert-danger')]");
    By logoutLink    = By.linkText("Logout");
    By myAccount     = By.xpath("//span[text()='My Account']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
                .sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage))
                .getText();
    }

    public boolean isLoggedIn() {
        return driver.getCurrentUrl().contains("account");
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccount)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
