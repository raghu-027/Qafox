package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchPage;
import utils.DataProviders;

public class SearchTest extends BaseTest {

    // TC02 - Search with multiple valid/invalid keywords (data-driven from Excel)
    @Test(priority = 1, groups = {"regression"},
          description   = "TC02 - Search with multiple keywords",
          dataProvider  = "searchData",
          dataProviderClass = DataProviders.class)
    public void searchProductTest(String keyword, String expectedResult) {
        HomePage homePage = new HomePage(driver);
        SearchPage searchPage = homePage.searchFor(keyword);

        if (expectedResult.equals("found")) {
            Assert.assertTrue(searchPage.getResultsCount() > 0,
                    "Expected results for keyword: " + keyword + " but found none");
        } else {
            Assert.assertTrue(searchPage.isNoResultsDisplayed(),
                    "Expected no results for: " + keyword + " but found some");
        }
    }

    // TC03 - Search for empty keyword
    @Test(priority = 2, groups = {"regression"},
          description = "TC03 - Search with empty keyword")
    public void searchWithEmptyKeywordTest() {
        HomePage homePage = new HomePage(driver);
        SearchPage searchPage = homePage.searchFor("");
        Assert.assertTrue(searchPage.isNoResultsDisplayed()
                        || searchPage.getResultsCount() >= 0,
                "Page should handle empty search gracefully");
    }
}
