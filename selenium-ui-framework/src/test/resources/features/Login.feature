Feature: Login feature
@Smoke
  Scenario: Verify user is login with valid credentials
    Given user enters valid "valid.username"  and "valid.password"
    When user click on Sign In button
    Then verify user is successfully logged in to the account

  @Smoke
Scenario: Verify user is  unable to login with invalid credentials
    Given user enters invalid username "invalid.username" and invalid password "invalid.password"
    When user clicks on Sign In button
    Then verify user is not able to sign in

    Scenario: Verify remember me button is working as it should
      Given user enters "valid.username" and "valid.password"
      When user clicks on remember me button
      And  user click on Sign In button
      Then verify user is successfully logged in to the account
      And user navigates back to sign in page
      Then verify user is back to log in page
      And user is entering only "valid.password"
      Then verify user is successfully logged in to the account
