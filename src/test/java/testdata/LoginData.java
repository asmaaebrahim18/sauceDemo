package testdata;

import org.testng.annotations.DataProvider;

/** Data for the login tests: each row is one test run. */
public class LoginData {

    private static final String NO_MATCH =
            "Epic sadface: Username and password do not match any user in this service";

    @DataProvider(name = "validUsers")
    public static Object[][] validUsers() {
        return new Object[][]{
                {Users.STANDARD},
                {Users.PROBLEM},
                {Users.PERFORMANCE_GLITCH},
                {Users.ERROR},
                {Users.VISUAL}
        };
    }

    /** case name, username, password, expected error */
    @DataProvider(name = "invalidLogins")
    public static Object[][] invalidLogins() {
        return new Object[][]{
                {"empty username and password", "", "", "Epic sadface: Username is required"},
                {"empty username", "", Users.PASSWORD, "Epic sadface: Username is required"},
                {"empty password", Users.STANDARD, "", "Epic sadface: Password is required"},
                {"wrong username", "wrong_user", Users.PASSWORD, NO_MATCH},
                {"wrong password", Users.STANDARD, "wrong_password", NO_MATCH},
                {"username in capitals", "STANDARD_USER", Users.PASSWORD, NO_MATCH},
                {"space before username", " " + Users.STANDARD, Users.PASSWORD, NO_MATCH},
                {"password in capitals", Users.STANDARD, "SECRET_SAUCE", NO_MATCH},
                {"SQL injection text", "' OR '1'='1", "' OR '1'='1", NO_MATCH},
                {"very long username", "a".repeat(200), Users.PASSWORD, NO_MATCH},
                {"locked out user", Users.LOCKED_OUT, Users.PASSWORD,
                        "Epic sadface: Sorry, this user has been locked out."}
        };
    }

    @DataProvider(name = "protectedPages")
    public static Object[][] protectedPages() {
        return new Object[][]{
                {"/inventory.html"},
                {"/cart.html"},
                {"/checkout-step-one.html"}
        };
    }
}
