package com.Demowebshop.genericutility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsHelper {
	Actions act;
	//click(left,right,double)
	public ActionsHelper(WebDriver driver) {
		act=new Actions(driver);
	}
	public void mouseLeftClick(WebElement target) {
		act.click(target).perform();
	}
	//DragandDrop
	public void dragElementToTargetElement(WebElement source , WebElement target) {
		act.dragAndDrop(source, target).perform();
	}
	public void pressEnter() {
		act.sendKeys(Keys.ENTER).perform();
	}
	
	
	//mouse Hover
	//scrolling
	//click and hold(with and without release
	
	//press enter
	//press tab
	//press navigation arrows
	

}
