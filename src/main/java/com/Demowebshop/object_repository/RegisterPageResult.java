package com.Demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPageResult {
	WebDriver driver;
	public RegisterPageResult(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css = "[class='result']")
	private WebElement successText;
	
	public String getSuccessMessage() {
		return successText.getText();
	}

}
