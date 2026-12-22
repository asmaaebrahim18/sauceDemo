package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Checkout step two: order overview. */
public class CheckoutOverviewPage extends BasePage {

    private final By itemTotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");
    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        waitUntilUrlContains("checkout-step-two");
        return waitForVisible(finishButton).isDisplayed();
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
