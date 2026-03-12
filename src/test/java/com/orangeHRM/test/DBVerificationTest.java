package com.orangeHRM.test;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.base.Baseclass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DBConnection;
import com.orangehrm.utilities.ExtentManager;

public class DBVerificationTest extends Baseclass{
	
	private LoginPage loginpage;
	private HomePage homepage;
	
	
	@BeforeMethod
	public void setupPages() {
		loginpage = new LoginPage(getDriver());
		homepage = new HomePage(getDriver());
	}
	
	@Test(dataProvider = "emplVerification",dataProviderClass = DataProvider.class)
	public void verifyEmployeeNameVerificationFromDB(String empID,String empName) {
		ExtentManager.logStep("Logging with Admin credentials");
		loginpage.login(prop.getProperty("username"), prop.getProperty("password"));
		
		SoftAssert softassert = getSoftAssert();
		
		ExtentManager.logStep("click on PIM Tab");
		homepage.clickOnPimTab();
		
		ExtentManager.logStep("Search for employee");
		homepage.employeeSearch(empName);
		
		ExtentManager.logStep("Get The Employee Name From Db");
		String employee_id=empID;
		
		//fetch the data into map
		
		Map<String,String> employeeDetails = DBConnection.getEmployeeDetails(employee_id);
		String emplFirstName =  employeeDetails.get("firstName");
		String emplMiddleName = employeeDetails.get("middleName");
		String emplLastName = employeeDetails.get("lastName");
		
		String empFirstNameAndMiddleName = (emplFirstName+" "+emplMiddleName).trim();
		
		ExtentManager.logStep("verify the employee first and middle name");
		softassert.assertTrue(homepage.verifyEmployeeFirstAndMiddleName(empFirstNameAndMiddleName),"First and middle name adre not matching");
		
		ExtentManager.logStep("verify the emp last name");
		softassert.assertTrue(homepage.verifyEmployeeLastName(emplLastName));
		
		ExtentManager.logStep("database validation completed");
		
		softassert.assertAll();
		
		
	}
	
	

}
