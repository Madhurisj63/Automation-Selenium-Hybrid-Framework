package com.Demowebshop.genericutility;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseClass {
	public WebDriver driver;
	public PropertiesUtility pu;
	public WebDriverUtility wu;
	public ExcelUtility eu;
	//public String browser
	public String applicationUrl;
	public String email;
	public String password;
	@BeforeSuite
	public void configBeforeSuite() {
		Reporter.log("----------Triggering Suite and Connecting to Database--------", true);
	}
     @BeforeTest
	public void configBeforeTest() {
		Reporter.log("----------Setting Up Environment Variables and Capabilities--------", true);
	}
	@BeforeClass(alwaysRun = true)
     public void configBeforeClass() throws FileNotFoundException, IOException {
    	//reading common data from properties file
 	    pu=new PropertiesUtility();
 	   eu=new ExcelUtility();
 	    //browser=pu.readDataFromPropertyFileUsingKey("Browser");
 		applicationUrl=pu.readDataFromPropertyFileUsingKey("URL");
 		email=pu.readDataFromPropertyFileUsingKey("validEmail");
 		password=pu.readDataFromPropertyFileUsingKey("validPassword");
	}
	@Parameters("Browser")
	@BeforeMethod(alwaysRun = true)
	public void configBeforeMethod(String browser) throws EncryptedDocumentException , IOException {
   	
   	if(browser.contains("chrome")) {
		driver=new ChromeDriver();
		
	}else if (browser.contains("edge")) {
		driver=new EdgeDriver();
	}else if(browser.contains("firefox")) {
		driver=new FirefoxDriver();
    }
    wu=new WebDriverUtility(driver);
	wu.maximizeTheBrowserWindow();
	wu.waitForElementsToLoad(15);
	wu.navigateToApplication(applicationUrl);
	
}
    
	@AfterMethod(alwaysRun = true)
	public void configAfterMethod() throws IOException {
	 wu.quiteBrowser();
	}
	@AfterClass
	public void configAfterClass() {
	   	 Reporter.log("----------Terminating class--------", true);
	    }
	@AfterTest
	public void configAfterTest() {
	   	 Reporter.log("----------Terminating Test--------", true);
	    }
	@AfterSuite
	public void configAfterSuite() {
	   	 Reporter.log("----------Terminating suite And Disconnecting from database--------", true);
	    }
	
	
	
}


