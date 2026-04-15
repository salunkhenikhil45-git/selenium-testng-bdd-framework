@Login
Feature: User Login
  As a registered user
  I want to log in to the SauceDemo application
  So that I can access the product catalogue and place orders

  Background:
    Given the user is on the login page

  @Smoke @Regression
  Scenario: Successful login with valid credentials
    When the user enters username "standard_user" and password "secret_sauce"
    And the user clicks the login button
    Then the user should be redirected to the Products page

  @Regression
  Scenario: Login fails with invalid password
    When the user enters username "standard_user" and password "wrong_password"
    And the user clicks the login button
    Then an error message should be displayed
    And the error message should contain "Username and password do not match"

  @Regression
  Scenario: Login fails with locked out user
    When the user enters username "locked_out_user" and password "secret_sauce"
    And the user clicks the login button
    Then an error message should be displayed
    And the error message should contain "Sorry, this user has been locked out"

  @Regression
  Scenario: Login fails when username is empty
    When the user enters username "" and password "secret_sauce"
    And the user clicks the login button
    Then an error message should be displayed
    And the error message should contain "Username is required"
