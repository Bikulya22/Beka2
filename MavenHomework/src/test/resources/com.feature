Feature: Login Functionality

  Background:
    Given User open website
    Then Verify user is on login page
    Then verify if home page is displayed


    @Begaiym
    Scenario:verify if user can login with valid credentials
      When User enters his valid username and password

      @Smoke
      Scenario: verify if user cannot login with the invalid credentials
        When user enter his invalid username and password


