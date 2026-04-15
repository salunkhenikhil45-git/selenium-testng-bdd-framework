package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * WaitHelper - centralised explicit wait utilities.
 * All waits use the timeout defined in config.properties (explicit.wait).
 * Using explicit waits alongside implicit waits is intentional:
 *   - Implicit wait handles general element presence
 *   - Explicit wait handles specific conditions (clickable, visible, etc.)
 */
public class WaitHelper {

    private static final Logger log = LogManager.getLogger(WaitHelper.class);
    private final WebDriverWait wait;

    public WaitHelper(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    /**
     * Waits until the element is visible on screen.
     */
    public WebElement waitForVisibility(WebElement element) {
        log.debug("Waiting for element to be visible: {}", element);
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Waits until the element is clickable (visible + enabled).
     */
    public WebElement waitForClickable(WebElement element) {
        log.debug("Waiting for element to be clickable: {}", element);
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Waits until the element located by the given By locator is visible.
     */
    public WebElement waitForVisibilityByLocator(By locator) {
        log.debug("Waiting for visibility by locator: {}", locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits until the page title contains the given text.
     */
    public boolean waitForTitleContains(String titleFragment) {
        log.debug("Waiting for page title to contain: {}", titleFragment);
        return wait.until(ExpectedConditions.titleContains(titleFragment));
    }

    /**
     * Waits until the element's text contains the expected string.
     */
    public boolean waitForTextInElement(WebElement element, String text) {
        log.debug("Waiting for text '{}' in element", text);
        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    /**
     * Waits until the element is no longer visible (e.g. a loading spinner disappears).
     */
    public boolean waitForInvisibility(WebElement element) {
        log.debug("Waiting for element to become invisible");
        return wait.until(ExpectedConditions.invisibilityOf(element));
    }

    /**
     * Waits until the URL contains the given fragment (useful after navigation/redirect).
     */
    public boolean waitForUrlContains(String urlFragment) {
        log.debug("Waiting for URL to contain: {}", urlFragment);
        return wait.until(ExpectedConditions.urlContains(urlFragment));
    }
}
