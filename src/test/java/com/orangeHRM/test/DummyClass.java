package com.orangeHRM.test;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.orangehrm.base.Baseclass;
import com.orangehrm.utilities.ExtentManager;

public class DummyClass extends Baseclass{
	@Test
	public void dummytest() {
	//	ExtentManager.startTest(" DummyTest");
		ExtentManager.logStep("navigating to login page entering username and password");
		ExtentManager.logStep("verify the title");
		String title = getDriver().getTitle();
		assert title.equals("OrangeHRM"): "Test Failed - Title is not matching";
		
		System.out.println("Test Passed and title is matching");
		ExtentManager.logStep("validation successful");
		
		
	}

}
