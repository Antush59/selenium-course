package ru.example.bdd;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

/**
 * Hooks — аналог @BeforeEach/@AfterEach, но для сценариев Cucumber.
 *
 * JUnit-аннотации здесь не работают: Cucumber не запускает JUnit-lifecycle
 * для glue-классов. Поэтому браузер создаётся и закрывается здесь.
 */
public class Hooks {

    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @Before
    public void openBrowser() {
        context.setDriver(new EdgeDriver());
    }

    /**
     * Скриншот прикладывается к отчёту только при падении.
     * Сначала снимаем, потом закрываем браузер — иначе снимать будет нечего.
     */
    @After
    public void closeBrowser(Scenario scenario) {
        WebDriver driver = context.driver();

        if (driver != null && scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "failure");
        }

        context.quit();
    }
}
