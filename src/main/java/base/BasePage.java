package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitHelper;

/**
 * BasePage - parent class for all Page Object classes.
 *
 * Provides:
 *   - WebDriver and WaitHelper instances
 *   - PageFactory initialisation (so @FindBy annotations work in child pages)
 *   - Reusable low-level actions (click, type, getText, scrollIntoView)
 *
 * Every Page Object should extend this class.
 */
public class BasePage {

    protected WebDriver driver;
    protected WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(BasePage.class);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        // Initialises @FindBy WebElement fields in all child page classes
        PageFactory.initElements(driver, this);
    }

    // ── Reusable Actions ─────────────────────────────────────────────────────

    /**
     * Waits for element to be clickable, then clicks it.
     */
    protected void click(WebElement element) {
        waitHelper.waitForClickable(element);
        element.click();
        log.debug("Clicked element: {}", element);
    }

    /**
     * Clears any existing text, then types the given value.
     */
    protected void type(WebElement element, String text) {
        waitHelper.waitForVisibility(element);
        element.clear();
        element.sendKeys(text);
        log.debug("Typed '{}' into element", text);
    }

    /**
     * Returns the trimmed visible text of the element.
     */
    protected String getText(WebElement element) {
        waitHelper.waitForVisibility(element);
        return element.getText().trim();
    }

    /**
     * Returns true if the element is displayed on the page.
     */
    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Scrolls the element into view using JavaScript.
     * Useful when elements are off-screen and click() fails.
     */
    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        log.debug("Scrolled element into view");
    }

    /**
     * Returns the current page URL.
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Returns the current page title.
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
}
