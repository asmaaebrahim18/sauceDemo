package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/** Creates the browser used by the tests. */
public class DriverFactory {

    public static WebDriver createDriver() {
        return new FirefoxDriver();
    }
}
