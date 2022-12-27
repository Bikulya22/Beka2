package stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BasePage;
import pages.NavigateLoginTestPage;

public class NavigateLoginSteps extends BasePage {

    NavigateLoginTestPage navigateLoginTestPage = new NavigateLoginTestPage();

    @Given("user enters invalid username {string} and invalid password {string}")
    public void user_enters_invalid_username_and_invalid_password(String invalidUsername, String invalidPassword){
        navigateLoginTestPage.enterInvalidLogInCredentials(invalidUsername, invalidPassword);

    }

    @When("user clicks on Sign In button")
    public void user_clicks_on_Sign_In_button() {
        navigateLoginTestPage.clickOnSubmitBtn();
    }

    @Then("verify user is not able to sign in")
    public void verify_user_is_not_able_to_sign_in() {
        navigateLoginTestPage.verifyErrorMsgIsPresent();
    }
}
