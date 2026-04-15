package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;
import utils.DriverManager;

/**
 * LoginSteps - BDD step definitions for Login.feature
 *
 * Each method maps to a Gherkin step. Steps call Page Object methods only —
 * no Selenium code lives here. Assertions use TestNG Assert.
 */
public class LoginSteps {

    private LoginPage loginPage;
    private ProductsPage productsPage;

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage = new LoginPage(DriverManager.getDriver());
    }

    @When("the user enters username {string} and password {string}")
    public void theUserEntersCredentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @And("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        productsPage = loginPage.clickLoginButton();
    }

    @Then("the user should be redirected to the Products page")
    public void theUserShouldBeRedirectedToProductsPage() {
        Assert.assertTrue(productsPage.isLoaded(),
                "Products page did not load after login");
        Assert.assertEquals(productsPage.getPageTitle(), "Products",
                "Products page title mismatch");
    }

    @Then("an error message should be displayed")
    public void anErrorMessageShouldBeDisplayed() {
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Expected error message to be displayed but it was not");
    }

    @And("the error message should contain {string}")
    public void theErrorMessageShouldContain(String expectedText) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedText),
                "Error message mismatch. Expected to contain: '" + expectedText
                        + "' but got: '" + actualError + "'");
    }
}
