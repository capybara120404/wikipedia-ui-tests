package tests.web;

import config.ConfigLoader;
import driver.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BaseWebTest {
    protected WebDriver driver;
    protected ConfigLoader config;

    @BeforeClass(alwaysRun = true)
    public void setUpWeb() {
        config = ConfigLoader.fromClasspath("config.properties");
        driver = WebDriverFactory.create(config);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownWeb() {
        if (driver != null) {
            driver.quit();
        }
    }
}
