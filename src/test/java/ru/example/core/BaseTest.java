package ru.example.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

/**
 * Общая база для тестов: создаёт и закрывает браузер.
 *
 * JUnit 5 выполняет @BeforeEach родителя раньше @BeforeEach наследника,
 * поэтому в тесте браузер гарантированно готов. Наследникам не нужно
 * дублировать lifecycle — только свои сценарии.
 */
public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new EdgeDriver();
    }

    /**
     * quit(), а не close(): завершает сессию и останавливает драйвер.
     * Проверка на null — чтобы tearDown не падал, если setUp упал раньше.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
