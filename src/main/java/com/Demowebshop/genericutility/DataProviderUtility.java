package com.Demowebshop.genericutility;

import org.testng.annotations.DataProvider;

public class DataProviderUtility {
	@DataProvider(name="RegisterUser")
	public Object[][] registerDataSet(){
		ExcelUtility eu=new ExcelUtility();
		return eu.getExcelFromsheet("Register");
		
	}
}
