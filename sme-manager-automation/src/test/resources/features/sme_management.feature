@regression
Feature: SME Management

  Background:
    Given I am logged in as "admin@sme.com" with password "password"
    And I click on the SME list menu item
    And I am on the SME list page

  @TC008 @regression @functional
  Scenario: TC008 - Add a new SME with valid details
    When I click on the Add SME button
    Then the Add SME form should be displayed
    When I fill in the SME details with name "John Doe", email "john.doe@test.com", skill "Java"
    And I submit the SME form
    Then the new SME "John Doe" should appear in the SME list

  @TC009 @regression @functional
  Scenario: TC009 - Search for an SME by name
    Given there are existing SMEs in the system
    When I search for SME with name "John"
    Then the SME list should show results matching "John"
    And only SMEs matching the search term should be displayed

  @TC010 @regression @functional
  Scenario: TC010 - Edit an existing SME profile
    Given there are existing SMEs in the system
    When I click the edit button for the first SME
    Then the Edit SME form should be pre-filled with existing data
    When I update the name to "Updated SME Name"
    And I submit the SME form
    Then the updated SME details should be saved

  @TC011 @regression @functional
  Scenario: TC011 - Delete an SME from the list
    Given there are existing SMEs in the system
    When I click the delete button for the first SME
    Then the SME should be removed from the list

  @TC012 @regression @functional
  Scenario: TC012 - View SME profile details
    Given there are existing SMEs in the system
    When I click the view profile button for the first SME
    Then the SME profile details should be displayed
    And the profile should show name and skill information

  @TC013 @regression @functional
  Scenario: TC013 - Filter SME list by skill
    Given there are existing SMEs in the system
    When I search for SME with name "Java"
    Then the SME list should show results matching "Java"
    And only SMEs matching the search term should be displayed

  @TC014 @regression @negative
  Scenario: TC014 - Validation on Add SME form - empty required fields
    When I submit the form without filling in required fields
    Then validation errors should be displayed for required fields