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
| `LoginTest` | 5 valid users, 7 invalid logins, closing the error, 3 pages that need login | 16 |
| `LogoutTest` | logout, products page blocked after logout | 2 |
| `ProductsTest` | name and price of 6 products, different images, add all | 8 |
| `ProductDetailsTest` | details match the list, open by image, add, remove, back | 10 |
| `SelectProductsTest` | cart badge, cart contents, prices | 3 |
| `SortProductsTest` | sort by name and by price, both directions | 4 |
| `RemoveProductsTest` | remove from products page, remove from cart, empty cart | 3 |
| `CartTest` | continue shopping, refresh, logout and login, item details, open product | 5 |
| `CheckoutTest` | required fields, complete order, receipt, tax and total, cancel, overview | 8 |
