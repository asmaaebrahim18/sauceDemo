package tests;

import io.qameta.allure.testng.AllureTestNg;
import listeners.TestNGListeners;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import utilities.ConfigReader;
import utilities.DriverFactory;

@Listeners({AllureTestNg.class, TestNGListeners.class})
public class TestBase {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void setDriver() {
        DRIVER.set(DriverFactory.createDriver());
        getDriver().get(ConfigReader.get("base.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
        }
        DRIVER.remove();
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }
}
