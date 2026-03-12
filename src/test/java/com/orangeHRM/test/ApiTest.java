package com.orangeHRM.test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.utilities.ApiUtility;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

import io.restassured.response.Response;

public class ApiTest {
	
	@Test()
	public void verifyGetUserAPI() {

		SoftAssert softAssert = new SoftAssert();
		// STEP1: define api endpoint
		String endpoint = "https://jsonplaceholder.typicode.com/users/1";
		ExtentManager.logStep("API Endpoint: " + endpoint);

		// STEP2: Send GET Request
		ExtentManager.logStep("Sending GET Request to the API");
		Response response = ApiUtility.sendGetRequest(endpoint);

		// STEP3: validate the status code
		ExtentManager.logStep("validating API Response status code");
		boolean isStatusCodeValid = ApiUtility.validateStatusCode(response, 200);

		AssertJUnit.assertTrue(isStatusCodeValid, "Status code is not as expected");

		if (isStatusCodeValid) {
			ExtentManager.logStepValidationForAPI("Status code validation passed");
		} else {
			ExtentManager.logFailureAPI("Status code validation failed");
		}

		// STEP4: validate username
		ExtentManager.logStep("validating response body for username");
		String userName = ApiUtility.getJsonValue(response, "username");
		boolean isUserNameValid = "Bret".equals(userName);
		AssertJUnit.assertTrue(isUserNameValid, "username not valid");
		if (isUserNameValid) {
			ExtentManager.logStepValidationForAPI("UserName validation passed");
		} else {
			ExtentManager.logFailureAPI(" UserName validation failed");

		}

		// STEP4: validate email
		ExtentManager.logStep("validating response body for email");
		String userEmail = ApiUtility.getJsonValue(response, "emil");
		boolean isEmailValid = "Sincere@april.biz".equals(userEmail);
		AssertJUnit.assertTrue(isEmailValid, "username not valid");
		if (isEmailValid) {
			ExtentManager.logStepValidationForAPI("email validation passed");
		} else {
			ExtentManager.logFailureAPI("email validation failed");

		}
	}

}