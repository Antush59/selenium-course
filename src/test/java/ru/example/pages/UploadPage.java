package ru.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.example.core.BasePage;

import java.nio.file.Path;

public class UploadPage extends BasePage {

    private static final By FILE_UPLOAD = By.id("file-upload");
    private static final By FILE_SUBMIT = By.id("file-submit");
    private static final By UPLOADED_FILE = By.id("uploaded-files");


    private final String url;

    public UploadPage(WebDriver driver, String url) {
        super(driver);
        this.url = url;
    }

    public UploadPage open() {
        driver.get(url);
        return this;
    }

    public UploadPage upload(Path file) {
        visible(FILE_UPLOAD).sendKeys(file.toAbsolutePath().toString());
        clickable(FILE_SUBMIT).click();
        return this;
    }

    public String getUploadedFileName() {
        return visible(UPLOADED_FILE).getText().trim();
    }
}
