package com.Demowebshop.genericutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FrameUtility {
	WebDriver driver;
	
	public void switchFrameByIndex(int frameIndex) {
		driver.switchTo().frame(frameIndex);	
	}
	public void switchFrameByNameOrId(String nameOrId) {
		driver.switchTo().frame(nameOrId);
	}
	public void switchFrameElement(WebElement frameElement) {
		driver.switchTo().frame(frameElement);
	}
	public void switchToParentFrame() {
		driver.switchTo().parentFrame();
	}
	public void switchToMainPageFromAnyFrame( ) {
		driver.switchTo().defaultContent();
	}

}
