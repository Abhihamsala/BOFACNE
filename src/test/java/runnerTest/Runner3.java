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
		                                     plugin= {"pretty" ,
		                                    		                           "html:target/mycucumber.html",
		                                    		                         "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"  }
		                                      )
		                                     
public class Runner3 extends AbstractTestNGCucumberTests
{

	//This class will be empty by default
	
}
