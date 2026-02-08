package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resource",
                 glue= {"stepdefination","hooks"},
                 publish = true,
                 plugin = {"pretty",
  				        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
  				    
  		         })
public class MyRunner {
	
	

}



