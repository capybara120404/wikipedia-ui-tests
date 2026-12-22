package pages.mobile;

import config.ConfigLoader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class ArticleScreen {
    private final AndroidDriver driver;
    private final WebDriverWait wait;
    private final By pageWebView = AppiumBy.id("org.wikipedia:id/page_web_view");

    public ArticleScreen(AndroidDriver driver, ConfigLoader config) {
        if (driver == null) {
            throw new IllegalArgumentException("driver must not be null");
        }
        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(config.intValue("mobile.timeout.seconds", 20)));
    }

    public boolean isOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageWebView));
        String activity = driver.currentActivity();
        return activity != null && activity.contains("PageActivity");
    }
}
