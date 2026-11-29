package ru.example.lesson6;

import org.junit.jupiter.api.Test;
import ru.example.core.BaseTest;
import ru.example.pages.AlertsPage;
import ru.example.pages.CheckboxesPage;
import ru.example.pages.InventoryPage;
import ru.example.pages.LoginPage;
import ru.example.pages.UploadPage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ElementsTest extends BaseTest {

    private static final String USERNAME = "standard_user";
    private static final String PASSWORD = "secret_sauce";

    private final String urlSaucedemo = "https://www.saucedemo.com/";

    @Test
    void checkDropdownList() {
        String firstProductNameLoHi = "Sauce Labs Onesie";
        double firstPriceProductLoHi = 7.99;

        InventoryPage inventoryPage = new LoginPage(driver, urlSaucedemo)
                .open().loginAs(USERNAME, PASSWORD).sortBy("lohi");

        inventoryPage.waitForFirstProduct(firstProductNameLoHi);
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        assertEquals(4, inventoryPage.getSelectCount());
        assertEquals(firstProductNameLoHi, inventoryPage.getFirstProductName());
        assertEquals(firstPriceProductLoHi, inventoryPage.getPrices().getFirst());

        String firstProductNameHiLo = "Sauce Labs Fleece Jacket";
        double firstPriceProductHiLo = 49.99;

        inventoryPage.sortBy("hilo");
        inventoryPage.waitForFirstProduct(firstProductNameHiLo);
        assertEquals(firstProductNameHiLo, inventoryPage.getFirstProductName());
        assertEquals(firstPriceProductHiLo, inventoryPage.getPrices().getFirst());

        String firstProductNameZA = "Test.allTheThings() T-Shirt (Red)";
        double firstPriceProductZA = 15.99;

        inventoryPage.sortBy("za");
        inventoryPage.waitForFirstProduct(firstProductNameZA);
        assertEquals(firstProductNameZA, inventoryPage.getFirstProductName());
        assertEquals(firstPriceProductZA, inventoryPage.getPrices().getFirst());

        String firstProductNameAZ = "Sauce Labs Backpack";
        double firstPriceProductAZ = 29.99;

        inventoryPage.sortBy("az");
        inventoryPage.waitForFirstProduct(firstProductNameAZ);
        assertEquals(firstProductNameAZ, inventoryPage.getFirstProductName());
        assertEquals(firstPriceProductAZ, inventoryPage.getPrices().getFirst());
    }

    @Test
    void testingCheckbox() {
        CheckboxesPage checkboxesPage = new CheckboxesPage(driver, "https://the-internet.herokuapp.com/checkboxes").open();

        assertEquals(2, checkboxesPage.count());
        assertTrue(checkboxesPage.isChecked(1));
        assertFalse(checkboxesPage.isChecked(0));

        checkboxesPage.toggle(0);

        assertTrue(checkboxesPage.isChecked(1));
        assertTrue(checkboxesPage.isChecked(0));

        checkboxesPage.toggle(1);

        assertFalse(checkboxesPage.isChecked(1));
        assertTrue(checkboxesPage.isChecked(0));

        checkboxesPage.toggle(0);
        checkboxesPage.toggle(1);

        assertTrue(checkboxesPage.isChecked(1));
        assertFalse(checkboxesPage.isChecked(0));
    }

    @Test
    void jsAlerts() {
        AlertsPage alertsPage = new AlertsPage(driver, "https://the-internet.herokuapp.com/javascript_alerts").open();

        assertEquals("https://the-internet.herokuapp.com/javascript_alerts", driver.getCurrentUrl());

        alertsPage.clickAlert();
        assertEquals("I am a JS Alert", alertsPage.getAlertText());
        alertsPage.accept();
        assertEquals("You successfully clicked an alert", alertsPage.getResult());

        alertsPage.clickConfirm();
        assertEquals("I am a JS Confirm", alertsPage.getAlertText());
        alertsPage.accept();
        assertEquals("You clicked: Ok", alertsPage.getResult());

        alertsPage.clickConfirm();
        assertEquals("I am a JS Confirm", alertsPage.getAlertText());
        alertsPage.dismiss();
        assertEquals("You clicked: Cancel", alertsPage.getResult());

        alertsPage.clickPrompt();
        assertEquals("I am a JS prompt", alertsPage.getAlertText());
        String text = "Hi, my name is Anton";
        alertsPage.typeAndAccept(text);
        assertEquals("You entered: Hi, my name is Anton", alertsPage.getResult());


        alertsPage.clickPrompt();
        assertEquals("I am a JS prompt", alertsPage.getAlertText());
        alertsPage.dismiss();
        assertEquals("You entered: null", alertsPage.getResult());
    }

    @Test
    void uploadFileTesting() throws IOException {
        String nameFile = "result";
        Path file = Files.createTempFile(nameFile, ".txt");
        Files.writeString(file, "testing from test.txt");

        UploadPage uploadPage = new UploadPage(driver, "https://the-internet.herokuapp.com/upload").open();

        assertEquals("https://the-internet.herokuapp.com/upload", driver.getCurrentUrl());

        uploadPage.upload(file);

        assertTrue(uploadPage.getUploadedFileName().contains(nameFile));
    }
}
