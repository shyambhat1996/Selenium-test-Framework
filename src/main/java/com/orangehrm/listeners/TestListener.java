package com.orangehrm.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.orangehrm.base.Baseclass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

public class TestListener implements ITestListener,IAnnotationTransformer {

	
	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}


	//Triggered when the test starts
	@Override
	public void onTestStart(ITestResult result) {
	String testName = 	result.getMethod().getMethodName();
	//start logging in extent report
	ExtentManager.startTest(testName);
	ExtentManager.logStep("Test started: "+testName);
	}

	
	//Trigerred when the test succeed
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = 	result.getMethod().getMethodName();
		
		if(!result.getTestClass().getName().toLowerCase().contains("api")){
		ExtentManager.logStepWithScreenshot(Baseclass.getDriver(), "Test passed successfully", "test passed");
	}
		else {
			ExtentManager.logStepValidationForAPI( "Test End" + testName + "-test passed");
		}
	}
	//Trigerred when the test failed
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = 	result.getMethod().getMethodName();
		String failurMsg =  result.getThrowable().getMessage();
		ExtentManager.logStep(failurMsg);
		if(result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logFailure(Baseclass.getDriver(), "TestFailed", "test failed");
		}else {	
		ExtentManager.logFailureAPI( "Testend"+ testName+ "test failed");
	}
	}

	//trigeered when the test skips
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = 	result.getMethod().getMethodName();
		ExtentManager.logSkip("test skipped"+testName);
		
	}

	//Triggered when the suite starts
	@Override
	public void onStart(ITestContext context) {
		//initialize the extent reports
		ExtentManager.getReporter();
	}

	//Triggered when the suite ends
	@Override
	public void onFinish(ITestContext context) {
		//flush the report
		ExtentManager.endTest();
	}
	
	

}
