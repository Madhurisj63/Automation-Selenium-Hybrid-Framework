package com.demowebshop_test_register;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.Demowebshop.genericutility.BaseClass;
import com.Demowebshop.genericutility.DataProviderUtility;
import com.Demowebshop.object_repository.RegisterPage;
import com.Demowebshop.object_repository.RegisterPageResult;
import com.Demowebshop.object_repository.WelcomePage;


public class RegisterTest extends BaseClass {
    @Test(groups = "Regression")
	public void registerValiduser() throws FileNotFoundException, IOException {
		
		//reading test specific data from excel file
		
		String firstname=eu.readDataFromSpecificCell(eu.filePathRegister, "Register", 1, 1);
	    String lastname=eu.readDataFromSpecificCell(eu.filePathRegister, "Register", 1, 2);
		String gender=eu.readDataFromSpecificCell(eu.filePathRegister, "Register", 1, 3);
		String email=eu.readDataFromSpecificCell(eu.filePathRegister, "Register", 1, 4);
		String password=eu.readDataFromSpecificCell(eu.filePathRegister, "Register", 1, 5);
		
		
		
		WelcomePage wp=new WelcomePage(driver);
		RegisterPage rp=new RegisterPage(driver);
		RegisterPageResult rrp=new RegisterPageResult(driver);
	    wp.clickOnRegisterLink();
	    rp.registerAsValidUser(gender, firstname, lastname, email, password);
		
		
	    Assert.assertTrue(rrp.getSuccessMessage().contains("registration completed"));
	    Reporter.log("Test Case pass", true);
		
	}
    @Test(dataProvider = "RegisterUser", dataProviderClass =com.Demowebshop.genericutility.DataProviderUtility.class)
    public void registerMultipleUsers(String firstname,String lastname,String gender,String email,String password) {
    	
    	WelcomePage wp=new WelcomePage(driver);
		RegisterPage rp=new RegisterPage(driver);
		RegisterPageResult rrp=new RegisterPageResult(driver);
	    wp.clickOnRegisterLink();
	    rp.registerAsValidUser(firstname,lastname,gender,email,password);
		
		
	    Assert.assertTrue(rrp.getSuccessMessage().contains("registration completed"));
	    Reporter.log("Test Case pass", true);
    	
    	
    }

}
