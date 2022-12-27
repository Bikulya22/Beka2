Feature: Sign up feature

  Scenario: Verify that user is able to sigh up with valid credentials
    Given user is on login page
    When user clicks on sigh up button
    Then verify user is on the first page og Sigh up page
    Given user enters the set of data for the fields
    When  user click on Next button
    Then verify user is on the second page
    Given user enters the field with the set of data
    When user clicks on register button
    Then verify user is on the login page again with registration successful message displayed


