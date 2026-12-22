package pages.web;

import config.ConfigLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class ArticlePage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;
    private final By firstHeading = By.id("firstHeading");
    private final By historyTab = By.cssSelector("#ca-history a");

    public ArticlePage(WebDriver driver, ConfigLoader config) {
        if (driver == null) {
            throw new IllegalArgumentException("driver must not be null");
        }
        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }

        this.driver = driver;
        this.baseUrl = config.required("base.url").trim();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(config.intValue("web.timeout.seconds", 15)));
    }

    public ArticlePage open(String articlePath) {
        if (articlePath == null || articlePath.isBlank() || !articlePath.startsWith("/")) {
            throw new IllegalArgumentException("articlePath must start with /");
        }

        driver.get(normalizedBaseUrl() + articlePath);
        return this;
    }

    public String getHeadingText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstHeading)).getText();
    }

    public void openHistory() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(historyTab));
        link.click();
        wait.until(ExpectedConditions.urlContains("action=history"));
    }

    public boolean isHistoryPage() {
        return driver.getCurrentUrl().contains("action=history");
    }

    private String normalizedBaseUrl() {
        if (baseUrl.endsWith("/")) {
            return baseUrl.substring(0, baseUrl.length() - 1);
        }
        return baseUrl;
    }
}
