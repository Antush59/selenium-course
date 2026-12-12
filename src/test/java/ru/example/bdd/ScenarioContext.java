package ru.example.bdd;

import org.openqa.selenium.WebDriver;

/**
 * Состояние одного сценария.
 *
 * Cucumber создаёт экземпляры glue-классов на каждый сценарий. Если Hooks и
 * Steps объявляют в конструкторе один и тот же ScenarioContext, PicoContainer
 * подставит один и тот же объект. Так шаги видят браузер, созданный в @Before,
 * и не таскают WebDriver через static-поля.
 */
public class ScenarioContext {

    private WebDriver driver;

    public WebDriver driver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public void quit() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
