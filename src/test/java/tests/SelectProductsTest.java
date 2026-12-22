package tests;

import components.Header;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.Products;
import testdata.Users;

public class SelectProductsTest extends TestBase {

    @BeforeMethod
    public void login() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);
    }

    @Description("Add 2 products and check the cart badge changes to 2")
    @Test(priority = 1)
    public void addTwoProductsToCart() {
        Header header = new Header(getDriver());
        ProductsPage productsPage = new ProductsPage(getDriver());
        Assert.assertEquals(header.getCartBadgeCount(), 0, "Cart should be empty at start");

        productsPage.addProductToCart(Products.BACKPACK);
        productsPage.addProductToCart(Products.BIKE_LIGHT);

        Assert.assertEquals(header.getCartBadgeCount(), 2, "Cart badge should show 2");
    }

    @Description("Add 2 products, open the cart and check both products are listed")
    @Test(priority = 2)
    public void cartShowsAddedProducts() {
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.addProductToCart(Products.BACKPACK);
        productsPage.addProductToCart(Products.BIKE_LIGHT);
        new Header(getDriver()).openCart();

        CartPage cartPage = new CartPage(getDriver());
        Assert.assertEquals(cartPage.getCartItemsCount(), 2, "Cart should contain 2 items");
        Assert.assertTrue(cartPage.isProductListed(Products.BACKPACK), "Cart should list " + Products.BACKPACK);
        Assert.assertTrue(cartPage.isProductListed(Products.BIKE_LIGHT), "Cart should list " + Products.BIKE_LIGHT);
    }

    @Description("Add 2 other products, open the cart and check the price of each")
    @Test(priority = 3)
    public void cartShowsPriceOfEachProduct() {
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.addProductToCart(Products.BOLT_T_SHIRT);
        productsPage.addProductToCart(Products.FLEECE_JACKET);
        new Header(getDriver()).openCart();

        CartPage cartPage = new CartPage(getDriver());
        Assert.assertEquals(cartPage.getProductPrice(Products.BOLT_T_SHIRT), 15.99, 0.001,
                "Wrong price for " + Products.BOLT_T_SHIRT);
        Assert.assertEquals(cartPage.getProductPrice(Products.FLEECE_JACKET), 49.99, 0.001,
                "Wrong price for " + Products.FLEECE_JACKET);
    }
}
