package components;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;

import java.util.List;

/** The menu that slides in from the left, on every page after login. */
public class SideMenu extends BasePage {

    private final By openButton = By.id("react-burger-menu-btn");
    private final By closeButton = By.id("react-burger-cross-btn");
    private final By menuPanel = By.className("bm-menu-wrap");
    private final By menuLinks = By.cssSelector(".bm-item-list > a");
    private final By allItemsLink = By.id("inventory_sidebar_link");
    private final By aboutLink = By.id("about_sidebar_link");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By resetLink = By.id("reset_sidebar_link");

    public SideMenu(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(openButton);
        // The menu slides in; wait until it stops so the next click doesn't miss
        wait.until(d -> d.findElement(menuPanel).getRect().getX() == 0);
    }

    public void close() {
        click(closeButton);
        // Wait until it is fully off the screen, or it still covers the open button
        wait.until(d -> {
            Rectangle panel = d.findElement(menuPanel).getRect();
            return panel.getX() + panel.getWidth() <= 0;
        });
    }

    /** Text of every link in the menu, top to bottom. Open the menu first. */
    public List<String> getLinkNames() {
        waitForVisible(menuLinks);
        return driver.findElements(menuLinks).stream().map(WebElement::getText).toList();
    }

    public String getAboutAddress() {
        return waitForVisible(aboutLink).getAttribute("href");
    }

    public void goToAllItems() {
        open();
        click(allItemsLink);
        waitUntilUrlContains("inventory.html");
    }

    public void resetAppState() {
        open();
        click(resetLink);
    }

    public void logout() {
        open();
        click(logoutLink);
    }
}
