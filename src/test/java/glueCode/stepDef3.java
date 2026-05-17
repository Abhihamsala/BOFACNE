package glueCode;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

import Pageclass.GooglesearchPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.WebSiteUtility;

public class stepDef3  extends SharedOne

{
		@Then("I enter for {string} in search boxone")
		public void m3Search(String wd) throws Exception
		   {
			gp.fillSearchBox(wd);
	     }
}
