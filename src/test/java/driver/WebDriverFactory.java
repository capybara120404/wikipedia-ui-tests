package driver;

import config.ConfigLoader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.Locale;

public final class WebDriverFactory {
    private WebDriverFactory() {
    }

    public static WebDriver create(ConfigLoader config) {
        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }

        String browser = config.required("browser").trim().toLowerCase(Locale.ROOT);
        if (browser.equals("chrome")) {
            return createChrome(config);
        }

        throw new IllegalStateException("Unsupported browser: " + browser);
    }

    private static WebDriver createChrome(ConfigLoader config) {
        ChromeOptions options = new ChromeOptions();
        if (config.booleanValue("headless", false)) {
            options.addArguments("--headless=new");
        }

        ChromeDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(config.intValue("web.timeout.seconds", 30)));
        return driver;
    }
}
