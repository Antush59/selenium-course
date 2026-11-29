package ru.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ru.example.core.BasePage;

import java.util.List;

public class CheckboxesPage extends BasePage {

    private static final By CHECKBOXES = By.cssSelector("input[type='checkbox']");
    private static final By CLASS_CHECKBOX = By.className("example");

    private final String url;

    public CheckboxesPage(WebDriver driver, String url) {
        super(driver);
        this.url = url;
    }

    public CheckboxesPage open() {
        driver.get(url);
        return this;
    }

    public boolean isChecked(int index) {
        visible(CLASS_CHECKBOX);
        return getCheckboxes().get(index).isSelected();
    }

    public CheckboxesPage toggle(int index) {
        visible(CLASS_CHECKBOX);
        getCheckboxes().get(index).click();
        return this;
    }

    public int count() {
        visible(CLASS_CHECKBOX);
        return getCheckboxes().size();
    }

    private List<WebElement> getCheckboxes() {
        return driver.findElements(CHECKBOXES);
    }
}
