package runnerTest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//Smoke testing
@CucumberOptions(
		                                      dryRun=false,// run after completion of 100% step def only
		                                      features= {"src\\test\\resources\\Features"},
		                                      glue= {"glueCode"},
		                                      tags="@regressiontest or @smoketest",
		                                     monochrome=true,
		                                     plugin= {"pretty","html:target/smoketestresult",
		                                    		                         "json:target/smoketestresult.json",
		                                    		                         "junit:target/smoketestresult.xml",
		                                    		                         "rerun:target/failedsmoketestscenarios.txt"}
		                                      )
		                                     
public class Runner1 extends AbstractTestNGCucumberTests
{

	//This class will be empty by default
	
}
