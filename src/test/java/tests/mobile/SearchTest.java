package tests.mobile;

import org.testng.annotations.Test;
import pages.mobile.MainScreen;
import pages.mobile.SearchScreen;

import static org.testng.Assert.assertTrue;

public final class SearchTest extends BaseMobileTest {
    @Test
    public void searchReturnsResults() {
        MainScreen mainScreen = new MainScreen(driver, config);
        SearchScreen searchScreen = mainScreen.openSearch();
        searchScreen.typeQuery("java");

        assertTrue(searchScreen.isResultDisplayed("Java (programming language)"));
    }
}
