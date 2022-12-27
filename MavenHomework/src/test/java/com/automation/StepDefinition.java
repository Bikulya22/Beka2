package com.automation;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition {
    @Given("User open website")
    public void user_open_website() {
        System.out.println("Test Page");
    }

    @Then("verify user is on login page")
    public void verify_user_is_on_login_page() {

    }
    @Then("verify if home page is displayed")
    public void verify_if_home_page_is_displayed() {
    }

    @When("user enters his valid username and password")
    public void user_enters_his_valid_username_password() {
    }

    @When("user enter his invalid username and password")
    public void user_enter_his_invalid_username_and_password() {

    }
}
