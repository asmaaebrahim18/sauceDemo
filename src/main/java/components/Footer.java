package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

import java.util.ArrayList;

/** The bottom bar with the social links. */
public class Footer extends BasePage {

    private final By copyright = By.cssSelector("[data-test='footer-copy']");

    public Footer(WebDriver driver) {
        super(driver);
    }

    public String getCopyrightText() {
        return getText(copyright);
    }

    public String getLinkAddress(String network) {
        return waitForVisible(socialLink(network)).getAttribute("href");
    }

    /** Clicks the link, checks that a second tab opens, then closes it. */
    public boolean opensInNewTab(String network) {
        String firstTab = driver.getWindowHandle();
        click(socialLink(network));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        tabs.remove(firstTab);
        driver.switchTo().window(tabs.get(0));
        driver.close();
        driver.switchTo().window(firstTab);
        return driver.getWindowHandles().size() == 1;
    }

    private By socialLink(String network) {
        return By.cssSelector("[data-test='social-" + network + "']");
    }
}
