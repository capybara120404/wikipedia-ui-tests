package pages.mobile;

import config.ConfigLoader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class MainScreen {

    private final AndroidDriver driver;
    private final WebDriverWait wait;
    private final ConfigLoader config;

    private final By searchTab = AppiumBy.id("org.wikipedia:id/nav_tab_search");

    public MainScreen(AndroidDriver driver, ConfigLoader config) {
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
                Duration.ofSeconds(config.intValue("mobile.timeout.seconds", 20)));
    }

    public boolean isDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchTab)).isDisplayed();
    }

    public SearchScreen openSearch() {
        wait.until(
                ExpectedConditions.elementToBeClickable(searchTab)).click();

        return new SearchScreen(driver, config);
    }
}
