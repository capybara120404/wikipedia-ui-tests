package pages.web;

import config.ConfigLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final ConfigLoader config;
    private final String baseUrl;
    private final By searchInput = By.id("searchInput");

    public HomePage(WebDriver driver, ConfigLoader config) {
        if (driver == null) {
            throw new IllegalArgumentException("driver must not be null");
        }
        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }

        this.driver = driver;
        this.config = config;
        this.baseUrl = config.required("base.url").trim();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(config.intValue("web.timeout.seconds", 15)));
    }

    public HomePage open() {
        driver.get(baseUrl);
        return this;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean isSearchInputDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).isDisplayed();
    }

    public SearchResultsPage search(String query) {
        if (query == null || query.isBlank()) {
            throw new IllegalArgumentException("query must not be blank");
        }

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.clear();
        input.sendKeys(query, Keys.ENTER);
        return new SearchResultsPage(driver, config);
    }
}
