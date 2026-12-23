package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By cartItems = By.cssSelector("[data-test='inventory-item']");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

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

    public String getProductDescription(String productName) {
        return getText(By.xpath(itemByName(productName) + "//div[@data-test='inventory-item-desc']"));
    }

    public int getProductQuantity(String productName) {
        By quantity = By.xpath(itemByName(productName) + "//div[@data-test='item-quantity']");
        return Integer.parseInt(getText(quantity));
    }

    public void openProduct(String productName) {
        click(By.xpath(itemByName(productName) + "//div[@data-test='inventory-item-name']"));
        waitUntilUrlContains("inventory-item.html");
    }

    public void continueShopping() {
        click(continueShoppingButton);
        waitUntilUrlContains("inventory.html");
    }

    /** Clicks Checkout without expecting a page to open. */
    public void pressCheckout() {
        click(checkoutButton);
    }

    public void clickCheckout() {
        click(checkoutButton);
        waitUntilUrlContains("checkout-step-one");
    }
}
