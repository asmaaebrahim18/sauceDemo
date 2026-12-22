package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        waitUntilUrlContains("inventory.html");
        return getText(pageTitle).equals("Products");
    }

    public void addProductToCart(String productName) {
        click(By.xpath(itemByName(productName) + "//button"));
    }
}
