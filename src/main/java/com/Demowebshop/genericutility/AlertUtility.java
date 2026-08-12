package com.Demowebshop.genericutility;

import org.openqa.selenium.WebDriver;

public class AlertUtility {
	WebDriver driver;
	public AlertUtility(WebDriver driver) {
		this.driver=driver;
	}
	//ok
	public void clickOnOk() {
		driver.switchTo().alert().accept();
	}
	//cancel
	public void clickOnCancel() {
		driver.switchTo().alert().dismiss();
	}
	//write
	public void sendText(String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	//message
	
	public String getAlertMessage() {
		return driver.switchTo().alert().getText();
	}
}
