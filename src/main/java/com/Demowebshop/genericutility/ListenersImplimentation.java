package com.Demowebshop.genericutility;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenersImplimentation extends BaseClass implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("==Stsrting Test" +result.getName(),true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("Test Pass" +result.getName(),true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("Test Failed" +result.getName(),true);
		//write the code to take the screenshot
		ScreenshotUtility su= new ScreenshotUtility(driver);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("Test Skipped" +result.getName(),true);
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("==Execution Stsart===",true);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("==Execution Finish==",true);
	}
	

}
