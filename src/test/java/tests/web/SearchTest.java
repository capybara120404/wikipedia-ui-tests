package tests.web;

import org.testng.annotations.Test;
import pages.web.HomePage;
import pages.web.SearchResultsPage;

import static org.testng.Assert.assertTrue;

public final class SearchTest extends BaseWebTest {
    @Test
    public void searchReturnsResults() {
        HomePage homePage = new HomePage(driver, config);
        homePage.open();

        SearchResultsPage resultsPage = homePage.search("software testing techniques");

        assertTrue(resultsPage.countResults() > 0);
    }
}
