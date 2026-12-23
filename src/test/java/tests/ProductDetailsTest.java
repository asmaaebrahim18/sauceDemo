package tests;

import components.Header;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import testdata.ProductData;
import testdata.Products;
import testdata.Users;

public class ProductDetailsTest extends TestBase {

    @BeforeMethod
    public void login() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);
    }

    @Description("The product page shows the same name, price, description and image as the list")
    @Test(priority = 1, dataProvider = "products", dataProviderClass = ProductData.class)
    public void detailsMatchProductsPage(String productName, double price) {
        ProductsPage productsPage = new ProductsPage(getDriver());
        String description = productsPage.getDescription(productName);
        String image = productsPage.getImageSource(productName);

        productsPage.openProductByName(productName);

        ProductDetailsPage detailsPage = new ProductDetailsPage(getDriver());
        Assert.assertEquals(detailsPage.getName(), productName);
        Assert.assertEquals(detailsPage.getPrice(), price, 0.001, "Wrong price for " + productName);
        Assert.assertEquals(detailsPage.getDescription(), description);
        Assert.assertEquals(detailsPage.getImageSource(), image);
    }

    @Description("Clicking the image opens the page of that product")
    @Test(priority = 2)
    public void imageOpensProductPage() {
        new ProductsPage(getDriver()).openProductByImage(Products.BACKPACK);

        Assert.assertEquals(new ProductDetailsPage(getDriver()).getName(), Products.BACKPACK);
    }

    @Description("A product can be added and removed on its own page")
    @Test(priority = 3)
    public void addAndRemoveOnProductPage() {
        new ProductsPage(getDriver()).openProductByName(Products.BACKPACK);
        ProductDetailsPage detailsPage = new ProductDetailsPage(getDriver());
        Header header = new Header(getDriver());

        detailsPage.addToCart();
        Assert.assertEquals(header.getCartBadgeCount(), 1, "Cart badge should show 1");

        detailsPage.removeFromCart();
        Assert.assertEquals(header.getCartBadgeCount(), 0, "Cart badge should not be shown");
        Assert.assertTrue(detailsPage.canAddToCart(), "Add to cart button should be back");
    }

    @Description("A product added on its page is listed in the cart")
    @Test(priority = 4)
    public void productAddedOnItsPageIsInCart() {
        new ProductsPage(getDriver()).openProductByName(Products.ONESIE);
        new ProductDetailsPage(getDriver()).addToCart();

        new Header(getDriver()).openCart();

        Assert.assertTrue(new CartPage(getDriver()).isProductListed(Products.ONESIE),
                "Cart should list " + Products.ONESIE);
    }

    @Description("Back to products returns to the list and keeps the cart")
    @Test(priority = 5)
    public void backToProductsKeepsCart() {
        new ProductsPage(getDriver()).openProductByName(Products.BIKE_LIGHT);
        ProductDetailsPage detailsPage = new ProductDetailsPage(getDriver());
        detailsPage.addToCart();

        detailsPage.backToProducts();

        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open");
        Assert.assertEquals(new Header(getDriver()).getCartBadgeCount(), 1, "Cart should keep the product");
    }
}
