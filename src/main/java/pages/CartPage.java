package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * CartPage - Page Object for the SauceDemo shopping cart page.
 * URL: https://www.saucedemo.com/cart.html
 */
public class CartPage extends BasePage {

    private static final Logger log = LogManager.getLogger(CartPage.class);

    // ── Locators ─────────────────────────────────────────────────────────────

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    // ── Constructor ──────────────────────────────────────────────────────────

    public CartPage(WebDriver driver) {
        super(driver);
        log.info("CartPage initialised");
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Clicks the Checkout button — returns CheckoutPage.
     */
    public CheckoutPage proceedToCheckout() {
        click(checkoutButton);
        log.info("Clicked Checkout button");
        return new CheckoutPage(driver);
    }

    /**
     * Clicks Continue Shopping — returns ProductsPage.
     */
    public ProductsPage continueShopping() {
        click(continueShoppingButton);
        log.info("Clicked Continue Shopping");
        return new ProductsPage(driver);
    }

    // ── Verifications ─────────────────────────────────────────────────────────

    /**
     * Returns the page heading (should be "Your Cart").
     */
    public String getPageTitle() {
        return getText(pageTitle);
    }

    /**
     * Returns the number of items currently in the cart.
     */
    public int getCartItemCount() {
        return cartItems.size();
    }

    /**
     * Returns true if the cart contains at least one item.
     */
    public boolean hasItems() {
        return !cartItems.isEmpty();
    }

    /**
     * Returns true if a product with the given name is in the cart.
     */
    public boolean containsProduct(String productName) {
        for (WebElement item : cartItems) {
            WebElement nameEl = item.findElement(org.openqa.selenium.By.className("inventory_item_name"));
            if (nameEl.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
}
