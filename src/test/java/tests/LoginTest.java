package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.Users;

public class LoginTest extends TestBase {

    @Severity(SeverityLevel.CRITICAL)
    @Description("Login with a valid user opens the Products page")
    @Test(priority = 1)
    public void loginWithValidData() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);

        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open after login");
    }

    @Severity(SeverityLevel.CRITICAL)
    @Description("Login with a wrong password shows an error message")
    @Test(priority = 2)
    public void loginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(Users.STANDARD, "wrong_password");

        Assert.assertTrue(loginPage.getErrorMessage().contains("do not match"),
                "Error message should say username and password do not match");
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("Login with a locked out user shows the locked out error message")
    @Test(priority = 3)
    public void loginWithLockedOutUser() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(Users.LOCKED_OUT, Users.PASSWORD);

        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Error message should say the user is locked out");
    }
}
