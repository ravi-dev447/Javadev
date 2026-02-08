package hooks;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import driverfactory.DriverFactory;
import io.cucumber.java.*;
import utils.ConfigFReader;

public class MyHooks {
	
	WebDriver driver;
	@Before
	public void setup() {
		Properties prop = new ConfigFReader().intializeProperties();
		driver = DriverFactory.intializeBrowser(prop.getProperty("browser"));
	    driver.get(prop.getProperty("url"));
		
		
	}
	@After
	
	
	public void tearDown(Scenario scenario) {
		String scenarioName = scenario.getName().replaceAll(" ", " ");
		if(scenario.isFailed()) {
			byte[] srcScreenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(srcScreenshot, "image/png", scenarioName);
		
		}
		driver.quit();
		
	
		
	}
}
