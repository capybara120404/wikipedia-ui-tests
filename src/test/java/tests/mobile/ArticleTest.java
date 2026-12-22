package tests.mobile;

import org.testng.annotations.Test;
import pages.mobile.ArticleScreen;
import pages.mobile.MainScreen;
import pages.mobile.SearchScreen;

import static org.testng.Assert.assertTrue;

public final class ArticleTest extends BaseMobileTest {
    @Test
    public void openArticleFromSearch() {
        MainScreen mainScreen = new MainScreen(driver, config);
        SearchScreen searchScreen = mainScreen.openSearch();
        searchScreen.typeQuery("java");

        ArticleScreen articleScreen = searchScreen.openResult("Java (programming language)");

        assertTrue(articleScreen.isOpened());
    }
}
