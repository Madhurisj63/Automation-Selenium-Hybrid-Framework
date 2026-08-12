package com.Demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Demowebshop.genericutility.JavaUtility;

public class RegisterPage {
	WebDriver driver;
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="gender-male")
	private WebElement maleRadioButton;
	@FindBy(id="gender-female")
	private WebElement femaleRadioButton;
	
	@FindBy(id="FirstName")
	private WebElement firstNameTextField;
	@FindBy(id="LastName")
	private WebElement lastNameTextField;
	@FindBy(id="Email")
	private WebElement emailTextField;
	@FindBy(id="Password")
	private WebElement passwordTextField;
	
	@FindBy(id="ConfirmPassword")
	private WebElement confirmPasswordTextField;
	
	@FindBy(id="register-button")
	private WebElement registerButton;
	
	

	
	//registe
	public void registerAsValidUser(String firstName, String lastName,String gender, String email, String password ) {
		JavaUtility ju=new JavaUtility();
		if (gender.contains("Male")) {
			maleRadioButton.click();
		}else {
			femaleRadioButton.click();
		}
		
		firstNameTextField.sendKeys(firstName);
		lastNameTextField.sendKeys(lastName);
		
		emailTextField.sendKeys(firstName+ju.getRandomNumber(999999)+email);
		passwordTextField.sendKeys(password);
		confirmPasswordTextField.sendKeys(password);
		registerButton.click();
	

	}
}
