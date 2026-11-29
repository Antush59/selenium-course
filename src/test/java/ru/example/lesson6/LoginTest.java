package ru.example.lesson6;

import org.junit.jupiter.api.Test;
import ru.example.core.BaseTest;
import ru.example.pages.InventoryPage;
import ru.example.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String USERNAME = "standard_user";
    private static final String WRONG_USERNAME = "stan_user";
    private static final String PASSWORD = "secret_sauce";
    private static final String WRONG_PASSWORD = "wrong_password";
    private static final String NOT_USERNAME = "";
    private static final String NOT_PASSWORD = "";
    private static final String LOCKED_USER = "locked_out_user";

    @Test
    void successfulLoginOpensInventory() {
        InventoryPage inventoryPage = new LoginPage(driver, BASE_URL).open().loginAs(USERNAME, PASSWORD);

        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        assertEquals(6, inventoryPage.getProductCount());
        assertEquals("Sauce Labs Backpack", inventoryPage.getFirstProductName());
    }

    @Test
    void wrongPasswordShowsError() {
        LoginPage loginPage = new LoginPage(driver, BASE_URL).open().loginExpectingFailure(USERNAME, WRONG_PASSWORD);

        assertTrue(loginPage.isLoaded());
        assertEquals("Epic sadface: Username and password do not match any user in this service", loginPage.getError());
    }

    @Test
    void wrongLoginShowsError() {
        LoginPage loginPage = new LoginPage(driver, BASE_URL).open().loginExpectingFailure(WRONG_USERNAME, PASSWORD);

        assertTrue(loginPage.isLoaded());
        assertEquals("Epic sadface: Username and password do not match any user in this service", loginPage.getError());
    }

    @Test
    void checkErrorMessageIfLoginIsNotProvider() {
        LoginPage loginPage = new LoginPage(driver, BASE_URL).open().loginExpectingFailure(NOT_USERNAME, PASSWORD);

        assertTrue(loginPage.isLoaded());
        assertEquals("Epic sadface: Username is required", loginPage.getError());
    }

    @Test
    void checkErrorMessageIfPasswordIsNotProvided() {
        LoginPage loginPage = new LoginPage(driver, BASE_URL).open().loginExpectingFailure(USERNAME, NOT_PASSWORD);

        assertTrue(loginPage.isLoaded());
        assertEquals("Epic sadface: Password is required", loginPage.getError());
    }

    @Test
    void checkLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver, BASE_URL).open().loginExpectingFailure(LOCKED_USER, PASSWORD);

        assertTrue(loginPage.isLoaded());
        assertEquals("Epic sadface: Sorry, this user has been locked out.", loginPage.getError());
    }

    @Test
    void addingItemShowsBadge() {
        String productName = "Sauce Labs Backpack";
        InventoryPage inventoryPage = new LoginPage(driver, BASE_URL).open().loginAs(USERNAME, PASSWORD)
                .addToCart(productName);

        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        assertEquals(1, inventoryPage.getCartBadgeCount());
        assertEquals("Remove", inventoryPage.getAddButtonText(productName));
    }
}
