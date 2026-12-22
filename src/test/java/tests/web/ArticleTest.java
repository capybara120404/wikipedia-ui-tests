package tests.web;

import org.testng.annotations.Test;
import pages.web.ArticlePage;

import static org.testng.Assert.assertTrue;

public final class ArticleTest extends BaseWebTest {
    @Test
    public void knownArticleDisplaysExpectedTitle() {
        ArticlePage articlePage = new ArticlePage(driver, config);
        articlePage.open("/wiki/Java_(programming_language)");

        assertTrue(articlePage.getHeadingText().contains("Java"));
    }
}
