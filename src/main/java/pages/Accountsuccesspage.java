package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Accountsuccesspage {

	WebDriver driver;
	
	public Accountsuccesspage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//div[@id='content']//h1")
	private WebElement accountsuccess;
	
	public String accountsuccessdisplay() {
		return accountsuccess.getText();
	}
}
