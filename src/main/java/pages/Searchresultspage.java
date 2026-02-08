package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Searchresultspage {
	
	WebDriver driver;
	
	public Searchresultspage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy (linkText = "HP LP3065")
	private WebElement checkvalidResults;
	
	@FindBy (xpath = "//input[@id='button-search']/following-sibling::p")
	private WebElement checkinvalidresluts;
	
	
	public String displayIvalid() {
		return checkinvalidresluts.getText();
	}
	
	public boolean displayValidResults() {
		return checkvalidResults.isDisplayed();
	}

}
