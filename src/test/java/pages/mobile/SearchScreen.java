
package pages.mobile;

import config.ConfigLoader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class SearchScreen {

    private final AndroidDriver driver;
    private final WebDriverWait wait;
    private final ConfigLoader config;

    private final By searchCard = AppiumBy.id("org.wikipedia:id/search_card");

    private final By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");

    public SearchScreen(AndroidDriver driver, ConfigLoader config) {
        if (driver == null) {
            throw new IllegalArgumentException("driver must not be null");
        }

        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }

        this.driver = driver;
        this.config = config;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        config.intValue("mobile.timeout.seconds", 20)));
    }

    public SearchScreen typeQuery(String query) {
        if (query == null || query.isBlank()) {
            throw new IllegalArgumentException("query must not be blank");
        }

        if (driver.findElements(searchInput).isEmpty()) {
            wait.until(
                    ExpectedConditions.elementToBeClickable(searchCard)).click();
        }

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput));

        input.click();
        input.clear();
        input.sendKeys(query);

        return this;
    }

    public boolean isResultDisplayed(String title) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        resultByTitle(title)))
                .isDisplayed();
    }

    public ArticleScreen openResult(String title) {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        resultByTitle(title)))
                .click();

        return new ArticleScreen(driver, config);
    }

    private By resultByTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }

        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + title + "\")");
    }
}
