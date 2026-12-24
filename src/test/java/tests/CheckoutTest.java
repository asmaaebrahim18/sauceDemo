package tests;

import components.Header;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutCompletePage;
import pages.CheckoutInfoPage;
import pages.CheckoutOverviewPage;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.CheckoutData;
import testdata.Products;
import testdata.Users;

public class CheckoutTest extends TestBase {

    private static final double TAX_RATE = 0.08;

    @BeforeMethod
    public void loginAndOpenCheckout() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);

        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.addProductToCart(Products.FLEECE_JACKET);
        productsPage.addProductToCart(Products.BOLT_T_SHIRT);
        new Header(getDriver()).openCart();

        new CartPage(getDriver()).clickCheckout();
    }

    @Description("Leave first name, then last name, then zip empty and check each error, then continue with a full form")
    @Test(priority = 1)
    public void checkoutInformationRequiredFields() {
        CheckoutInfoPage infoPage = new CheckoutInfoPage(getDriver());

        infoPage.fillInformation("", "User", "12345");
        infoPage.clickContinue();
        Assert.assertEquals(infoPage.getErrorMessage(), "Error: First Name is required");

        infoPage.fillInformation("Test", "", "12345");
        infoPage.clickContinue();
        Assert.assertEquals(infoPage.getErrorMessage(), "Error: Last Name is required");

        infoPage.fillInformation("Test", "User", "");
        infoPage.clickContinue();
        Assert.assertEquals(infoPage.getErrorMessage(), "Error: Postal Code is required");

        infoPage.fillInformation("Test", "User", "12345");
        infoPage.clickContinue();
        Assert.assertTrue(new CheckoutOverviewPage(getDriver()).isOpened(), "Checkout overview page should open");
    }

    @Description("Check the item total equals the sum of both product prices, then finish the order")
    @Test(priority = 2)
    public void completeOrder() {
        CheckoutOverviewPage overviewPage = continueToOverview();

        double jacketPrice = overviewPage.getProductPrice(Products.FLEECE_JACKET);
        double tShirtPrice = overviewPage.getProductPrice(Products.BOLT_T_SHIRT);
        Assert.assertEquals(overviewPage.getItemTotal(), jacketPrice + tShirtPrice, 0.001,
                "Item total should equal the sum of both product prices");

        overviewPage.clickFinish();

        Assert.assertEquals(new CheckoutCompletePage(getDriver()).getCompleteMessage(), "Thank you for your order!");
    }

    @Description("After Finish, check the receipt page and that Back Home returns to an empty cart")
    @Test(priority = 3)
    public void orderReceiptAfterFinish() {
        continueToOverview().clickFinish();

        CheckoutCompletePage completePage = new CheckoutCompletePage(getDriver());
        Assert.assertEquals(completePage.getCompleteMessage(), "Thank you for your order!");
        Assert.assertTrue(completePage.getCompleteText().contains("Your order has been dispatched"),
                "Receipt should say the order has been dispatched");

        completePage.clickBackHome();

        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Back Home should open the Products page");
        Assert.assertEquals(new Header(getDriver()).getCartBadgeCount(), 0, "Cart should be empty after the order");
    }

    @Description("Check the tax is 8% of the item total and the total is the item total plus tax")
    @Test(priority = 4)
    public void taxAndTotal() {
        CheckoutOverviewPage overviewPage = continueToOverview();

        double itemTotal = overviewPage.getItemTotal();
        double expectedTax = Math.round(itemTotal * TAX_RATE * 100) / 100.0;
        Assert.assertEquals(overviewPage.getTax(), expectedTax, 0.001, "Tax should be 8% of the item total");
        Assert.assertEquals(overviewPage.getTotal(), itemTotal + expectedTax, 0.001,
                "Total should equal the item total plus tax");
    }

    @Description("Cancel on the information page returns to the cart and keeps the products")
    @Test(priority = 5)
    public void cancelOnInformationPage() {
        new CheckoutInfoPage(getDriver()).clickCancel();

        Assert.assertEquals(new CartPage(getDriver()).getCartItemsCount(), 2, "Cart should keep 2 products");
    }

    @Description("Cancel on the overview page returns to Products and keeps the cart")
    @Test(priority = 6)
    public void cancelOnOverviewPage() {
        continueToOverview().clickCancel();

        Assert.assertTrue(new ProductsPage(getDriver()).isOpened(), "Products page should open");
        Assert.assertEquals(new Header(getDriver()).getCartBadgeCount(), 2, "Cart should keep 2 products");
    }

    @Description("The overview lists exactly the products that were added")
    @Test(priority = 7)
    public void overviewListsSelectedProducts() {
        CheckoutOverviewPage overviewPage = continueToOverview();
        Assert.assertTrue(overviewPage.isOpened(), "Checkout overview page should open");

        Assert.assertEquals(overviewPage.getItemsCount(), 2, "Overview should show 2 products");
        Assert.assertTrue(overviewPage.isProductListed(Products.FLEECE_JACKET));
        Assert.assertTrue(overviewPage.isProductListed(Products.BOLT_T_SHIRT));
    }

    @Description("The overview shows the payment and shipping information")
    @Test(priority = 8)
    public void overviewShowsPaymentAndShipping() {
        CheckoutOverviewPage overviewPage = continueToOverview();

        Assert.assertEquals(overviewPage.getPaymentInformation(), "SauceCard #31337");
        Assert.assertEquals(overviewPage.getShippingInformation(), "Free Pony Express Delivery!");
    }

    @Description("A fully empty form asks for the first name first")
    @Test(priority = 9)
    public void emptyFormAsksForFirstName() {
        CheckoutInfoPage infoPage = new CheckoutInfoPage(getDriver());
        infoPage.clickContinue();

        Assert.assertEquals(infoPage.getErrorMessage(), "Error: First Name is required");
    }

    @Description("Arabic letters, hyphens, apostrophes and letters in the postal code are accepted")
    @Test(priority = 10, dataProvider = "unusualNames", dataProviderClass = CheckoutData.class)
    public void unusualNamesAreAccepted(String caseName, String firstName, String lastName, String postalCode) {
        CheckoutInfoPage infoPage = new CheckoutInfoPage(getDriver());
        infoPage.fillInformation(firstName, lastName, postalCode);
        infoPage.clickContinue();

        Assert.assertTrue(new CheckoutOverviewPage(getDriver()).isOpened(), "Should continue with: " + caseName);
    }

    private CheckoutOverviewPage continueToOverview() {
        CheckoutInfoPage infoPage = new CheckoutInfoPage(getDriver());
        infoPage.fillInformation("Test", "User", "12345");
        infoPage.clickContinue();
        return new CheckoutOverviewPage(getDriver());
    }
}
