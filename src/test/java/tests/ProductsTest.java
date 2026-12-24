package tests;

import components.Header;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.ProductData;
import testdata.Users;

import java.util.HashSet;
import java.util.Set;

public class ProductsTest extends TestBase {

    @BeforeMethod
    public void login() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);
    }

    @Description("Each product is listed with the right price")
    @Test(priority = 1, dataProvider = "products", dataProviderClass = ProductData.class)
    public void productShowsItsPrice(String productName, double price) {
        Assert.assertEquals(new ProductsPage(getDriver()).getPrice(productName), price, 0.001,
                "Wrong price for " + productName);
    }

    @Description("No two products share the same image")
    @Test(priority = 2)
    public void everyProductHasItsOwnImage() {
        ProductsPage productsPage = new ProductsPage(getDriver());
        Set<String> images = new HashSet<>();
        for (Object[] product : ProductData.products()) {
            images.add(productsPage.getImageSource((String) product[0]));
        }

        Assert.assertEquals(images.size(), ProductData.products().length, "Some products share an image");
    }

    @Description("All products can be added and the cart badge counts them")
    @Test(priority = 3)
    public void addAllProductsToCart() {
        ProductsPage productsPage = new ProductsPage(getDriver());
        for (Object[] product : ProductData.products()) {
            productsPage.addProductToCart((String) product[0]);
        }

        Assert.assertEquals(new Header(getDriver()).getCartBadgeCount(), ProductData.products().length,
                "Cart badge should count every product");
    }
}
