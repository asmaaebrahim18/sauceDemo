package tests;

import components.Header;
import components.SideMenu;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.Products;
import testdata.Users;

import java.util.List;

public class MenuTest extends TestBase {

    @BeforeMethod
    public void login() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);
    }

    @Description("The menu shows exactly the expected links, in order")
    @Test(priority = 1)
    public void menuShowsAllLinks() {
        SideMenu menu = new SideMenu(getDriver());
        menu.open();

        Assert.assertEquals(menu.getLinkNames(), List.of("All Items", "Dynamic Catalog", "About", "Logout", "Reset App State"),
                "Wrong menu links");
    }

    @Description("The X button closes the menu and it can be opened again")
    @Test(priority = 2)
    public void menuCanBeClosedAndOpenedAgain() {
        SideMenu menu = new SideMenu(getDriver());
        menu.open();
        menu.close();
        menu.open();
    }

    @Description("All Items returns from the cart to Products")
    @Test(priority = 3)
    public void allItemsOpensProducts() {
        new Header(getDriver()).openCart();

        new SideMenu(getDriver()).goToAllItems();

        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open");
    }

    @Description("About points to the Sauce Labs website")
    @Test(priority = 4)
    public void aboutPointsToSauceLabs() {
        SideMenu menu = new SideMenu(getDriver());
        menu.open();

        Assert.assertEquals(menu.getAboutAddress(), "https://saucelabs.com/", "Wrong About address");
    }

    @Description("Reset App State empties the cart")
    @Test(priority = 5)
    public void resetAppStateEmptiesCart() {
        Header header = new Header(getDriver());
        new ProductsPage(getDriver()).addProductToCart(Products.BACKPACK);
        Assert.assertEquals(header.getCartBadgeCount(), 1, "Cart should hold the product before the reset");

        new SideMenu(getDriver()).resetAppState();

        Assert.assertEquals(header.getCartBadgeCount(), 0, "Cart should be empty");
    }

    @Description("Logout also works from the cart page")
    @Test(priority = 6)
    public void logoutFromCartPage() {
        new Header(getDriver()).openCart();

        new SideMenu(getDriver()).logout();

        Assert.assertTrue(new LoginPage(getDriver()).isOpened(), "Login page should open");
    }
}
