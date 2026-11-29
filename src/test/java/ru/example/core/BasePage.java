package ru.example.core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * База для всех страниц: хранит драйвер и ожидания.
 *
 * Почему ожидания здесь: страница сама отвечает за то, чтобы дождаться своих
 * элементов. Тест не должен знать про WebDriverWait и таймауты.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Ждёт, пока элемент появится И станет видимым, затем возвращает его.
     * Если за 10 секунд не дождались — TimeoutException с локатором в сообщении.
     */
    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Ждёт кликабельности: элемент виден, активен и не перекрыт.
     * Надёжнее, чем click() по просто найденному элементу — не ловит
     * ElementClickInterceptedException на анимациях и оверлеях.
     */
    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
}
