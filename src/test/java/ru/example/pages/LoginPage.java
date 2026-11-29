package ru.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.example.core.BasePage;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.cssSelector("[data-test='username']");
    private static final By PASSWORD = By.cssSelector("[data-test='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("[data-test='login-button']");
    private static final By ERROR = By.cssSelector("[data-test='error']");

    private final String url;

    public LoginPage(WebDriver driver, String url) {
        super(driver);
        this.url = url;
    }

    public LoginPage open() {
        driver.get(url);
        return this;
    }

    public LoginPage typeUsername(String value) {
        visible(USERNAME).sendKeys(value);
        return this;
    }

    public LoginPage typePassword(String value) {
        visible(PASSWORD).sendKeys(value);
        return this;
    }

    public InventoryPage loginAs(String username, String password) {
        submit(username, password);
        return new InventoryPage(driver);
    }

    public LoginPage loginExpectingFailure(String username, String password) {
        submit(username, password);
        return this;
    }

    public String getError() {
        return visible(ERROR).getText();
    }

    public boolean isLoaded() {
        return visible(By.className("login_wrapper-inner")).isDisplayed();
    }

    private void submit(String username, String password) {
        typeUsername(username);
        typePassword(password);
        clickable(LOGIN_BUTTON).click();
    }
}
