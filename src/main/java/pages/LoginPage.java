package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By userNameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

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

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
