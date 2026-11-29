package ru.example.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.example.core.BasePage;

public class AlertsPage extends BasePage {

    private static final By JS_ALERT = By.cssSelector("[onclick='jsAlert()']");
    private static final By JS_CONFIRM = By.cssSelector("[onclick='jsConfirm()']");
    private static final By JS_PROMPT = By.cssSelector("[onclick='jsPrompt()']");
    private static final By RESULT = By.id("result");

    private final String url;
    private Alert currentAlert;

    public AlertsPage(WebDriver driver, String url) {
        super(driver);
        this.url = url;
    }

    public AlertsPage open() {
        driver.get(url);
        return this;
    }

    public AlertsPage clickAlert() {
        clickable(JS_ALERT).click();
        currentAlert = wait.until(ExpectedConditions.alertIsPresent());
        return this;
    }

    public AlertsPage clickConfirm() {
        clickable(JS_CONFIRM).click();
        currentAlert = wait.until(ExpectedConditions.alertIsPresent());
        return this;
    }

    public AlertsPage clickPrompt() {
        clickable(JS_PROMPT).click();
        currentAlert = wait.until(ExpectedConditions.alertIsPresent());
        return this;
    }

    public AlertsPage accept() {
        requireAlert();
        currentAlert.accept();
        currentAlert = null;
        return this;
    }

    public AlertsPage dismiss() {
        requireAlert();
        currentAlert.dismiss();
        currentAlert = null;
        return this;
    }

    public AlertsPage typeAndAccept(String text) {
        requireAlert();
        currentAlert.sendKeys(text);
        currentAlert.accept();
        currentAlert = null;
        return this;
    }

    public String getAlertText() {
        return currentAlert.getText();
    }

    public String getResult() {
        wait.until(d -> !d.findElement(RESULT).getText().isEmpty());
        return driver.findElement(RESULT).getText();
    }

    private Alert requireAlert() {
        if (currentAlert == null) {
            throw new IllegalStateException("Сначала откройте alert");
        }
        return currentAlert;
    }
}
