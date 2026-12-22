package tests.mobile;

import org.testng.annotations.Test;
import pages.mobile.MainScreen;

import static org.testng.Assert.assertTrue;

public final class AppLaunchTest extends BaseMobileTest {
    @Test
    public void mainScreenIsDisplayed() {
        MainScreen mainScreen = new MainScreen(driver, config);
        assertTrue(mainScreen.isDisplayed());
    }
}
