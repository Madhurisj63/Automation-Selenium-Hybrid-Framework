package com.practice;

import org.testng.annotations.Test;

public class PriorityTest {
	@Test(description="Verify the user is able to create an account", priority=0)
	void createCustomer() {
		System.out.println("Customer is created");
	}
	@Test(priority = 1, enabled = false, dependsOnMethods = "createCustomer")
	void editeCustomer() {
		System.out.println("Customer details are edited");
	}
	@Test(priority = 2, dependsOnMethods = "createCustomer",enabled=false)
	void deletedCustomer() {
		System.out.println("Customer details are deleted");
	}
	
	
}
