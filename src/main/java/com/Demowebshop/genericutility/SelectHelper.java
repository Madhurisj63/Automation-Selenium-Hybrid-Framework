package com.Demowebshop.genericutility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectHelper {
	WebElement element;
	Select select;
	public SelectHelper(WebElement element) {
		this.element=element;
		select=new Select(element);
		
	}
	//select by index
	public void selectOptionUsingIndex(int index) {
		select.selectByIndex(index);
	}
     //By value
	public void selectByValue(String value) {
		select.selectByValue(value);
	}
	//by visible text
	public void selectOptionUsingVisibleText(String visibleText) {
		select.selectByContainsVisibleText(visibleText);
	}
	//deselection
	public void deselectUsingIndex(int index) {
		select.deselectByIndex(index);
	}
	public void deselectUsingValue(String value) {
		select.deselectByValue(value);
	}
	public void deselectUsingVisibleText(String visibleText) {
		select.deselectByVisibleText(visibleText);
	}
	public void deselectUsingpartialText(String visibleText) {
		select.deSelectByContainsVisibleText(visibleText);
	}
}
