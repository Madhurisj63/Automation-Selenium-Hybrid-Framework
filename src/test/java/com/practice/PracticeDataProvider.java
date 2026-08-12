package com.practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PracticeDataProvider {
	@DataProvider(name= "LoginDetails")
	public Object[][] getLoginData() {
	//	return new Object[][] {
	//		{"user1","pass1"},
	//		{"user2","pass2"},
	//		{"user3","pass3"},
		
	//	};
		Object[][] dataset=new Object[][] {
			        {"user1","pass1"},
					{"user2","pass2"},
					{"user3","pass3"},
				
			};
			return dataset;
		}
	@Test(dataProvider = "LoginDetails")
	void loginTest(String userName, String password) {
		System.out.println("My userName is: "+userName);
		System.out.println("My password is: "+password);
		
	}

}
