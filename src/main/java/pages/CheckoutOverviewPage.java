package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Checkout step two: order overview. */
public class CheckoutOverviewPage extends BasePage {

    private final By itemTotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");
    private final By cartItems = By.cssSelector("[data-test='inventory-item']");
    private final By paymentValue = By.cssSelector("[data-test='payment-info-value']");
    private final By shippingValue = By.cssSelector("[data-test='shipping-info-value']");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        waitUntilUrlContains("checkout-step-two");
        return waitForVisible(finishButton).isDisplayed();
    }

    public int getItemsCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isProductListed(String productName) {
        return !driver.findElements(By.xpath(itemByName(productName))).isEmpty();
    }

    public String getPaymentInformation() {
        return getText(paymentValue);
    }

    public String getShippingInformation() {
        return getText(shippingValue);
    }

    public void clickCancel() {
        click(cancelButton);
        waitUntilUrlContains("inventory.html");
    }

    public double getProductPrice(String productName) {
        By price = By.xpath(itemByName(productName) + "//div[@data-test='inventory-item-price']");
        return toPrice(getText(price));
    }

    public double getItemTotal() {
        return toPrice(getText(itemTotalLabel));
    }

    public double getTax() {
        return toPrice(getText(taxLabel));
    }

    public double getTotal() {
        return toPrice(getText(totalLabel));
    }

    public void clickFinish() {
        click(finishButton);
        waitUntilUrlContains("checkout-complete");
    }
}
