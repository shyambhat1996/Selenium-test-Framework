package com.orangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangehrm.base.Baseclass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.ExtentManager;

public class LoginPageTest extends Baseclass{

	
	 
	private LoginPage loginpage;
	private HomePage homepage;
	
	
	@BeforeMethod
	public void setupPages() {
		loginpage = new LoginPage(getDriver());
		homepage = new HomePage(getDriver());
	}
	
	@Test(dataProvider = "validLoginData",dataProviderClass = DataProvider.class)
	public void verifyLoginTest(String username, String password) {
		//ExtentManager.startTest("Valid Login Test");
		ExtentManager.logStep("navigating to login page entering username and password");
		loginpage.login(username, password);
		ExtentManager.logStep("verifying admin tab is visible or not");
		Assert.assertTrue(homepage.isAdminTabVisible(),"Admin should be visible after successful login");
		ExtentManager.logStep("validation successful");
		homepage.logOut();
		ExtentManager.logStep("logged out succesfully");
		staticWait(2);
	}
	@Test(dataProvider = "invalidLoginData",dataProviderClass = DataProvider.class)
	public void invlidLoginTest(String username, String password) {
		//ExtentManager.startTest("inValid Login Test");
		ExtentManager.logStep("navigating to login page entering username and password");
		loginpage.login(username, password);
		String expectedErrorMessage = "Invalid credentials";
		Assert.assertTrue(loginpage.verifyErrorMessage(expectedErrorMessage),"Test FAILED: Invalid Error Message");
		ExtentManager.logStep("validation successful");
		ExtentManager.logStep("logged out succesfully");
	}
}
