package tests;

import components.SideMenu;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.Users;
import utilities.ConfigReader;

public class LogoutTest extends TestBase {

    @BeforeMethod
    public void loginAndLogout() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);
        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open after login");

        new SideMenu(getDriver()).logout();
    }

    @Description("Logout from the menu returns to the login page")
    @Test(priority = 1)
    public void logoutReturnsToLoginPage() {
        Assert.assertTrue(new LoginPage(getDriver()).isOpened(), "Login page should open after logout");
    }

    @Description("After logout, opening the Products page by its URL shows an error on the login page")
    @Test(priority = 2)
    public void productsPageIsBlockedAfterLogout() {
        LoginPage loginPage = new LoginPage(getDriver());
        Assert.assertTrue(loginPage.isOpened(), "Login page should open after logout");

        getDriver().get(ConfigReader.get("base.url") + "/inventory.html");

        Assert.assertTrue(loginPage.getErrorMessage().contains("You can only access '/inventory.html' when you are logged in"),
                "Error message should say login is needed");
    }
}
