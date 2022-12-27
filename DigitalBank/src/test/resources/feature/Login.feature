Feature: Test Login Functionality
  Developer Fedor Bokov
  Tester Maryna Nesterenko

  Background: verify user is on the main page
    Given user navigates to main page
    Then  verify the "DigitalBank" label is present
    Then verify the login button is available

  Scenario: verify user can login with valid credentials
    Given user enters username <"username"> and <"password">
    When user clicks on sign in button
    Then verify user is logged in

  Scenario Outline: verify user is unable to login with invalid credentials
    Given user enters username "<invalid.username>" and "<invalid.password">
    Then verify invalid login error message is displayed

    Examples:
    |invalid.username  |invalid.password|
    |user              |test123         |
    |admin             |test123         |
    |user              |admin123        |
    |admin             |                |
