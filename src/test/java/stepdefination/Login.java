package stepdefination;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;


import driverfactory.DriverFactory;
import io.cucumber.java.en.*;
import pages.Accountpage;
import pages.Homepage;
import pages.Loginpage;
public class Login {
	WebDriver driver;
	private Loginpage loginpage;
	private Accountpage accountpage;
	private Homepage homepage;
  
	
	
	@Given("User  navigates to login page")
	public void User_navigates_to_login_page() {
		
		driver = DriverFactory.getDriver();
	    homepage = new Homepage(driver);
		homepage.clickonMyaccount();
		loginpage = homepage.clickOnLogin();
		
		
	}

	@When("User enters valid email address {string} into email field")
	public void user_enters_valid_email_address_into_email_field(String validemailtext) {
		loginpage.enterEmailAddress(validemailtext);
		
	}

	@When("User has entered valid password {string} into password field")
	public void user_has_entered_valid_password_into_password_field(String validpasswordtext ) {
		loginpage.enterpassword(validpasswordtext);
	    
	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
		accountpage = loginpage.clickOnLogin();
	}

	@Then("User should get successful logged in")
	public void user_should_get_successful_logged_in() {
	    Assert.assertTrue(accountpage.displayStatus());
	}

	@When("User enters invalid email address {string} into email field")
	public void user_enters_invalid_email_address_into_email_field(String invalidemailtext) {
		loginpage.enterEmailAddress(invalidemailtext);
	}

	@When("User enters invalid password {string} into password field")
	public void user_enters_invalid_password_into_password_field(String invalidpasswordtext) {
		loginpage.enterpassword(invalidpasswordtext);
	}

	@Then("User should get a warning message")
	public void user_should_get_a_warning_message() {
	    Assert.assertTrue(loginpage.getWarningText().contains("Warning: No match for E-Mail Address and/or Password."));
	}

	@When("User dont enter  email address  into email field")
	public void user_dont_enter_email_address_into_email_field() {
		loginpage.enterEmailAddress("");
	}

	@When("User dont password  into password field")
	public void user_dont_password_into_password_field() {
		loginpage.enterpassword("");   
	}

}
