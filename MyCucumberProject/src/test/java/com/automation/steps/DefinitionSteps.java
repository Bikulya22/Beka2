package com.automation.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DefinitionSteps {
    @Given("user go to website")
    public void user_go_to_website() {
        System.out.println("open website");
    }

    @When("click on \"Create a new user\" button")
    public void click_on_register_button() {
        System.out.println("Register form appears");
    }

    @And("enter into the FirstName field")
    public void enter_into_the_FirstName_field() {
        System.out.println("Begaiym");
    }
    @And("enter into the LastName field")
    public void enter_into_the_LstName_field() {
        System.out.println("");
    }

    @And("enter  into the email filed")
    public void enter_into_the_email_field() {
        System.out.println("   ");

    }

    @And("enter into the password field")
    public void enter_into_the_password_field() {
        System.out.println("     ");

    }

    @And("enter into the confirm password field")
    public void enter_into_the_confirm_password_button() {
        System.out.println("     ");

    }

    @And("click continue button")
    public void click_continue_button_icon() {
        System.out.println("     ");

    }

    @And("enter into the phone field")
    public void enter_into_the_phone_field() {
        System.out.println("     ");

    }

    @And("enter number into verification field")
    public void enter_number_into_verification_field() {
        System.out.println("     ");

    }

    @And("click continue button")
    public void click_continue_button() {
        System.out.println("     ");

    }

    @And("enter email address into the backup email address field")
    public void enter_email_address_into_the_backup_email_field() {
        System.out.println("     ");

    }

    @And("enter into the date of birth field")
    public void enter_into_the_date_of_birth_field() {
        System.out.println("     ");

    }

    @And("enter into the gender field")
    public void enter_into_the_gender_field() {
        System.out.println("     ");

    }
    @And("click into the continue button")
    public void click_into_the_continue_button() {
        System.out.println("     ");

    }
    @And("click agree icon")
    public void click_agree_icon() {
        System.out.println("     ");

    }
    @Then("successfully create a user")
    public void successfullyCreateAUser() {
        System.out.println("Welcome");
    }
}