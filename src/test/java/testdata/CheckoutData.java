package testdata;

import org.testng.annotations.DataProvider;

public class CheckoutData {

    /** case name, first name, last name, postal code */
    @DataProvider(name = "unusualNames")
    public static Object[][] unusualNames() {
        return new Object[][]{
                {"Arabic names", "أسماء", "إبراهيم", "12345"},
                {"hyphen, apostrophe and postcode with letters", "Anne-Marie", "O'Neil", "SW1A 1AA"}
        };
    }
}
