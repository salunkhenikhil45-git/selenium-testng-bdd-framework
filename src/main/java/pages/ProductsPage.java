package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * ProductsPage - Page Object for the SauceDemo products/inventory page.
 * URL: https://www.saucedemo.com/inventory.html
 */
public class ProductsPage extends BasePage {

    private static final Logger log = LogManager.getLogger(ProductsPage.class);

    // ── Locators ─────────────────────────────────────────────────────────────

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    // ── Constructor ──────────────────────────────────────────────────────────

    public ProductsPage(WebDriver driver) {
        super(driver);
        log.info("ProductsPage initialised");
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Adds the first product to cart by clicking its "Add to cart" button.
     */
    public void addFirstProductToCart() {
        WebElement addButton = productItems.get(0)
                .findElement(org.openqa.selenium.By.cssSelector("button[data-test^='add-to-cart']"));
        click(addButton);
        log.info("Added first product to cart");
    }

    /**
     * Adds a product to cart by its exact name.
     */
    public void addProductToCartByName(String productName) {
        for (WebElement item : productItems) {
            WebElement nameEl = item.findElement(org.openqa.selenium.By.className("inventory_item_name"));
            if (nameEl.getText().equalsIgnoreCase(productName)) {
                WebElement addButton = item.findElement(
                        org.openqa.selenium.By.cssSelector("button[data-test^='add-to-cart']"));
                click(addButton);
                log.info("Added product to cart: {}", productName);
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    /**
     * Clicks the shopping cart icon — navigates to CartPage.
     */
    public CartPage goToCart() {
        click(cartIcon);
        log.info("Navigated to cart");
        return new CartPage(driver);
    }

    // ── Verifications ─────────────────────────────────────────────────────────

    /**
     * Returns the page heading text (should be "Products").
     */
    public String getPageTitle() {
        return getText(pageTitle);
    }

    /**
     * Returns true if the Products page is loaded (title is visible).
     */
    public boolean isLoaded() {
        return isDisplayed(pageTitle);
    }

    /**
     * Returns the number shown on the cart badge (items added to cart).
     * Returns 0 if the badge is not visible (empty cart).
     */
    public int getCartItemCount() {
        try {
            return Integer.parseInt(getText(cartBadge));
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Returns the total number of products displayed on the page.
     */
    public int getTotalProductCount() {
        return productItems.size();
    }
}
