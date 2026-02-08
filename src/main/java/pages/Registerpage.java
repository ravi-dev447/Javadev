package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registerpage {
	
	WebDriver driver;
	
	public Registerpage(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (id = "input-firstname")
	private WebElement firstNameField;
	
	@FindBy (id = "input-lastname")
	private WebElement lastNameField;
	
	@FindBy (id = "input-email")
	private WebElement emailField;
	
	@FindBy (id = "input-telephone" )
	private WebElement telephoneField;
	
	@FindBy (id = "input-password" )
	private WebElement passwordField;
	
	@FindBy (id = "input-confirm")
	private WebElement confirmField;
	
	@FindBy (name="agree")
	private WebElement privacyPolicy;
	
	@FindBy (xpath = "//input[@value='Continue']")
	private WebElement continueButton;
	
	@FindBy(name = "newsletter")
	private WebElement newsletterButton;
	
	public void clickOnNewsletter() {
		newsletterButton.click();
	}
	
	public Accountsuccesspage clickOnContinue() {
		continueButton.click();
		return new Accountsuccesspage(driver);
	}
	
	
	public void selectPrivacyPolicy() {
		privacyPolicy.click();
	}
	
	public void enterfirstname(String firstnameText) {
		firstNameField.sendKeys(firstnameText);
	}

	public void enterlastname(String lastnameText ) {
		lastNameField.sendKeys(lastnameText);
		}
	public void enteremailtextinto(String emailText ) {
		emailField.sendKeys(emailText);
	}
	
	public void entertelephone(String  telephoneText) {
		telephoneField.sendKeys(telephoneText);
	}
	
	public void enterpasswordinto(String passwordText) {
		passwordField.sendKeys(passwordText);
	}
	
	public void enterconfirminto(String confirmText) {
		confirmField.sendKeys(confirmText);
	}
}
