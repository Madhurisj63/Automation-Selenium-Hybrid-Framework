package com.Demowebshop.genericutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {
	WebDriver driver;
	public WebDriverUtility(WebDriver driver) {
		this.driver=driver;
	}
	//maximize
	public void maximizeTheBrowserWindow() {
		driver.manage().window().maximize();
		
	}
	//Implicit wait
	public void waitForElementsToLoad(long secondsToWait) {
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	}
	//Navigate
	public void navigateToApplication(String fullUrl) {
			driver.get("https://demowebshop.tricentis.com/");
	}
	//Fetch Title
	public void fetchTitleOfCurrentPage() {
		driver.getTitle();
	}
	//Fetch url
	//navigate
	//manage methods
	
	
	//Quit
	public void quiteBrowser() {
			driver.quit();
	}
}
