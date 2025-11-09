@loginAll

Feature: login functionality

  @valid @smoke @regression
  Scenario: valid Login
    Given user should be on login page
    When user enters valid credentials
    Then user should navigated to home page
    And user can see the logout option
  @invalid @sanity @regression
  Scenario: invalid Login
    Given user should be on login page
    When user enters invalid credentials
    Then user should navigated to login page
    And user can see the error message

  @datadriven @sanity @regression
  Scenario Outline: : invalid Login with multiset data
    Given user should be on login page
    When user enters invalid credentials userid as "<username>" and password as "<password>"
    Then user should navigated to login page
    And user can see the error message
    And close the browser

    Examples:
      | username | password |
      | admin1   | test1    |
      | admin2   | test2    |
      | admin3   | test3    |


