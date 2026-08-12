package com.Demowebshop.genericutility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {
	//TimeStamp
	public String getTimeStamp() {
		//DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss");
		return LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss"));
		
	}
	//Generate Random number
	public int getRandomNumber(int boundry) {
		Random random=new Random();
		return random.nextInt(boundry);
	}

}
