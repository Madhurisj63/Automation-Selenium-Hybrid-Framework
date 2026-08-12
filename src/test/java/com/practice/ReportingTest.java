package com.practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ReportingTest {
	@Test
	void method()
	{
		System.out.println("Hi Console");
		Reporter.log("Hi Testing");
		Reporter.log("Hi Testing(F)", false);
		Reporter.log("Hi Testing(P)", true);
	}
}
