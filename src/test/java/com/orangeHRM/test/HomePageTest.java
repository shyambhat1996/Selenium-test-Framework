package com.orangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangehrm.base.Baseclass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.ExtentManager;

public class HomePageTest extends Baseclass {
	
	private LoginPage loginpage;
	private HomePage homepage;
	
	
	@BeforeMethod
	public void setupPages() {
		loginpage = new LoginPage(getDriver());
		homepage = new HomePage(getDriver());
	}
	@Test(dataProvider = "validLoginData",dataProviderClass = DataProvider.class)
	public void verifyOrangeHRMLogo(String username, String password) {
	//	ExtentManager.startTest("Valid Homepagelogo Test");
		ExtentManager.logStep("navigating to login page entering username and password");
		loginpage.login(username, password);
		ExtentManager.logStep("verify logo is visible or not");
		Assert.assertTrue(homepage.verifyOrangHRMLogo(),"Logo is not visible");
		ExtentManager.logStep("validation successful");
		ExtentManager.logStep("logged out succesfully");
	}

}
