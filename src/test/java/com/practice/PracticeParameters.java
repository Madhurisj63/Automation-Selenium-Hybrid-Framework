package com.practice;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class PracticeParameters {
	@Parameters("firstName")
	@Test
	void myDetails(String firstName) {
		
		System.out.println("My name is :" + firstName);
	
	
	}

}
