package tests.mobile;

import config.ConfigLoader;
import driver.AppiumDriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public abstract class BaseMobileTest {
    protected AndroidDriver driver;
    protected ConfigLoader config;

    @BeforeClass(alwaysRun = true)
    public void setUpMobile() {
        config = ConfigLoader.fromClasspath("config.properties");
        driver = AppiumDriverFactory.create(config);
    }

    @BeforeMethod(alwaysRun = true)
    public void restartApp() {
        if (driver == null) {
            return;
        }
        String appPackage = config.required("wikipedia.app.package");
        driver.terminateApp(appPackage);
        driver.activateApp(appPackage);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownMobile() {
        if (driver != null) {
            driver.quit();
        }
    }
}
