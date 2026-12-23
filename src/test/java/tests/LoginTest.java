package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.LoginData;
import testdata.Users;
import utilities.ConfigReader;

public class LoginTest extends TestBase {

    @Severity(SeverityLevel.CRITICAL)
    @Description("Each user that is not locked out can log in and reach the Products page")
    @Test(priority = 1, dataProvider = "validUsers", dataProviderClass = LoginData.class)
    public void loginWithValidUser(String userName) {
        new LoginPage(getDriver()).login(userName, Users.PASSWORD);

        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open for " + userName);
    }

    @Severity(SeverityLevel.CRITICAL)
    @Description("Login with invalid data shows the matching error message")
    @Test(priority = 2, dataProvider = "invalidLogins", dataProviderClass = LoginData.class)
    public void loginWithInvalidData(String caseName, String userName, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(userName, password);

        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Wrong error for: " + caseName);
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("The password field hides what is typed")
    @Test(priority = 2)
    public void passwordIsHidden() {
        Assert.assertEquals(new LoginPage(getDriver()).getPasswordFieldType(), "password");
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("Pressing Enter logs in without clicking the button")
    @Test(priority = 2)
    public void loginWithEnterKey() {
        new LoginPage(getDriver()).loginWithEnterKey(Users.STANDARD, Users.PASSWORD);

        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open");
    }

    @Severity(SeverityLevel.MINOR)
    @Description("The X button closes the error message")
    @Test(priority = 3)
    public void closeErrorMessage() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("", "");
        Assert.assertTrue(loginPage.isErrorShown(), "Error should be shown");

        loginPage.closeError();

        Assert.assertFalse(loginPage.isErrorShown(), "Error should be closed");
    }

    @Severity(SeverityLevel.CRITICAL)
    @Description("Opening an inner page by its URL without login shows an error")
    @Test(priority = 4, dataProvider = "protectedPages", dataProviderClass = LoginData.class)
    public void innerPageNeedsLogin(String path) {
        getDriver().get(ConfigReader.get("base.url") + path);

        Assert.assertEquals(new LoginPage(getDriver()).getErrorMessage(),
                "Epic sadface: You can only access '" + path + "' when you are logged in.");
    }
}
