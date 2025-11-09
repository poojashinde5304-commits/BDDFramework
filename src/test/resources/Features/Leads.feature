
@LeadsAll
Feature: Lead Functionality

  Background:



  Scenario: Create Lead with mandatory fields

    When user enters the mandatory details
    And  user click on save button
    Then user should navigated to view lead page
    And  user can see the lead details

  Scenario: Create Lead with all fields

    When user enters the mandatory details
    And  user click on save button
    Then user should navigated to view lead page
    And  user can see the lead details

    @Bulk
  Scenario: Create Bulk Leads
    Given user should be on login page
    And  user enters valid credentials
    And  user needs to click on new lead link fill the mandatory field and save
      | lastname | company |
      | test1    | test1   |
      | test1    | test1   |
      | test1    | test1   |

    Then click on logout close the browser
