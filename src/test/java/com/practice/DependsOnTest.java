package com.practice;

import org.testng.annotations.Test;

public class DependsOnTest {
	@Test(priority=0,timeOut = 3000)
	void fruit() throws InterruptedException {
		System.out.println("Fruits");
		Thread.sleep(4000);
	}
	@Test(priority=2)
	void apple() {
		System.out.println("Apples");
	}
	
	@Test(priority=3)
	void grapes() {
		System.out.println("Grapes");
	}
	
	@Test(priority=1,invocationCount=100,threadPoolSize = 10, invocationTimeOut = 400)
	void seeds() throws InterruptedException {
		System.out.println("Seeds");
		Thread.sleep(1000);
	}
	

}
