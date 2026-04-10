package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    WebDriver driver;
    WebDriverWait wait;

    By firstnameField  = By.id("input-firstname");
    By lastnameField   = By.id("input-lastname");
    By emailField      = By.id("input-email");
    By telephoneField  = By.id("input-telephone");
    By passwordField   = By.id("input-password");
    By confirmField    = By.id("input-confirm");
    By agreeCheckbox   = By.name("agree");
    By submitButton    = By.xpath("//input[@value='Continue']");
    By successHeading  = By.cssSelector("#content h1");
    By errorAlert      = By.cssSelector("div.alert-danger");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void register(String firstname, String lastname, String email,
                         String telephone, String password, String confirm) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstnameField))
                .sendKeys(firstname);
        driver.findElement(lastnameField).sendKeys(lastname);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(telephoneField).sendKeys(telephone);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmField).sendKeys(confirm);

        WebElement checkbox = driver.findElement(agreeCheckbox);
        if (!checkbox.isSelected()) checkbox.click();

        driver.findElement(submitButton).click();
    }

    public String getSuccessHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successHeading))
                .getText();
    }

    public boolean isRegistrationSuccessful() {
        return driver.getCurrentUrl().contains("success");
    }

    public String getErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorAlert))
                .getText();
    }
}
