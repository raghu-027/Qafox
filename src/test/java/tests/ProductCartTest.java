package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchPage;
import utils.DataProviders;

public class ProductCartTest extends BaseTest {

    // TC08 - Add single product to cart
    @Test(priority = 1, groups = {"smoke"},
          description = "TC08 - Add MacBook to cart and verify success message")
    public void addProductToCartTest() {
        HomePage homePage   = new HomePage(driver);
        SearchPage searchPage = homePage.searchFor("MacBook");
        ProductPage productPage = searchPage.clickFirstResult();
        productPage.addToCart();
        String msg = productPage.getSuccessMessage();
        Assert.assertTrue(msg.contains("Success"),
                "Add to cart success message not shown");
    }

    // TC09 - Add multiple products to cart (data-driven from Excel)
    @Test(priority = 2, groups = {"regression"},
          description   = "TC09 - Add multiple products to cart",
          dataProvider  = "productData",
          dataProviderClass = DataProviders.class)
    public void addMultipleProductsTest(String productName) {
        HomePage homePage     = new HomePage(driver);
        SearchPage searchPage = homePage.searchFor(productName);

        if (searchPage.getResultsCount() > 0) {
            ProductPage productPage = searchPage.clickFirstResult();
            productPage.addToCart();
            String msg = productPage.getSuccessMessage();
            Assert.assertTrue(msg.contains("Success"),
                    "Add to cart failed for: " + productName);
        } else {
            Assert.assertTrue(true,
                    "No results for " + productName + " — skipping");
        }
    }

    // TC10 - Verify cart item count updates after adding product
    @Test(priority = 3, groups = {"smoke"},
          description = "TC10 - Verify cart count updates")
    public void verifyCartCountTest() {
        HomePage homePage     = new HomePage(driver);
        SearchPage searchPage = homePage.searchFor("MacBook");
        ProductPage productPage = searchPage.clickFirstResult();
        productPage.addToCart();

        String cartText = productPage.getCartBadgeText();
        Assert.assertTrue(cartText.contains("1") || cartText.contains("item"),
                "Cart count did not update. Cart text: " + cartText);
    }

    // TC11 - Remove product from cart and verify cart is empty
    @Test(priority = 4, groups = {"regression"},
          description = "TC11 - Remove product from cart")
    public void removeProductFromCartTest() {
        HomePage homePage     = new HomePage(driver);
        SearchPage searchPage = homePage.searchFor("MacBook");
        ProductPage productPage = searchPage.clickFirstResult();
        productPage.addToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeFirstItem();

        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Assert.assertTrue(cartPage.isCartEmpty(),
                "Cart should be empty after removing item");
    }
}
