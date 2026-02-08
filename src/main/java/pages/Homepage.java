package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

	WebDriver driver;
	
	public Homepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//span[text()='My Account']")
	private WebElement myAccountDropMenu;
	
	@FindBy(linkText = "Login")
	private WebElement loginOption;
	
	@FindBy (linkText = "Register")
	private WebElement registerOption;
	
	@FindBy (name = "search")
	private WebElement searchValidProduct;
	
	@FindBy (xpath = "//span//button[@type='button']")
	private WebElement clicksearchButton;
	
	public Searchresultspage clickSearchButton() {
		clicksearchButton.click();
		return new Searchresultspage(driver);
	}
	
	public void enterProductDetails(String validproduct) {
		searchValidProduct.sendKeys(validproduct);
	}
	
	
	public void clickonMyaccount() {
		
		myAccountDropMenu.click();
	}
	
	public  Loginpage clickOnLogin() {
		loginOption.click();
		return new Loginpage(driver);
		
	}
	
	public Registerpage clickOnRegister() {
		
		registerOption.click();
		return new Registerpage(driver);
	}
}
