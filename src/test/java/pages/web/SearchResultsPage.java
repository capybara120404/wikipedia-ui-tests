package pages.web;

import config.ConfigLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public final class SearchResultsPage {
    private final WebDriverWait wait;
    private final By resultItems = By.cssSelector(".mw-search-result, .searchresult, .searchResult");

    public SearchResultsPage(WebDriver driver, ConfigLoader config) {
        if (driver == null) {
            throw new IllegalArgumentException("driver must not be null");
        }
        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(config.intValue("web.timeout.seconds", 15)));
    }

    public int countResults() {
        List<WebElement> results = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(resultItems, 0));
        return results.size();
    }
}
