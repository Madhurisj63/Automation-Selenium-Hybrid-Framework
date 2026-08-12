package com.Demowebshop.genericutility;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowUtility {
	
	WebDriver driver;
	public WindowUtility(WebDriver driver) {
		this.driver=driver;
	}
	public void switchControlByTitle(String title) {
		
		Set<String> allWindowIds=driver.getWindowHandles();
		for (String windowId : allWindowIds) {
			driver.switchTo().window(windowId);
			if (driver.getTitle().contains(title)) {
				break;
			}
		}
		
		
	}
	public void switchControlByUrl(String url) {
		Set<String> allWindowIds=driver.getWindowHandles();
		for (String windowId : allWindowIds) {
			driver.switchTo().window(windowId);
			if (driver.getTitle().contains(url)) {
				break;
			}
	}

}
}
