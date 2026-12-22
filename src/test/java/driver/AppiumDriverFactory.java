package driver;

import config.ConfigLoader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public final class AppiumDriverFactory {
    private AppiumDriverFactory() {
    }

    public static AndroidDriver create(ConfigLoader config) {
        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(config.required("android.platform.name"))
                .setAutomationName(config.required("android.automation.name"))
                .setDeviceName(config.required("android.device.name"))
                .setAppPackage(config.required("wikipedia.app.package"))
                .setAppActivity(config.required("wikipedia.app.activity"))
                .setNoReset(config.booleanValue("android.no.reset", true))
                .setNewCommandTimeout(Duration.ofSeconds(120))
                .autoGrantPermissions();

        try {
            return new AndroidDriver(URI.create(config.required("appium.server.url")).toURL(), options);
        } catch (MalformedURLException exception) {
            throw new IllegalStateException("Invalid Appium server URL", exception);
        }
    }
}
