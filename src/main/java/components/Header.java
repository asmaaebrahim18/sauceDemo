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

    private final By menuButton = By.id("react-burger-menu-btn");
    private final By menuPanel = By.className("bm-menu-wrap");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By resetLink = By.id("reset_sidebar_link");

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

    public void resetAppState() {
        openMenu();
        click(resetLink);
    }

    public void logout() {
        openMenu();
        click(logoutLink);
    }

    private void openMenu() {
        click(menuButton);
        // The menu slides in from the left; wait until it stops so the click doesn't miss
        wait.until(d -> d.findElement(menuPanel).getRect().getX() == 0);
    }
}
