package stepdefination;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import driverfactory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pages.Accountsuccesspage;
import pages.Homepage;
import pages.Registerpage;


public class Register {
	WebDriver driver;
	private Registerpage registerpage;
	private Accountsuccesspage accountsuccesspage;
	
	
	
	@Given("User  navigates to register account page")
	public void user_navigates_to_register_account_page() {
		
		driver = DriverFactory.getDriver();
		Homepage homepage = new Homepage(driver);
		homepage.clickonMyaccount();
		registerpage = homepage.clickOnRegister();
	    
	}

	@When("User enters the below fields")
	public void user_enters_the_below_fields(DataTable dataTable) {
		Map<String, String> dataMap = dataTable.asMap(String.class,String.class);
		registerpage.enterfirstname(dataMap.get("firstName"));
		registerpage.enterlastname(dataMap.get("lastName"));
		registerpage.enteremailtextinto(dataMap.get("email"));
		registerpage.entertelephone(dataMap.get("telephone"));
		registerpage.enterpasswordinto(dataMap.get("password"));
		registerpage.enterconfirminto(dataMap.get("password"));
		
	   
	}

	@When("User selects privacy policy")
	public void user_selects_privacy_policy() {
		registerpage.selectPrivacyPolicy();
	}

	@When("User clicks on continue button")
	public void user_clicks_on_continue_button() {
		accountsuccesspage = registerpage.clickOnContinue();
	}

	@Then("User account should get created successfully")
	public void user_account_should_get_created_successfully() {
		accountsuccesspage.accountsuccessdisplay();
	}

	@When("User selects for yes for newsletter")
	public void user_selects_for_yes_for_newsletter() {
		registerpage.clickOnNewsletter();
	}

	




}
