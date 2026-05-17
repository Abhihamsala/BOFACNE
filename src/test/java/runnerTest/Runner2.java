package runnerTest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//Smoke testing
@CucumberOptions(
		                                      dryRun=false,// run after completion of 100% step def only
		                                      features= {"src\\test\\resources\\Features"},
		                                      glue= {"glueCode"},
		                                     tags="@regressiontest",
		                                     monochrome=true,
		                                     plugin= {"pretty",
		                                    		                           "html:target/mycucumber.html",
		                                    		                         "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
		                                      )
		                                     
public class Runner2 extends AbstractTestNGCucumberTests
{

	//This class will be empty by default
	
}
