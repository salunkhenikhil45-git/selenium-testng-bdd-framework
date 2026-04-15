@Checkout
Feature: End-to-End Checkout
  As a logged-in user
  I want to add products to the cart and complete checkout
  So that I can successfully place an order

  Background:
    Given the user is logged in as "standard_user"

  @Smoke @Regression
  Scenario: User adds a product to the cart
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should show "1"

  @Smoke @Regression
  Scenario: User completes full checkout successfully
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user proceeds to checkout
    And the user enters shipping details as "Nikhil", "Salunkhe", "411001"
    And the user clicks Finish
    Then the order confirmation page should display "Thank you for your order!"

  @Regression
  Scenario: User adds multiple products and verifies cart count
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    Then the cart badge should show "2"

  @Regression
  Scenario: Checkout fails when shipping details are missing
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user proceeds to checkout
    And the user clicks Continue without filling details
    Then an error message should appear on the checkout page
