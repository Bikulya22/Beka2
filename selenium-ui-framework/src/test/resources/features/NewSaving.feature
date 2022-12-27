Feature: Creating New Saving Account in Digital Bank
  Background: User is logged In
    Given user enters "valid.username" and "valid.password"
    When user clicks on Sign In button
    Then verify user is successfully logged in to the account
@Wip
    Scenario: User is able to create a new saving account
      Given user is able to see Saving dropdown and clicks on it
      And user clicks on New Saving option
      And user is redirected to Create Saving page
      When user fills the form with valid credentials
      And user clicks on submit button
      And user is redirected to view saving account page
      And user is able to see confirmation letter on top
      Then user validates newly created account information
