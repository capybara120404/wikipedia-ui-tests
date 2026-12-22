package tests.web;

import org.testng.annotations.Test;
import pages.web.ArticlePage;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public final class NavigationTest extends BaseWebTest {
    @Test
    public void viewHistoryOpensFromArticle() {
        ArticlePage articlePage = new ArticlePage(driver, config);
        articlePage.open("/wiki/Java_(programming_language)");
        articlePage.openHistory();

        String heading = articlePage.getHeadingText();

        assertTrue(articlePage.isHistoryPage());
        assertFalse(heading.isBlank());
    }
}
