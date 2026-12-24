package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;

import java.util.List;

/** The top bar, which is the same on every page after login. */
public class Header extends BasePage {

    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");

    public Header(WebDriver driver) {
        super(driver);
    }

    /** Number shown on the cart badge; 0 when the badge is not shown. */
    public int getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(cartBadge);
        return badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText().trim());
    }

    public void openCart() {
        click(cartLink);
        waitUntilUrlContains("cart.html");
    }
}
