package tests;

import components.Header;
import components.SideMenu;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutCompletePage;
import pages.CheckoutInfoPage;
import pages.CheckoutOverviewPage;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.ProductData;
import testdata.Products;
import testdata.Users;

import java.time.Duration;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Suspected bugs. Each test asserts what the site should do, so a failure points to a bug. */
public class KnownBugsTest extends TestBase {

    @Description("Checkout should be blocked when the cart is empty")
    @Test
    public void emptyCartCannotBeCheckedOut() {
        loginAs(Users.STANDARD);
        new Header(getDriver()).openCart();
        new CartPage(getDriver()).pressCheckout();

        Assert.assertTrue(getDriver().getCurrentUrl().contains("cart.html"), "An empty cart reached checkout");
    }

    @Description("Fields that hold only spaces should not be accepted")
    @Test
    public void blankNamesAreRejected() {
        CheckoutInfoPage infoPage = openCheckoutAs(Users.STANDARD);
        infoPage.fillInformation(" ", " ", " ");
        infoPage.clickContinue();

        Assert.assertTrue(getDriver().getCurrentUrl().contains("checkout-step-one"), "Blank fields were accepted");
    }

    @Description("Reset App State should empty the cart and reset the product buttons")
    @Test
    public void resetAppStateRestoresButtons() {
        loginAs(Users.STANDARD);
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.addProductToCart(Products.BACKPACK);

        Header header = new Header(getDriver());
        new SideMenu(getDriver()).resetAppState();

        Assert.assertEquals(header.getCartBadgeCount(), 0, "Cart should be empty");
        Assert.assertEquals(productsPage.getButtonText(Products.BACKPACK), "Add to cart");
    }

    @Description("problem_user should see one image per product")
    @Test
    public void problemUserSeesDifferentImages() {
        loginAs(Users.PROBLEM);
        ProductsPage productsPage = new ProductsPage(getDriver());
        Set<String> images = new HashSet<>();
        for (Object[] product : ProductData.products()) {
            images.add(productsPage.getImageSource((String) product[0]));
        }

        Assert.assertEquals(images.size(), ProductData.products().length, "Some products share an image");
    }

    @Description("problem_user should be able to sort by name Z to A")
    @Test
    public void problemUserCanSort() {
        loginAs(Users.PROBLEM);
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.sortBy("Name (Z to A)");

        List<String> names = productsPage.getProductNames();
        Assert.assertEquals(names, names.stream().sorted(Comparator.reverseOrder()).toList(), "Sorting did not work");
    }

    @Description("problem_user should be able to type a last name")
    @Test
    public void problemUserCanTypeLastName() {
        CheckoutInfoPage infoPage = openCheckoutAs(Users.PROBLEM);
        infoPage.fillInformation("Test", "User", "12345");

        Assert.assertEquals(infoPage.getLastName(), "User", "Last name was not kept");
    }

    @Description("error_user should be able to finish an order")
    @Test
    public void errorUserCanFinishOrder() {
        CheckoutInfoPage infoPage = openCheckoutAs(Users.ERROR);
        infoPage.fillInformation("Test", "User", "12345");
        infoPage.clickContinue();

        new CheckoutOverviewPage(getDriver()).clickFinish();

        Assert.assertEquals(new CheckoutCompletePage(getDriver()).getCompleteMessage(), "Thank you for your order!");
    }

    @Description("performance_glitch_user should reach the Products page within 3 seconds")
    @Test
    public void performanceUserLogsInQuickly() {
        long start = System.nanoTime();
        loginAs(Users.PERFORMANCE_GLITCH);
        long millis = Duration.ofNanos(System.nanoTime() - start).toMillis();

        Assert.assertTrue(millis < 3000, "Login took " + millis + " ms");
    }

    private void loginAs(String userName) {
        new LoginPage(getDriver()).login(userName, Users.PASSWORD);
        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open");
    }

    private CheckoutInfoPage openCheckoutAs(String userName) {
        loginAs(userName);
        new ProductsPage(getDriver()).addProductToCart(Products.BACKPACK);
        new Header(getDriver()).openCart();
        new CartPage(getDriver()).clickCheckout();
        return new CheckoutInfoPage(getDriver());
    }
}
