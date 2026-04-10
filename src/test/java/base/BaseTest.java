package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "https://tutorialsninja.com/demo";

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-extensions");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");

        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        driver = new ChromeDriver(options);

        ((JavascriptExecutor) driver).executeScript(
                "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        handleCloudflare();
    }

    private void handleCloudflare() {
        try {
            System.out.println("Navigating to " + BASE_URL + " and waiting for Cloudflare verification...");

            driver.get(BASE_URL);

            Thread.sleep(8000);

            JavascriptExecutor js = (JavascriptExecutor) driver;

            boolean isPageReady = (Boolean) js.executeScript(
                    "return (document.readyState === 'complete') && " +
                            "!document.title.includes('Just a moment') && " +
                            "!document.body.innerText.includes('Performing security verification');"
            );

            if (!isPageReady) {
                System.out.println("Cloudflare still verifying, waiting extra 5 seconds...");
                Thread.sleep(5000);
            }

            System.out.println("Cloudflare bypassed successfully!");
            System.out.println("Current Page Title: " + driver.getTitle());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Thread interrupted while handling Cloudflare");
        } catch (Exception e) {
            System.err.println("Error while handling Cloudflare: " + e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}