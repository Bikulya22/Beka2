Feature: To Test Registration Feature
  Scenario: to create user
  Given user go to website
    When click on "Create a new user" button
    And enter into the FirstName field
    And enter into the LastName field
    And enter  into the email filed
    And enter into the password field
    And enter into the confirm password field
    And click continue button
    And enter into the phone field
    And enter number into verification field
    And click continue button
    And enter email address into the backup email address field
    And enter into the date of birth field
    And enter into the gender field
    And click into the continue button
    And click agree icon
    Then successfully create a user


