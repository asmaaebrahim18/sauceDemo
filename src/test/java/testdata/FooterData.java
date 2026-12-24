package testdata;

import org.testng.annotations.DataProvider;

public class FooterData {

    /** network, expected address */
    @DataProvider(name = "socialLinks")
    public static Object[][] socialLinks() {
        return new Object[][]{
                {"twitter", "https://twitter.com/saucelabs"},
                {"facebook", "https://www.facebook.com/saucelabs"},
                {"linkedin", "https://www.linkedin.com/company/sauce-labs/"}
        };
    }
}
