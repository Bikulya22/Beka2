package com.automation;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDeff {
    @Given("user is on main page")
    public void user_is_on_main_page() {
    }

    @Then("verify the title on main page is {string}")
    public void verify_the_title_on_main_page_is(String string) {
    }

    @Then("user verify user button is displayed")
    public void user_verify_user_button_is_displayed() {
    }

    @Given("user enters valid {string} and {string}")
    public void user_enters_valid_and(String string, String string2) {
    }

    @When("user clicks on sign in button")
    public void user_clicks_on_sign_in_button() {
    }

    @Then("verify user successfully logged in to account")
    public void verify_user_successfully_logged_in_to_account() {
    }

    @Given("user enters {string} and {string}")
    public void user_enters_and(String string, String string2) {
    }

    @Then("verify error message is displayed")
    public void verify_error_message_is_displayed() {
    }

    @Given("user enters username {string} and password {string}")
    public void userEntersUsernameAndPassword(String arg0, String arg1) {
    }

    @Given("user enters valid username {string} and password {string}")
    public void userEntersValidUsernameAndPassword(String arg0, String arg1) {
    }
}
}
