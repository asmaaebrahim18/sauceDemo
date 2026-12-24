package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** The page of one product. */
public class ProductDetailsPage extends BasePage {

    private final By name = By.cssSelector("[data-test='inventory-item-name']");
    private final By description = By.cssSelector("[data-test='inventory-item-desc']");
    private final By price = By.cssSelector("[data-test='inventory-item-price']");
    private final By image = By.cssSelector("img.inventory_details_img");
    private final By addButton = By.id("add-to-cart");
    private final By removeButton = By.id("remove");
    private final By backButton = By.id("back-to-products");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getName() {
        return getText(name);
    }

    public String getDescription() {
        return getText(description);
    }

    public double getPrice() {
        return toPrice(getText(price));
    }

    public String getImageSource() {
        return waitForVisible(image).getAttribute("src");
    }

    public void addToCart() {
        click(addButton);
    }

    public void removeFromCart() {
        click(removeButton);
    }

    /** True when the "Add to cart" button is on the page right now. */
    public boolean canAddToCart() {
        return !driver.findElements(addButton).isEmpty();
    }

    public void backToProducts() {
        click(backButton);
        waitUntilUrlContains("inventory.html");
    }
}
