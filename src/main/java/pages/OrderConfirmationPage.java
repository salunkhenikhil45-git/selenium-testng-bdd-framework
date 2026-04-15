package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * OrderConfirmationPage - Page Object for the order success confirmation page.
 * URL: https://www.saucedemo.com/checkout-complete.html
 */
public class OrderConfirmationPage extends BasePage {

    private static final Logger log = LogManager.getLogger(OrderConfirmationPage.class);

    @FindBy(className = "complete-header")
    private WebElement confirmationHeader;

    @FindBy(className = "complete-text")
    private WebElement confirmationText;

    @FindBy(id = "back-to-products")
    private WebElement backToProductsButton;

    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
        log.info("OrderConfirmationPage initialised");
    }

    public String getConfirmationHeader() {
        return getText(confirmationHeader);
    }

    public String getConfirmationText() {
        return getText(confirmationText);
    }

    public boolean isOrderConfirmed() {
        return isDisplayed(confirmationHeader)
                && getConfirmationHeader().equalsIgnoreCase("Thank you for your order!");
    }

    public ProductsPage backToProducts() {
        click(backToProductsButton);
        return new ProductsPage(driver);
    }
}
