package com.Demowebshop.genericutility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
	WebDriver driver;
	JavaUtility ju= new JavaUtility();
	String filePath= "./FailedScreenshot/failed_DWSShot.png"+ju.getTimeStamp()+"png";
	
	public ScreenshotUtility(WebDriver driver) {
		this.driver=driver;
	}
	public void takeScreenshotOfPage() throws IOException {
		TakesScreenshot ts=(TakesScreenshot) driver;
		//File temp = ts.getScreenshotAs(OutputType.FILE);
		//File perm = new File(filePath);
		FileHandler.copy(ts.getScreenshotAs(OutputType.FILE) , new File(filePath));
		
	}

}
