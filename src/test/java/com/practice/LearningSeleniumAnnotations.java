package com.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Demowebshop.genericutility.WebDriverUtility;

public class LearningSeleniumAnnotations {
	WebDriver driver;
	public LearningSeleniumAnnotations(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="small-searchterms")
	WebElement searchTextField;
	
	@FindBy(css= "[value='Search']")
	WebElement searchButton;
	
	//Business Logic
	void searchForProduct(String productName) {
		searchTextField.sendKeys(productName);
		searchButton.click();
	}
	
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		WebDriverUtility wu=new WebDriverUtility(driver);
		wu.maximizeTheBrowserWindow();
		wu.waitForElementsToLoad(15);
		wu.navigateToApplication("https://demowebshop.tricentis.com/");
		LearningSeleniumAnnotations ls = new LearningSeleniumAnnotations(driver);
		ls.searchForProduct("Mobile");
	}

}
