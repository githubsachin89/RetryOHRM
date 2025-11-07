package steps;

import BaseLayer.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageLayer.OrangeLogin;
import utilsLayer.PropertyReader;

public class LoginPageSteps {

	private static OrangeLogin loginPage;

	@Given("user open a Ohrm url")
	public void user_open_a_ohrm_url() {
		BaseTest.setup("Chrome");
	}

	@When("user enter valid username and password")
	public void user_enter_valid_username_and_password() {
		loginPage= new OrangeLogin();
		loginPage.user_enter_valid_as_uname_and_as_pass(PropertyReader.getProperty("USERNAME"),
				PropertyReader.getProperty("PASSWORD"));
	}

	@Then("user click on login button")
	public void user_click_on_login_button() {
		loginPage.user_click_on_login_button();
	}

}
