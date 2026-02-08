package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	
	WebDriver driver;
	
	public Loginpage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(name = "email")
	private WebElement emailField;
	
	@FindBy(id = "input-password")
	private WebElement passwordField;
	
	@FindBy(xpath = "//input[@value='Login']")
	private WebElement loginbutton;
	
	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement warningMessage;
	
	public void enterEmailAddress(String validemailtext) {
		emailField.sendKeys(validemailtext);
		
	}
	
	public void enterpassword(String validpasswordtext) {
		passwordField.sendKeys(validpasswordtext);
		
	}
	
	public Accountpage clickOnLogin() {
		loginbutton.click();
		return  new Accountpage(driver);
		
	}
	
	public String getWarningText() {
		return warningMessage.getText();
	}

}
