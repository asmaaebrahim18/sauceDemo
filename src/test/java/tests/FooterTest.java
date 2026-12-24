package tests;

import components.Footer;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import testdata.FooterData;
import testdata.Users;

public class FooterTest extends TestBase {

    @BeforeMethod
    public void login() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);
    }

    @Description("Each social link has the right address and opens in a new tab")
    @Test(priority = 1, dataProvider = "socialLinks", dataProviderClass = FooterData.class)
    public void socialLinkOpensInNewTab(String network, String address) {
        Footer footer = new Footer(getDriver());

        Assert.assertEquals(footer.getLinkAddress(network), address, "Wrong address for " + network);
        Assert.assertTrue(footer.opensInNewTab(network), "New tab should open for " + network);
    }

    @Description("The footer shows the Sauce Labs copyright line")
    @Test(priority = 2)
    public void footerShowsCopyright() {
        Assert.assertTrue(new Footer(getDriver()).getCopyrightText().contains("Sauce Labs"),
                "Copyright should name Sauce Labs");
    }
}
