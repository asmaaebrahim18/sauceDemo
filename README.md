# Selenium POM - SauceDemo

[![Tests](https://github.com/asmaaebrahim18/sauceDemo/actions/workflows/tests.yml/badge.svg)](https://github.com/asmaaebrahim18/sauceDemo/actions/workflows/tests.yml)

Page Object Model automation for [SauceDemo](https://www.saucedemo.com/).

- Java 17+, Selenium 4, TestNG, Maven
- Allure reporting, screenshot on failure
- Runs on Firefox

## Structure

    src/main/java/pages         one class per page
    src/main/java/components    parts shared by pages (header)
    src/main/java/utilities     config, driver, screenshots
    src/test/java/tests         test classes
    src/test/java/listeners     TestNG listeners
    src/test/java/testdata      users and products

## Run

    mvn clean test
    allure serve target/allure-results

Defaults are in `src/main/resources/config.properties`.

GitHub Actions runs the suite on headless Firefox for every pull request and every push to `main`.
Reports and failure screenshots are saved with each run as `test-results`.

## Coverage

| Class | Focus | Cases |
|-------|-------|-------|
| `LoginTest` | 5 valid users, 7 invalid logins, closing the error, 3 pages that need login, hidden password, Enter key | 22 |
| `LogoutTest` | logout, products page blocked after logout | 2 |
| `ProductsTest` | name and price of 6 products, different images, add all | 8 |
| `ProductDetailsTest` | details match the list, open by image, add, remove, back | 10 |
| `SelectProductsTest` | cart badge, cart contents, prices | 3 |
| `SortProductsTest` | sort by name and by price, both directions | 4 |
| `RemoveProductsTest` | remove from products page, remove from cart, empty cart | 3 |
| `CartTest` | continue shopping, refresh, logout and login, item details, open product, add again | 6 |
| `CheckoutTest` | required fields, complete order, receipt, tax and total, cancel, overview, empty form, unusual names | 11 |

## Known bugs

These tests assert the expected behaviour, so they fail while the bugs exist.
All 8 are confirmed: see [BUGS.md](BUGS.md) for steps, results and screenshots.
They are not part of the main suite.

    mvn clean test -Dsuite=src/test/known-bugs-suite.xml

| Test | Expected behaviour |
|------|--------------------|
| `emptyCartCannotBeCheckedOut` | Checkout is blocked when the cart is empty |
| `blankNamesAreRejected` | Fields with only spaces are not accepted |
| `resetAppStateRestoresButtons` | Reset App State also resets the Remove buttons |
| `problemUserSeesDifferentImages` | `problem_user` sees one image per product |
| `problemUserCanSort` | `problem_user` can sort by name |
| `problemUserCanTypeLastName` | `problem_user` can fill the last name |
| `errorUserCanFinishOrder` | `error_user` can finish an order |
| `performanceUserLogsInQuickly` | `performance_glitch_user` logs in within 3 seconds |
