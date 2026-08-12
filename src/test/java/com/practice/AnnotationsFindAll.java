package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AnnotationsFindAll {
	WebDriver driver;
	public AnnotationsFindAll(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindAll ({@FindBy(id="small-searchterms"), @FindBy(name="q")})
	WebElement SearchTextField;
	
	@FindAll ({@FindBy(css = "[value='Search']"), @FindBy(tagName="input")})
	WebElement searchButton;
	
	//Business logic
	public void searchForProduct(String productName) {
		SearchTextField.sendKeys(productName);
		searchButton.click();
	}
		public static void main(String[] args) {
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));
			driver.get("https://demowebshop.tricentis.com/");
			AnnotationsFindAll fa =new AnnotationsFindAll(driver);
			fa.searchForProduct("laptop");
		}
	}

