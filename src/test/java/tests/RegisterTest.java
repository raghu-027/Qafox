package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;
import utils.DataProviders;

public class RegisterTest extends BaseTest {

    // TC06 - Register new user with data from Excel (data-driven)
    @Test(priority = 1, groups = {"regression"},
          description   = "TC06 - Register new user",
          dataProvider  = "registerData",
          dataProviderClass = DataProviders.class)
    public void registerNewUserTest(String firstname, String lastname,
                                    String email, String telephone,
                                    String password, String confirm) {
        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = homePage.navigateToRegister();
        registerPage.register(firstname, lastname, email, telephone, password, confirm);
        Assert.assertTrue(registerPage.isRegistrationSuccessful(),
                "Registration failed for: " + email);
    }

    // TC07 - Register with empty fields — verify validation errors
    @Test(priority = 2, groups = {"regression"},
          description = "TC07 - Register with empty fields shows validation")
    public void registerWithEmptyFieldsTest() {
        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = homePage.navigateToRegister();
        registerPage.register("", "", "", "", "", "");
        String error = registerPage.getErrorMessage();
        Assert.assertTrue(error.contains("Warning") || error.contains("danger"),
                "Validation error not shown for empty registration");
    }
}
