package com.orangehrm.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
	
	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static Map<Long,WebDriver> driverMap= new HashMap<>();
	
	public  synchronized static ExtentReports getReporter() {
		
		if(extent==null) {
			String reportPath = System.getProperty("user.dir")+"/src/test/resources/ExtentReport/ExtentReport.html";
		ExtentSparkReporter spark	= new ExtentSparkReporter(reportPath);
		spark.config().setReportName("Automation Test Report");
		spark.config().setDocumentTitle("OrangeHRM Report");
		spark.config().setTheme(Theme.DARK);
		
	    extent = new ExtentReports();
	    extent.attachReporter(spark);
	    
	    extent.setSystemInfo("Operating System", System.getProperty("os.name"));
	    extent.setSystemInfo("Java version", System.getProperty("java.version"));
	    extent.setSystemInfo("User Name", System.getProperty("user.name"));
		}
		
		return extent;
	}
	
	//start the test
	public  synchronized static ExtentTest startTest(String testname) {
		ExtentTest extentTest  = getReporter().createTest(testname);
		test.set(extentTest);
		return extentTest;
	}
	//end the test
	public synchronized static void endTest() {
		getReporter().flush();
	}
	
	//get current thread test
	public synchronized static ExtentTest getTest() {
		return test.get();	
	}
	
	//method to get the name of the current test
	public static String getTestName() {
		 ExtentTest currentTest = getTest();
		 if(currentTest!=null) {
			return currentTest.getModel().getName();
		 }
		 else {
			 return "No test is currently active for this thread";
		 }
		}
	
	//log a step
	public static void logStep(String logMessage) {

	    if(getTest()!=null) {
	        getTest().info(logMessage);
	    } else {
	        System.out.println("ExtentTest not initialized: " + logMessage);
	    }
	}
	//log a step validation 
	public static void logStepValidationForAPI(String logMessage) {
		getTest().pass(logMessage);
	}
	
	//log a failure  for api
	public static void logFailureAPI(String logMessage) {
		String colorMessage = String.format("<span style='color:red;'>%s</span>", logMessage);
		getTest().fail(colorMessage);
		
	}
	
	//log a failure
		public static void logFailure(WebDriver driver,String logMessage,String ScreenShotMessage) {
			String colorMessage = String.format("<span style='color:red;'>%s</span>", logMessage);
			getTest().fail(colorMessage);
			attachScreenShot(driver,ScreenShotMessage);
		}
	
	//log a skip
	public static void logSkip(String logMessage) {
		String colorMessage = String.format("<span style='color:orange;'>%s</span>", logMessage);
		getTest().skip(colorMessage);
	}
	
	//take a ss with date and time
	public synchronized static String takeScreenShot(WebDriver driver,String ScreenShotName) {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src =  ts.getScreenshotAs(OutputType.FILE);
		//format date and time for file name
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		
		//saving  ss to a file
		String destPath = System.getProperty("user.dir")+"/src/test/resources/Screenshot/"+ScreenShotName+"_"+timeStamp+".png";
		
		File finalPath =  new File(destPath);
		try {
			FileUtils.copyFile(src, finalPath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//convert ss to Base64 for embedding in the report
		String base64Format = convertToBase64(src);
		return base64Format;
	}
	
	//convert screenshot to base64format
	public static String convertToBase64(File screenShotFile) {
		String base64Format = "";
		//read the file content into byte array
		try {
			byte[] fileContent = FileUtils.readFileToByteArray(screenShotFile);
			base64Format = Base64.getEncoder().encodeToString(fileContent);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return base64Format;
		
		
	}
	
	//attach ss to report using base64
	public synchronized static void attachScreenShot(WebDriver driver,String message) {
		try {
			String screenShotBase64 = takeScreenShot(driver, getTestName());
			getTest().info(message,com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(screenShotBase64).build());
		} catch (Exception e) {
			getTest().fail("Failed to attach ScreenShot:"+message);
			e.printStackTrace();
		}
	}
	
	//register webdriver for current thread
	public static void registerDriver(WebDriver driver) {
		driverMap.put(Thread.currentThread().getId(), driver);
	}

	public static void logStepWithScreenshot(WebDriver driver, String string, String string2) {
		// TODO Auto-generated method stub
		
	}
}
