package glueCode;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.asserts.SoftAssert;

import Pageclass.GooglesearchPage;
import io.cucumber.java.Scenario;
import utilities.WebSiteUtility;

public class SharedOne 
{
	//static String pfpath="src\\test\\resources\\Properties\\config.properties";
   //	String pfpath = "src\\test\\resources\\Properties\\config.properties";
	//Declare global variable and objects and to external jar and utilities
	
	//static in base class common memory
	 	 static WebSiteUtility ws;
		 static  WebDriver Abhi ; //open browser
	     static String x= "https://www.google.com";
	     static FluentWait<WebDriver> wait ;
	     static GooglesearchPage gp;
	}
