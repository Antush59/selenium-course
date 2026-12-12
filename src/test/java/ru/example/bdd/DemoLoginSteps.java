package ru.example.bdd;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import ru.example.examples.pages.DemoCatalogPage;
import ru.example.examples.pages.DemoLoginPage;

import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Шаги демо-сценария. Это слой теста: здесь можно и нужно проверять результат.
 * Page Objects по-прежнему не содержат assert — они только умеют работать со страницей.
 */
public class DemoLoginSteps {

    private final ScenarioContext context;

    private DemoLoginPage loginPage;
    private DemoCatalogPage catalog;

    public DemoLoginSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("the demo shop login page is open")
    public void openLoginPage() {
        String url = Paths.get("src/test/resources/demo-login.html")
                .toAbsolutePath().toUri().toString();

        loginPage = new DemoLoginPage(context.driver(), url).open();
    }

    /**
     * Успешный вход: Page Object возвращает следующую страницу.
     * Сохраняем её в поле, чтобы следующий шаг мог проверить результат.
     */
    @When("I log in as {string} with password {string}")
    public void logIn(String username, String password) {
        catalog = loginPage.loginAs(username, password);
    }

    /**
     * Неуспешный вход: остаёмся на странице логина.
     * Отдельный шаг нужен, потому что намерение другое — мы ожидаем ошибку.
     */
    @When("I try to log in as {string} with password {string}")
    public void tryToLogIn(String username, String password) {
        loginPage = loginPage.loginExpectingFailure(username, password);
    }

    @Then("the catalog is shown")
    public void catalogIsShown() {
        assertEquals("Catalog", catalog.getTitle());
    }

    @Then("the login error is {string}")
    public void loginErrorIs(String expected) {
        assertEquals(expected, loginPage.getError());
    }
}
