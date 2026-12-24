package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By sortMenu = By.cssSelector("[data-test='product-sort-container']");
    private final By productNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By productPrices = By.cssSelector("[data-test='inventory-item-price']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        waitUntilUrlContains("inventory.html");
        return getText(pageTitle).equals("Products");
    }

    public void addProductToCart(String productName) {
        clickProductButton(productName, "Add to cart");
    }

    public void removeProductFromCart(String productName) {
        clickProductButton(productName, "Remove");
    }

    /** Sorts by the text shown in the menu, for example "Name (Z to A)". */
    public void sortBy(String option) {
        new Select(waitForVisible(sortMenu)).selectByVisibleText(option);
    }

    /** Product names in the order shown on the page. */
    public List<String> getProductNames() {
        waitForVisible(productNames);
        return driver.findElements(productNames).stream().map(WebElement::getText).toList();
    }

    /** Product prices in the order shown on the page. */
    public List<Double> getProductPrices() {
        waitForVisible(productPrices);
        return driver.findElements(productPrices).stream().map(price -> toPrice(price.getText())).toList();
    }

    public void openProductByName(String productName) {
        click(By.xpath(itemByName(productName) + "//div[@data-test='inventory-item-name']"));
        waitUntilUrlContains("inventory-item.html");
    }

    public void openProductByImage(String productName) {
        click(By.xpath(itemByName(productName) + "//img"));
        waitUntilUrlContains("inventory-item.html");
    }

    public String getDescription(String productName) {
        return getText(By.xpath(itemByName(productName) + "//div[@data-test='inventory-item-desc']"));
    }

    public double getPrice(String productName) {
        return toPrice(getText(By.xpath(itemByName(productName) + "//div[@data-test='inventory-item-price']")));
    }

    public String getImageSource(String productName) {
        return waitForVisible(By.xpath(itemByName(productName) + "//img")).getAttribute("src");
    }

    /** "Add to cart" or "Remove". */
    public String getButtonText(String productName) {
        return getText(By.xpath(itemByName(productName) + "//button"));
    }

    private void clickProductButton(String productName, String buttonText) {
        click(By.xpath(itemByName(productName) + "//button[text()='" + buttonText + "']"));
    }
}
