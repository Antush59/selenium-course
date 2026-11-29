package ru.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import ru.example.core.BasePage;

import java.util.List;

public class InventoryPage extends BasePage {

    private static final By TITLE = By.cssSelector("[data-test='title']");
    private static final By BADGE = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By INVENTORY_ITEM = By.cssSelector("[data-test='inventory-item']");
    private static final By INVENTORY_ITEM_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By INVENTORY_ITEM_PRICE = By.cssSelector("[data-test='inventory-item-price']");
    private static final By SELECT = By.cssSelector("[data-test='product-sort-container']");

    public InventoryPage(WebDriver driver) {
        super(driver);
        visible(TITLE);
    }

    public int getProductCount() {
        return driver.findElements(INVENTORY_ITEM).size();
    }

    public InventoryPage addToCart(String productName) {
        findCard(productName).findElement(By.cssSelector("button")).click();
        return this;
    }

    public String getAddButtonText(String productName) {
        return findCard(productName).findElement(By.cssSelector("button")).getText();
    }

    public int getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(BADGE);
        return badges.isEmpty() ? 0 : Integer.parseInt(badges.getFirst().getText());
    }

    public String getFirstProductName() {
        return driver.findElements(INVENTORY_ITEM_NAME).stream()
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Товаров нет в каталоге!"))
                .getText();
    }

    public InventoryPage sortBy(String value) {
        new Select(driver.findElement(SELECT)).selectByValue(value);
        return this;
    }

    public int getSelectCount() {
        return new Select(driver.findElement(SELECT)).getOptions().size();
    }

    public List<Double> getPrices() {
        return driver.findElements(INVENTORY_ITEM_PRICE).stream()
                .map(WebElement::getText)
                .map(s -> s.replace("$", ""))
                .map(Double::parseDouble)
                .toList();
    }

    public void waitForFirstProduct(String expectedName) {
        wait.until(d -> d.findElement(INVENTORY_ITEM_NAME).getText().equals(expectedName));
    }

    private WebElement findCard(String productName) {
        return driver.findElements(INVENTORY_ITEM).stream()
                .filter(item -> item.findElement(INVENTORY_ITEM_NAME).getText().equals(productName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Товар не найден: " + productName));
    }
}
