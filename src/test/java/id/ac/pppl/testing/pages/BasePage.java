package id.ac.pppl.testing.pages;

import id.ac.pppl.testing.config.ConfigReader;
import id.ac.pppl.testing.driver.DriverFactory;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait", 10)));
    }

    protected String url(String path) {
        if (path == null || path.isBlank()) return ConfigReader.baseUrl();
        if (path.startsWith("http")) return path;
        return ConfigReader.baseUrl() + (path.startsWith("/") ? path : "/" + path);
    }

    public void open(String path) {
        driver.get(url(path));
    }

    public void openAdminPageWithSession(String path) {
        driver.get(url("/admin/login.html"));
        ((JavascriptExecutor) driver).executeScript("window.sessionStorage.setItem('adminLoggedIn', 'true');");
        driver.get(url(path));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        WebElement element = clickable(locator);
        scrollToCenter(element);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (WebDriverException e) {
            jsClick(element);
        }
    }

    protected void scrollToCenter(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                element
        );
        wait.until(d -> element.isDisplayed());
    }

    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void clearAndType(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value == null ? "" : value);
    }

    protected void clear(By locator) {
        WebElement element = visible(locator);
        element.clear();
    }

    protected String text(By locator) {
        return visible(locator).getText().trim();
    }

    protected String value(By locator) {
        return visible(locator).getAttribute("value");
    }

    protected void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    protected boolean bodyContains(String expectedText) {
        try {
            return driver.findElement(By.tagName("body")).getText().contains(expectedText);
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isVisible(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    protected List<WebElement> elements(By locator) {
        return driver.findElements(locator);
    }

    protected void waitUntilUrlContains(String partialUrl) {
        wait.until(ExpectedConditions.urlContains(partialUrl));
    }

    protected void waitUntilTextPresent(By locator, String expectedText) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, expectedText));
    }

    protected void waitUntilAnyTextPresent(String expectedText) {
        By locator = By.xpath("//*[contains(normalize-space(), " + xpathLiteral(expectedText) + ")]");
        visible(locator);
    }

    protected void setValueByJavaScript(By locator, String value) {
        WebElement element = visible(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', {bubbles:true})); arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                element,
                value
        );
    }

    protected String xpathLiteral(String text) {
        if (text == null) return "''";
        if (!text.contains("'")) return "'" + text + "'";
        if (!text.contains("\"")) return "\"" + text + "\"";
        return "concat('" + text.replace("'", "',\"'\",'") + "')";
    }

    protected void assertElementVisible(By locator, String message) {
        Assertions.assertTrue(isVisible(locator), message);
    }

    protected void assertCurrentUrlContains(String expectedPart) {
        Assertions.assertTrue(driver.getCurrentUrl().contains(expectedPart),
                "URL saat ini tidak mengandung '" + expectedPart + "'. URL aktual: " + driver.getCurrentUrl());
    }

    protected boolean pageContains(String expectedText) {
        return driver.getPageSource().contains(expectedText);
    }

    protected void waitForToastContaining(String text) {
        By toast = By.xpath("//*[contains(@class,'toast') and contains(normalize-space(), " + xpathLiteral(text) + ")]");
        visible(toast);
    }
}
