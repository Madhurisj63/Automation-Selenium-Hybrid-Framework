package com.Demowebshop.genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {

	public String readDataFromPropertyFileUsingKey (String key) throws FileNotFoundException, IOException {
		//Read data from properties file

		Properties property=new Properties();
		property.load(new FileInputStream("./src/test/resources/Common-TestData/Login.properties"));
		return  property.getProperty(key);
		
		
	
		
		
		

	}

}
