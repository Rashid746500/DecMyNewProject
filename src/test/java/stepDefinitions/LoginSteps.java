package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

        LoginPage L=new LoginPage();


        @When("User enter valid user id")
        public void user_enter_valid_user_id() {
            L.user_enter_valid_user_id();
        }

        @And("User enter valid password")
        public void user_enter_valid_password() {
           L.user_enter_valid_password();
        }

        @And("User click on login button")
        public void user_click_on_login_button() {
            L.user_click_on_login_button();

        }

        @Then("Validate user navigate on home page")
        public void validate_user_navigate_on_home_page() {
            L.validate_user_navigate_on_home_page();

        }
    @When("User enter invalid {string} and {string}")
    public void user_enter_invalid_and(String id, String password) {
            L.user_enter_invalid_and(id, password);

    }
    @Then("Validate display error massage")
    public void validate_display_error_massage() {
            L.validate_display_error_massage();

    }

}
