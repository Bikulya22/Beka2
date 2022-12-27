package stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.RememberMeTest;

public class RememberMeSteps {
    RememberMeTest rememberMeTest = new RememberMeTest();


    @Given("user enters {string} and {string}")
    public void user_enters_and(String username, String password) {
          rememberMeTest.enterValidLoginInfo(username, password);
    }
    @When("user clicks on remember me button")
    public void user_clicks_on_remember_me_button() {

        rememberMeTest.clickRememberMeBox();
    }
    @Then("user navigates back to sign in page")
    public void user_navigates_back_to_sign_in_page() {

        rememberMeTest.returnToLoginPage();
    }
    @Then("verify user is back to log in page")
    public void verify_user_is_back_to_log_in_page() {
        rememberMeTest.returnToLoginPage();
    }
    @Then("user is entering only {string}")
    public void user_is_entering_only(String validPassword) {
        rememberMeTest.userEnterValidPassword(validPassword);
    }
    @When("user clicks on Sign in button")
    public void user_clicks_on_sign_in_button() {
        rememberMeTest.clickSignInButton();


    }
}
