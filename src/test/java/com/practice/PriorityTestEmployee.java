package com.practice;

import org.testng.annotations.Test;

public class PriorityTestEmployee {
	@Test(priority = 0)
	void employeeCreated() {
		System.out.println("Employee is created");
	}
	
	@Test(priority = 1, enabled =false)
	void editDetails() {
		System.out.println("Employee details are edited");
	}
	
	@Test(priority = 2, enabled =true)
	void deletDetails() {
		System.out.println("Employee details are deleted");
	}

}
