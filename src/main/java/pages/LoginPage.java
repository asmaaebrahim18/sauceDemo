package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By userNameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By errorCloseButton = By.cssSelector("[data-test='error-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String userName, String password) {
        type(userNameField, userName);
        type(passwordField, password);
        click(loginButton);
    }

    public boolean isOpened() {
        return waitForVisible(loginButton).isDisplayed();
    }

    public void loginWithEnterKey(String userName, String password) {
        type(userNameField, userName);
        type(passwordField, password);
        waitForVisible(passwordField).sendKeys(Keys.ENTER);
    }

    public String getPasswordFieldType() {
        return waitForVisible(passwordField).getAttribute("type");
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    /** True when an error is on the page right now; it does not wait. */
    public boolean isErrorShown() {
        return !driver.findElements(errorMessage).isEmpty();
    }

    public void closeError() {
        click(errorCloseButton);
    }
}
