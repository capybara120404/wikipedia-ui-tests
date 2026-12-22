package tests.web;

import org.testng.annotations.Test;
import pages.web.HomePage;

import static org.testng.Assert.assertTrue;

public final class HomePageTest extends BaseWebTest {
    @Test
    public void homePageDisplaysTitleAndSearchInput() {
        HomePage homePage = new HomePage(driver, config);
        homePage.open();

        assertTrue(homePage.getTitle().contains("Wikipedia"));
        assertTrue(homePage.isSearchInputDisplayed());
    }
}
