package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class AnnotationsFindBys {
	
	WebDriver driver;
	
	public AnnotationsFindBys(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBys({@FindBy(linkText="Log in"), @FindBy(xpath="//a[text()='Log in']")})
	WebElement logInLink;
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));
		driver.get("https://demowebshop.tricentis.com/");
		AnnotationsFindBys lf =new AnnotationsFindBys(driver);
		lf.logInLink.click();
	}

}
