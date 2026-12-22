package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ConfigReader;

import java.time.Duration;

/** Shared actions. Every action waits for its element first. */
public class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        long seconds = Long.parseLong(ConfigReader.get("timeout.seconds"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    protected void waitUntilUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    /** XPath of the product card or cart row that has this exact name. */
    protected String itemByName(String productName) {
        return "//div[@data-test='inventory-item'][.//div[text()='" + productName + "']]";
    }

    /** "$29.99" is returned as 29.99. */
    protected double toPrice(String text) {
        return Double.parseDouble(text.substring(text.indexOf('$') + 1));
    }
}
