package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;

import com.orangehrm.actiondriver.Actiondriver;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.LoggerManager;

public class Baseclass {
	
	
	protected static Properties prop;
	//protected static WebDriver driver;
	//private static Actiondriver actiondriver;
	
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<Actiondriver> actiondriver = new ThreadLocal<>();
	public static final Logger logger = LoggerManager.getLogger(Baseclass.class);
	
	protected ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);
	
	public SoftAssert getSoftAssert() {
		return softAssert.get();
	}

	
	
	@BeforeSuite
	
	public void logconfig() throws IOException {
		prop = new Properties();
		FileInputStream fs = new FileInputStream("src/main/resources/config.properties");
		prop.load(fs);
		logger.info("config.prop file loaded");
		
		//start the extent report
		//ExtentManager.getReporter();
		
	}
	
	@BeforeMethod 
	public synchronized void setup() throws IOException {
		
		System.out.println("Setting up the browser"+this.getClass().getSimpleName());
			launchBrowser();
			ConfigureBrowser();
			staticWait(2);
			
			logger.info("Webdriver initialized and browser maximized");
			logger.trace("this is a Trace message");
			logger.error("this is a error message");
			logger.debug("this is a debug message");
			logger.fatal("this is a fatal message");
			logger.warn("this is a warn message");
		/*	
			if(actiondriver == null) {
			actiondriver = 	new Actiondriver(driver);
			System.out.println("Action driver instance is created");
			logger.info("ActionDriver instance is created."+Thread.currentThread().getId());
			}
	}*/
			
			actiondriver.set(new Actiondriver(getDriver()));
			logger.info("Actiondriver initialized for thread:  "+Thread.currentThread().getId());
	}
	private synchronized void launchBrowser() {
		
		String browser = prop.getProperty("browser");
		
		if(browser.equalsIgnoreCase("chrome")) {
			//driver = new ChromeDriver();
			driver.set(new ChromeDriver());
			ExtentManager.registerDriver(getDriver());
			logger.info("chrome driver initialization");
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			//driver = new FirefoxDriver();
			driver.set(new FirefoxDriver());
			ExtentManager.registerDriver(getDriver());
			logger.info("firefox driver initialization");
		}
		else if(browser.equalsIgnoreCase("edge")) {
			//driver = new EdgeDriver();
			driver.set(new EdgeDriver());
			ExtentManager.registerDriver(getDriver());
			logger.info("edge driver initialization");
			
		}
		else {
			throw new IllegalArgumentException("Browser not supported :"+browser);
			
		}
	}
	
	private void ConfigureBrowser() {
		
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
		
		getDriver().manage().window().maximize();
		try {
			getDriver().get(prop.getProperty("url"));
		} catch (Exception e) {
			System.out.println("Failed to navigate to the url:"+e.getMessage());
		}
		
	}
	
	@AfterMethod
	public synchronized void teardown() {
		if(driver!=null) {
			try {
				getDriver().quit();
			} catch (Exception e) {
				System.out.println("unable to close the driver:"+e.getMessage());
			}
		}
		logger.info("Webdriver instance is closed");
		System.out.println("Webdriver instaance is closed");
		actiondriver.remove();
		//driver = null;
		//actiondriver = null;
		//ExtentManager.endTest();
		
	}
	
	public static Properties getprop() {
		return prop;
	}
	
//	public WebDriver getDriver() {
//		return driver;
//	}
	
	public static  WebDriver getDriver() {
		
		
		if(driver.get()==null) {
			System.out.println("Webdriver is not initialized");
			throw new IllegalStateException("Webdriver is not initialized");
		}
		return driver.get();
	}
	
public static  Actiondriver getActionDriver() {
		
		
		if(actiondriver.get()==null) {
			System.out.println("Actiondriver is not initialized");
			throw new IllegalStateException("Actiondriver is not initialized");
		}
		return actiondriver.get();
	}
	
	public void setDriver(ThreadLocal<WebDriver> driver) {
		this.driver = driver;
	}
	
	public void staticWait(int seconds) {
		
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
}
 