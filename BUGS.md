# Bug reports - SauceDemo

Bugs found on [saucedemo.com](https://www.saucedemo.com/) by the automated tests in `KnownBugsTest`.
Each one was reproduced twice.

- **Tested on:** 24 December 2026
- **Environment:** Firefox 161 (headless), Linux Mint 22.1
- **Password for all users:** `secret_sauce`

| # | Bug | User | Severity |
|---|-----|------|----------|
| [1](#1-checkout-can-be-started-with-an-empty-cart) | Checkout can be started with an empty cart | `standard_user` | Medium |
| [2](#2-checkout-accepts-names-and-postal-code-made-only-of-spaces) | Checkout accepts names and postal code made only of spaces | `standard_user` | Medium |
| [3](#3-reset-app-state-does-not-reset-the-product-buttons) | Reset App State does not reset the product buttons | `standard_user` | Low |
| [4](#4-the-finish-button-does-nothing) | The Finish button does nothing | `error_user` | Critical |
| [5](#5-the-last-name-cannot-be-typed) | The last name cannot be typed | `problem_user` | Critical |
| [6](#6-sorting-does-not-work) | Sorting does not work | `problem_user` | Medium |
| [7](#7-all-products-show-the-same-image) | All products show the same image | `problem_user` | Medium |
| [8](#8-login-is-slow) | Login is slow | `performance_glitch_user` | Medium |

Bugs 1 to 3 affect the normal user. Bugs 4 to 8 affect SauceDemo's special test users, which appear to be broken on purpose for practice.

---

## 1. Checkout can be started with an empty cart

**User:** `standard_user` | **Severity:** Medium | **Test:** `emptyCartCannotBeCheckedOut`

**Steps**
1. Log in.
2. Open the cart without adding any product.
3. Click **Checkout**.

**Expected:** Checkout is blocked and the user stays on the cart page.

**Actual:** The "Checkout: Your Information" page opens.

![Checkout information page with an empty cart](docs/bugs/01-empty-cart-checkout.png)

## 2. Checkout accepts names and postal code made only of spaces

**User:** `standard_user` | **Severity:** Medium | **Test:** `blankNamesAreRejected`

**Steps**
1. Log in and add Sauce Labs Backpack to the cart.
2. Open the cart and click **Checkout**.
3. Type one space in First Name, Last Name and Zip/Postal Code.
4. Click **Continue**.

**Expected:** An error says the first name is required, as it does for an empty field.

**Actual:** No error is shown and the "Checkout: Overview" page opens.

![Overview page reached with blank customer information](docs/bugs/02-blank-names-accepted.png)

## 3. Reset App State does not reset the product buttons

**User:** `standard_user` | **Severity:** Low | **Test:** `resetAppStateRestoresButtons`

**Steps**
1. Log in and add Sauce Labs Backpack to the cart.
2. Open the menu and click **Reset App State**.
3. Look at the button of Sauce Labs Backpack.

**Expected:** The cart is empty and the button says "Add to cart".

**Actual:** The cart is empty, but the button still says "Remove".

![Empty cart while the Backpack button still says Remove](docs/bugs/03-reset-keeps-remove-button.png)

## 4. The Finish button does nothing

**User:** `error_user` | **Severity:** Critical | **Test:** `errorUserCanFinishOrder`

**Steps**
1. Log in and add Sauce Labs Backpack to the cart.
2. Open the cart and click **Checkout**.
3. Fill in Test, User and 12345, then click **Continue**.
4. Click **Finish**.

**Expected:** The order is completed and "Thank you for your order!" is shown.

**Actual:** The overview page stays open, with no error message. The order cannot be completed.

![Overview page still open after clicking Finish](docs/bugs/04-error-user-cannot-finish.png)

## 5. The last name cannot be typed

**User:** `problem_user` | **Severity:** Critical | **Test:** `problemUserCanTypeLastName`

**Steps**
1. Log in and add Sauce Labs Backpack to the cart.
2. Open the cart and click **Checkout**.
3. Type "Test" in First Name.
4. Type "User" in Last Name.

**Expected:** First Name contains "Test" and Last Name contains "User".

**Actual:** Last Name stays empty, and First Name changes to "r", the last letter typed. Last Name is a required field.

![Last Name is empty and First Name contains only the letter r](docs/bugs/05-problem-user-last-name.png)

## 6. Sorting does not work

**User:** `problem_user` | **Severity:** Medium | **Test:** `problemUserCanSort`

**Steps**
1. Log in.
2. Choose **Name (Z to A)** in the sort menu.

**Expected:** Products are listed from Z to A, starting with "Test.allTheThings() T-Shirt (Red)".

**Actual:** The order does not change, and the menu still shows "Name (A to Z)".

![Products still in A to Z order](docs/bugs/06-problem-user-sorting.png)

## 7. All products show the same image

**User:** `problem_user` | **Severity:** Medium | **Test:** `problemUserSeesDifferentImages`

**Steps**
1. Log in.
2. Look at the product images.

**Expected:** Each of the 6 products has its own image.

**Actual:** All 6 products show the same picture of a dog.

![The same dog picture on every product](docs/bugs/07-problem-user-images.png)

## 8. Login is slow

**User:** `performance_glitch_user` | **Severity:** Medium | **Test:** `performanceUserLogsInQuickly`

**Steps**
1. Type the username and password.
2. Click **Login** and measure the time until the Products page opens.

**Expected:** The Products page opens within 3 seconds (the limit chosen for this test).

**Actual:** It took 5.4 seconds in both runs. The same steps took 0.7 seconds with `standard_user`.

There is no screenshot, because the page looks normal once it opens.

---

## Run these tests

    mvn clean test -Dsuite=src/test/known-bugs-suite.xml

The tests check the correct behaviour, so they fail for as long as the bugs exist.
