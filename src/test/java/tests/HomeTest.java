package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomeTest extends BaseTest {

    // TC01 - Verify homepage title loads correctly
    @Test(priority = 1, groups = {"smoke"},
          description = "TC01 - Verify homepage title")
    public void verifyHomepageTitleTest() {
        HomePage homePage = new HomePage(driver);
        String title = homePage.getPageTitle();
        Assert.assertTrue(title.contains("Your Store"),
                "Homepage title mismatch. Actual: " + title);
    }
}
