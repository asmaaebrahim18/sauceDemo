package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By cartItems = By.cssSelector("[data-test='inventory-item']");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemsCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isProductListed(String productName) {
        return !driver.findElements(By.xpath(itemByName(productName))).isEmpty();
    }

    public double getProductPrice(String productName) {
        By price = By.xpath(itemByName(productName) + "//div[@data-test='inventory-item-price']");
        return toPrice(getText(price));
    }

    public void removeProduct(String productName) {
        click(By.xpath(itemByName(productName) + "//button[text()='Remove']"));
    }

    public void clickCheckout() {
        click(checkoutButton);
        waitUntilUrlContains("checkout-step-one");
    }
}
