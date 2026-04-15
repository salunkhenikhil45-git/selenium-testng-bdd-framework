package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage - Page Object for the SauceDemo login screen.
 * URL: https://www.saucedemo.com
 *
 * Follows the Page Object Model (POM) pattern:
 *   - @FindBy locators are declared as fields
 *   - Public methods represent user actions on this page
 *   - No assertions here — assertions belong in the test/step-definition layer
 */
public class LoginPage extends BasePage {

    private static final Logger log = LogManager.getLogger(LoginPage.class);

    // ── Locators ─────────────────────────────────────────────────────────────

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    // ── Constructor ──────────────────────────────────────────────────────────

    public LoginPage(WebDriver driver) {
        super(driver);
        log.info("LoginPage initialised");
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Enters the username into the username field.
     */
    public void enterUsername(String username) {
        type(usernameField, username);
        log.info("Entered username: {}", username);
    }

    /**
     * Enters the password into the password field.
     */
    public void enterPassword(String password) {
        type(passwordField, password);
        log.info("Entered password");
    }

    /**
     * Clicks the Login button and returns the next page (ProductsPage).
     * Returns ProductsPage so tests can chain actions after login.
     */
    public ProductsPage clickLoginButton() {
        click(loginButton);
        log.info("Clicked login button");
        return new ProductsPage(driver);
    }

    /**
     * Full login action in one call — enters credentials and clicks Login.
     */
    public ProductsPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLoginButton();
    }

    // ── Verifications (return values, not assertions) ─────────────────────────

    /**
     * Returns true if the error message element is visible.
     */
    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    /**
     * Returns the text of the error message shown after failed login.
     */
    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
