package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * CheckoutPage - Page Object for the SauceDemo checkout information page.
 * URL: https://www.saucedemo.com/checkout-step-one.html
 */
public class CheckoutPage extends BasePage {

    private static final Logger log = LogManager.getLogger(CheckoutPage.class);

    // ── Locators ─────────────────────────────────────────────────────────────

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(className = "title")
    private WebElement pageTitle;

    // ── Constructor ──────────────────────────────────────────────────────────

    public CheckoutPage(WebDriver driver) {
        super(driver);
        log.info("CheckoutPage initialised");
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Fills in the checkout form and clicks Continue.
     */
    public CheckoutOverviewPage fillDetailsAndContinue(String firstName, String lastName, String postalCode) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(postalCodeField, postalCode);
        click(continueButton);
        log.info("Filled checkout details: {} {}, {}", firstName, lastName, postalCode);
        return new CheckoutOverviewPage(driver);
    }

    /**
     * Clicks Continue without filling any fields — triggers validation error.
     */
    public void clickContinueWithoutDetails() {
        click(continueButton);
        log.info("Clicked Continue without filling details");
    }

    // ── Verifications ─────────────────────────────────────────────────────────

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
