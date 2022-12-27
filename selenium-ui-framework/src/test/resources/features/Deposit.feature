Feature: Deposit money into and existing account
  Background: User is logged In
    Given user enters "valid.username" and "valid.password"
    When user clicks on Sign In button
    Then verify user is successfully logged in to the account

  Scenario: Deposit money into an existing account
    Given  user clicks on "deposit" menu item
    Then  verify user is on the "http://18.116.88.132:8080/bank/account/deposit" page
    And   user selects "Begaiym (Savings)" for deposit from dropdown
    And  user enters deposit "10000" and clicks on submit button
    Then verify user is on the "http://18.116.88.132:8080/bank/account/savings-view" page





