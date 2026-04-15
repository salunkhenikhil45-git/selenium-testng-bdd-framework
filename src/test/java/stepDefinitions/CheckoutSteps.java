package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.*;
import utils.ConfigReader;
import utils.DriverManager;

/**
 * CheckoutSteps - BDD step definitions for Checkout.feature
 */
public class CheckoutSteps {

    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private CheckoutOverviewPage overviewPage;
    private OrderConfirmationPage confirmationPage;

    @Given("the user is logged in as {string}")
    public void theUserIsLoggedInAs(String username) {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        productsPage = loginPage.login(username, ConfigReader.getPassword());
        Assert.assertTrue(productsPage.isLoaded(), "Login failed — Products page not displayed");
    }

    @When("the user adds {string} to the cart")
    public void theUserAddsProductToCart(String productName) {
        productsPage.addProductToCartByName(productName);
    }

    @Then("the cart badge should show {string}")
    public void theCartBadgeShouldShow(String expectedCount) {
        int actual = productsPage.getCartItemCount();
        Assert.assertEquals(String.valueOf(actual), expectedCount,
                "Cart badge count mismatch");
    }

    @And("the user navigates to the cart")
    public void theUserNavigatesToTheCart() {
        cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart",
                "Cart page did not load");
    }

    @And("the user proceeds to checkout")
    public void theUserProceedsToCheckout() {
        checkoutPage = cartPage.proceedToCheckout();
    }

    @And("the user enters shipping details as {string}, {string}, {string}")
    public void theUserEntersShippingDetails(String firstName, String lastName, String postalCode) {
        overviewPage = checkoutPage.fillDetailsAndContinue(firstName, lastName, postalCode);
    }

    @And("the user clicks Finish")
    public void theUserClicksFinish() {
        confirmationPage = overviewPage.clickFinish();
    }

    @Then("the order confirmation page should display {string}")
    public void theOrderConfirmationPageShouldDisplay(String expectedMessage) {
        Assert.assertTrue(confirmationPage.isOrderConfirmed(),
                "Order was not confirmed. Expected header: '" + expectedMessage + "'");
    }

    @And("the user clicks Continue without filling details")
    public void theUserClicksContinueWithoutFillingDetails() {
        checkoutPage.clickContinueWithoutDetails();
    }

    @Then("an error message should appear on the checkout page")
    public void anErrorMessageShouldAppearOnCheckoutPage() {
        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
                "Expected checkout error message to appear but it did not");
    }
}
