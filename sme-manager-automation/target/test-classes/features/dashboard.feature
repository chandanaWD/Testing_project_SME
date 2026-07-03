@regression
Feature: Dashboard Functionality

  Background:
    Given I am logged in as "admin@sme.com" with password "password"

  @TC004 @smoke @regression @sanity
  Scenario: TC004 - Dashboard loads successfully after login
    Then the dashboard should load successfully

  @TC005 @regression @functional
  Scenario: TC005 - Dashboard displays SME statistics
    Then I should see the statistics section with SME data

  @TC006 @regression @sanity
  Scenario: TC006 - Navigation menu is accessible
    Then the navigation menu should be accessible

  @TC007 @smoke @regression @functional
  Scenario: TC007 - Navigate to SME list page via menu
    When I click on the SME list menu item
    Then I should be navigated to the SME list page

  @TC015 @smoke @regression @sanity
  Scenario: TC015 - Logout from the application
    When I click the logout button
    Then I should be redirected to the login page