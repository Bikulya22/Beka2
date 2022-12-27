package cucumber.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


import java.util.List;

public class StepsDefinitions{


    @Given("user open website")
    public void user_open_website() {
        System.out.println("user open website");
    }
    @When("user login with valid credentials")
    public void user_login_with_valid_credentials() {
        System.out.println("user login with valid credentials");
    }
    @Then("verify user is on homepage")
    public void verify_user_is_on_homepage() {
        System.out.println("verify user is on homepage");
        System.out.println("-------------");
    }
    @When("user login with invalid credentials")
    public void user_login_with_invalid_credentials(){
        System.out.println("user login with invalid credentials");
    }
    @Then("verify invalid login error message")
    public void verify_invalid_login_error_message(){
        System.out.println("verify invalid login error message");
    }
    @Then("verify user is on login page")
    public void verify_user_is_on_login_page() {
    }
    @When("user enter the valid credentials")
    public void user_enter_the_valid_credentials() {
    }
    @Then("verify home page is displayed")
    public void verify_home_page_is_displayed() {
    }
    @When("user search with TV")
    public void user_search_with_tv() {
    }
    @Then("verify user is on product listing page")
    public void verify_user_is_on_product_listing_page() {
    }
    @When("user click on the first product from the list")
    public void user_click_on_the_first_product_from_the_list() {
    }
    @Then("verify user is on product detail page")
    public void verify_user_is_on_product_detail_page() {
    }
    @When("user click on add to cart button")
    public void user_click_on_add_to_cart_button() {
    }
    @Then("verify cart page is displayed")
    public void verify_cart_page_is_displayed() {
    }
    @Then("verify item on the cart page")
    public void verify_item_on_the_cart_page() {
    }
    @When("user remove item from the cart")
    public void user_remove_item_from_the_cart() {
    }
    @Then("verify no item present in the cart")
    public void verify_no_item_present_in_the_cart() {
    }
    @When("user change quantity of the item")
    public void user_change_quantity_of_the_item() {
    }
    @Then("verify total quantity updated on the cart")
    public void verify_total_quantity_updated_on_the_cart() {
    }

    @When("user enter username {string} and password {string}")
    public void user_enter_username_and_password(String username, String password) {
        System.out.println("============" + username);
        System.out.println("============" + password);
    }
    @Then("verify invalid login error message is displayed")
    public void verify_invalid_login_error_message_is_displayed() {

    }
    @Then("verify dropdown option")
    public void verify_dropdown_option(List<String> listOfData, List<String>[] table) {
        for(String data: listOfData){
            System.out.println(data);
        }
        @Then("verify table data")
        public void verifyTableData(List<List<String>> table) {
            for(List<String> row: table){
                for(String item : row){
                    System.out.print(item+ "     ");
                }
                System.out.println();
            }

        }

    }
}