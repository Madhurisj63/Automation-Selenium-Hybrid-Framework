package com.practice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionValidation {
	@Test
	void method() {
		int a=10;
		int b=20;
		int sum=a+b;
		//Hard Assert
		//Assert.assertEquals(sum, 20);
		//Assert.assertTrue(sum==20);
		SoftAssert sa=new SoftAssert();
		//sa.assertEquals(sum, 20);
		sa.assertTrue(sum==20);
		System.out.println("Pass");
		sa.assertAll();
	}

}
