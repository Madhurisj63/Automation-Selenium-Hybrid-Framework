package com.demowebshop.test.login.LoginTest;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.Demowebshop.genericutility.BaseClass;
import com.Demowebshop.genericutility.ListenersImplimentation;
import com.Demowebshop.object_repository.LoginPage;
import com.Demowebshop.object_repository.WelcomePage;
@Listeners(ListenersImplimentation.class)
public class LoginTest extends BaseClass {
        
	    @Test(groups = {"Regression", "Smoke"})
	    public void LoginAsUser() throws FileNotFoundException, IOException {
		
		WelcomePage wp=new WelcomePage(driver);
		LoginPage lp=new LoginPage(driver);
		wp.clickOnLoginLink();
		lp.loginAsValidUser(email, password);
		
		
		Assert.assertTrue(wp.getUserProfileLink().getText().contains(email));
		Reporter.log("Test Case : Pass", true);
		
      
	}
}



