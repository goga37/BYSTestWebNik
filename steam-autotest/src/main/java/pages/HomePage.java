package pages;

import config.ConfigReader;
import driver.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage {
    private WebDriver driver;

    private By languageDropdown = By.id("language_pulldown");
    private By languageOptions = By.cssSelector("#language_dropdown a");

    public HomePage() {
        this.driver = DriverSingleton.getDriver();
    }

    public void open() {
        driver.get(ConfigReader.getBaseUrl());
    }

    public void openLanguageDropdown() {
        driver.findElement(languageDropdown).click();
    }

    public boolean isNorwegianPresent() {
        List<WebElement> langs = driver.findElements(languageOptions);
        return langs.stream().anyMatch(e -> e.getText().toLowerCase().contains("norsk"));
    }
}
