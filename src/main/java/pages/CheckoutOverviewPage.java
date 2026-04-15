package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * CheckoutOverviewPage - Page Object for the order summary/overview step.
 * URL: https://www.saucedemo.com/checkout-step-two.html
 */
public class CheckoutOverviewPage extends BasePage {

    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
        log.info("CheckoutOverviewPage initialised");
    }

    public OrderConfirmationPage clickFinish() {
        click(finishButton);
        log.info("Clicked Finish — order placed");
        return new OrderConfirmationPage(driver);
    }

    public ProductsPage clickCancel() {
        click(cancelButton);
        return new ProductsPage(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public String getOrderTotal() {
        return getText(totalLabel);
    }
}
