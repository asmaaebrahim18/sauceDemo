package tests;

import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import testdata.Users;

import java.util.Comparator;
import java.util.List;

public class SortProductsTest extends TestBase {

    private static final int PRODUCTS_COUNT = 6;

    @BeforeMethod
    public void login() {
        new LoginPage(getDriver()).login(Users.STANDARD, Users.PASSWORD);
    }

    @Description("Sort by name Z to A, then back to A to Z, and check the names are in A to Z order")
    @Test(priority = 1)
    public void sortByNameAToZ() {
        ProductsPage productsPage = new ProductsPage(getDriver());
        // A to Z is the default order, so change it first
        productsPage.sortBy("Name (Z to A)");
        productsPage.sortBy("Name (A to Z)");

        assertSorted(productsPage.getProductNames(), Comparator.naturalOrder());
    }

    @Description("Sort by name Z to A and check the order of the names")
    @Test(priority = 2)
    public void sortByNameZToA() {
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.sortBy("Name (Z to A)");

        assertSorted(productsPage.getProductNames(), Comparator.reverseOrder());
    }

    @Description("Sort by price low to high and check the order of the prices")
    @Test(priority = 3)
    public void sortByPriceLowToHigh() {
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.sortBy("Price (low to high)");

        assertSorted(productsPage.getProductPrices(), Comparator.naturalOrder());
    }

    @Description("Sort by price high to low and check the order of the prices")
    @Test(priority = 4)
    public void sortByPriceHighToLow() {
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.sortBy("Price (high to low)");

        assertSorted(productsPage.getProductPrices(), Comparator.reverseOrder());
    }

    private <T> void assertSorted(List<T> actual, Comparator<T> order) {
        Assert.assertEquals(actual.size(), PRODUCTS_COUNT, "All products should be shown");
        Assert.assertEquals(actual, actual.stream().sorted(order).toList(), "Products are in the wrong order");
    }
}
