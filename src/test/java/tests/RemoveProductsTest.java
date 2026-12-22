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

public class RemoveProductsTest extends TestBase {

    @BeforeMethod
    public void loginAndAddTwoProducts() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);

        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.addProductToCart(Products.BACKPACK);
        productsPage.addProductToCart(Products.BIKE_LIGHT);
        Assert.assertEquals(new Header(getDriver()).getCartBadgeCount(), 2, "Cart should start with 2 products");
    }

    @Description("Remove a product on the Products page and check only the other one stays in the cart")
    @Test(priority = 1)
    public void removeFromProductsPage() {
        Header header = new Header(getDriver());
        new ProductsPage(getDriver()).removeProductFromCart(Products.BACKPACK);
        Assert.assertEquals(header.getCartBadgeCount(), 1, "Cart badge should show 1");

        header.openCart();
        assertOnlyBikeLightInCart();
    }

    @Description("Remove a product on the Cart page and check only the other one stays in the cart")
    @Test(priority = 2)
    public void removeFromCartPage() {
        Header header = new Header(getDriver());
        header.openCart();
        new CartPage(getDriver()).removeProduct(Products.BACKPACK);

        Assert.assertEquals(header.getCartBadgeCount(), 1, "Cart badge should show 1");
        assertOnlyBikeLightInCart();
    }

    @Description("Remove every product on the Cart page and check the cart is empty and the badge is gone")
    @Test(priority = 3)
    public void removeAllProducts() {
        Header header = new Header(getDriver());
        header.openCart();
        CartPage cartPage = new CartPage(getDriver());
        cartPage.removeProduct(Products.BACKPACK);
        cartPage.removeProduct(Products.BIKE_LIGHT);

        Assert.assertEquals(cartPage.getCartItemsCount(), 0, "Cart should be empty");
        Assert.assertEquals(header.getCartBadgeCount(), 0, "Cart badge should not be shown");
    }

    private void assertOnlyBikeLightInCart() {
        CartPage cartPage = new CartPage(getDriver());
        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Cart should contain 1 item");
        Assert.assertTrue(cartPage.isProductListed(Products.BIKE_LIGHT), "Cart should list " + Products.BIKE_LIGHT);
    }
}
