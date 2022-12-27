package stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.SavingAccountPage;
import pages.SavingViewPage;
import pages.ViewSavingAccountPage;

public class NewSavingSteps  {
    HomePage homePage= new HomePage();
    SavingAccountPage savingAccountPage = new SavingAccountPage();
    ViewSavingAccountPage viewSavingAccountPage
            =new ViewSavingAccountPage();
    SavingViewPage savingViewPage= new SavingViewPage();

    @Given("user is able to see Saving dropdown and clicks on it")
    public void user_is_able_to_see_saving_dropdown_and_clicks_on_it() {
       homePage.verifySavingsDropDownIsVisible();
       homePage.clickingOnSavingsDropdown();
    }
    @And("user clicks on New Saving option")
    public void user_clicks_on_new_saving_option() {
       homePage.clickOnNewSavingOption();

    }
    @And("user is redirected to Create Saving page")
    public void user_is_redirected_to_create_saving_page() {
        savingAccountPage.verifyUSerIsOnCreateNewSavingPage();
    }

    @When("user fills the form with valid credentials")
    public void user_fills_the_form_with_valid_credentials(){
        savingAccountPage.fillTheFormWithValidCredentials();

    }
    @And("user clicks on submit button")
    public void user_clicks_on_submit_button() {
        savingAccountPage.userClickSubmitBtn();

    }
    @And("user is redirected to view saving account page")
    public void user_is_redirected_to_view_saving_account_page() {
        savingViewPage.verifyViewSavingAccountPage();

    }
    @And("user is able to see confirmation letter on top")
    public void user_is_able_to_see_confirmation_letter_on_top() {
        savingViewPage.verifyUserIsAbleToSeeConfirmationIcon();
    }
    @Then("user validates newly created account information")
    public void user_validates_newly_created_account_information(){
        savingViewPage.confirmInformationForNewlyCreatedSavingsAccount();
    }
    }
