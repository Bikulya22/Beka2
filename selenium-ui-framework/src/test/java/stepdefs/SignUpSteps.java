 package stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SignUpPage;

 public class SignUpSteps {

        SignUpPage signUpPage = new SignUpPage();

        @Given("user is on login page")
        public void user_is_on_login_page() {
               signUpPage.verifyUserOnSignUpPage();

        }
        @When("user clicks on sigh up button")
        public void user_clicks_on_sigh_up_button() {
               signUpPage.userIsClickingSignUpBtn();
        }
        @Then("verify user is on the first page og Sigh up page")
        public void verify_user_is_on_the_first_page_og_sigh_up_page() {
               signUpPage.verifyUserOnSignUpPage();
        }
        @Given("user enters the set of data for the fields")
        public void user_enters_the_set_of_data_for_the_fields() {
               signUpPage.fillOutFieldsOnPage();

        }
        @When("user click on Next button")
        public void user_click_on_next_button() {
               signUpPage.clickOnNextButton();

        }
        @Then("verify user is on the second page")
        public void verify_user_is_on_the_second_page() {
               signUpPage.verifyUserOnSignPage2();

        }
        @Given("user enters the field with the set of data")
        public void user_enters_the_field_with_the_set_of_data() {
               signUpPage.fillOutFieldsOnPage2();

        }
        @When("user clicks on register button")
        public void user_clicks_on_register_button() {
               signUpPage.clickOnRegistrationBtn();

        }
        @Then("verify user is on the login page again with registration successful message displayed")
        public void verify_user_is_on_the_login_page_again_with_registration_successful_message_displayed() {
              signUpPage.verifyRegistrationSuccessful();
        }

    }

