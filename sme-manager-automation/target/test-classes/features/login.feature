@regression
Feature: Login Functionality

  Background:
    Given I navigate to the SME Manager application

  @TC001 @smoke @regression @sanity
  Scenario: TC001 - Successful login with valid credentials
    When I enter valid credentials with email "admin@sme.com" and password "password"
    And I click the login button
    Then I should be redirected to the dashboard

  @TC002 @regression @negative
  Scenario: TC002 - Login failure with invalid password
    When I enter invalid credentials with email "admin@sme.com" and password "wrongpassword"
    And I click the login button expecting an error
    Then I should see an error message "Invalid credentials"
    And I should remain on the login page

  @TC003 @regression @negative
  Scenario: TC003 - Login with empty credentials
    When I leave username and password empty
    And I click the login button expecting an error
    Then I should see validation messages for required fields
    And I should remain on the login page