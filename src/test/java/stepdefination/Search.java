package stepdefination;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import driverfactory.DriverFactory;
import io.cucumber.java.en.*;
import pages.Homepage;
import pages.Searchresultspage;

public class Search {
	WebDriver driver;
	private Homepage homepage;
	private Searchresultspage searchresultspage;
	
	
	@Given("User open application")
	public void user_open_application() {
		
		driver = DriverFactory.getDriver();
	}

	@When("User enters valid product {string} into search box field")
	public void user_enters_valid_product_into_search_box_field(String validproduct) {
	    homepage = new Homepage(driver);
		homepage.enterProductDetails(validproduct);
	}

	@When("User clicks on search button")
	public void user_clicks_on_search_button() {
		searchresultspage = homepage.clickSearchButton();
	   
	}

	@Then("User should get valid product displayed")
	public void user_should_get_valid_product_displayed() {
	    Assert.assertTrue(searchresultspage.displayValidResults());
	}

	@When("User enters invalid product {string} into search box field")
	public void user_enters_invalid_product_into_search_box_field(String invalidproduct) {
		homepage = new Homepage(driver);
		homepage.enterProductDetails(invalidproduct);
	}

	@Then("User should get invalid product message")
	public void user_should_get_invalid_product_message() {
		Assert.assertEquals("There is no product that matches the search criteria.",searchresultspage.displayIvalid() );
	}

	@When("User enters no product into search box field")
	public void user_enters_no_product_into_search_box_field() {
		homepage = new Homepage(driver);
		homepage.enterProductDetails("");
	}




}
