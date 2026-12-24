package tests;

import components.Header;
import components.SideMenu;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import testdata.Products;
import testdata.Users;

public class CartTest extends TestBase {

    private String listedDescription;

    @BeforeMethod
    public void addProductAndOpenCart() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);

        ProductsPage productsPage = new ProductsPage(getDriver());
        listedDescription = productsPage.getDescription(Products.BACKPACK);
        productsPage.addProductToCart(Products.BACKPACK);
        new Header(getDriver()).openCart();
    }

    @Description("Continue Shopping returns to Products and keeps the cart")
    @Test(priority = 1)
    public void continueShoppingKeepsCart() {
        new CartPage(getDriver()).continueShopping();

        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open");
        Assert.assertEquals(new Header(getDriver()).getCartBadgeCount(), 1, "Cart should keep the product");
    }

    @Description("The cart is still there after refreshing the page")
    @Test(priority = 2)
    public void cartIsKeptAfterRefresh() {
        getDriver().navigate().refresh();

        Assert.assertEquals(new Header(getDriver()).getCartBadgeCount(), 1, "Cart badge should show 1");
        Assert.assertTrue(new CartPage(getDriver()).isProductListed(Products.BACKPACK));
    }

    @Description("The cart is still there after logout and login")
    @Test(priority = 3)
    public void cartIsKeptAfterLogoutAndLogin() {
        new SideMenu(getDriver()).logout();
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);
        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open");

        new Header(getDriver()).openCart();

        Assert.assertTrue(new CartPage(getDriver()).isProductListed(Products.BACKPACK));
    }

    @Description("The cart row shows quantity 1 and the same description as the products list")
    @Test(priority = 4)
    public void cartShowsQuantityAndDescription() {
        CartPage cartPage = new CartPage(getDriver());

        Assert.assertEquals(cartPage.getProductQuantity(Products.BACKPACK), 1, "Quantity should be 1");
        Assert.assertEquals(cartPage.getProductDescription(Products.BACKPACK), listedDescription);
    }

    @Description("The product name in the cart opens the page of that product")
    @Test(priority = 5)
    public void productNameOpensProductPage() {
        new CartPage(getDriver()).openProduct(Products.BACKPACK);

        Assert.assertEquals(new ProductDetailsPage(getDriver()).getName(), Products.BACKPACK);
    }

    @Description("A product that was removed can be added again and is counted once")
    @Test(priority = 6)
    public void removedProductCanBeAddedAgain() {
        CartPage cartPage = new CartPage(getDriver());
        cartPage.removeProduct(Products.BACKPACK);
        cartPage.continueShopping();

        new ProductsPage(getDriver()).addProductToCart(Products.BACKPACK);

        Assert.assertEquals(new Header(getDriver()).getCartBadgeCount(), 1, "Cart badge should show 1");
    }
}
