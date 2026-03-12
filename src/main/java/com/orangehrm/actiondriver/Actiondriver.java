package com.orangehrm.actiondriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.base.Baseclass;
import com.orangehrm.utilities.ExtentManager;

public class Actiondriver {
	
	private WebDriver driver;
	private WebDriverWait wait;
	public static final Logger logger = Baseclass.logger;
	
	public Actiondriver(WebDriver driver) {
		this.driver = driver;
		int explicitWait = Integer.parseInt(Baseclass.getprop().getProperty("explicitWait"));
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		logger.info("webdriver instance is created.");
		
	}
	
	public void click(By by) {
		
		try {
			applyBorder(by,"green");
			String elementDescription = getElementDiscription(by);
			waitforElementToBeClickable(by);
			driver.findElement(by).click();
			ExtentManager.logStep("clicked the element: "+elementDescription);
			logger.info("click an element-->"+elementDescription);
		} catch (Exception e) {
			applyBorder(by,"red");
			System.out.println("Unable to click the element:"+e.getMessage());
			logger.error("enable to click element");
		}
	}
	
	public void enterText(By by,String value) {
		try {
			WaitForElementToBeVisible(by);
			applyBorder(by,"green");
			//driver.findElement(by).clear();
			//driver.findElement(by).sendKeys(valve);
		WebElement element = driver.findElement(by);
		element.click();
		element.sendKeys(value);
		ExtentManager.logFailure(Baseclass.getDriver(), "Unable to click element:","unable click");
		logger.info("enter text on:"+getElementDiscription(by)+" " +value);
		} catch (Exception e) {
			applyBorder(by,"red");
			System.out.println("unable to enter the valve"+e.getMessage());
		}
	}
	
	public String getText(By by) {
		try {
			WaitForElementToBeVisible(by);
			applyBorder(by,"green");
			return driver.findElement(by).getText();
		} catch (Exception e) {
			applyBorder(by,"red");
			logger.error("unable to get the text:"+e.getMessage());
			return "";
		}
	}
	
	public boolean compareText(By by,String expectedText) {
		try {
			WaitForElementToBeVisible(by);
			String actualText =  driver.findElement(by).getText();
			if(expectedText.equals(actualText)) {
				applyBorder(by,"green");
				System.out.println("Text are Matching"+actualText+" equals "+expectedText);
				ExtentManager.logStepWithScreenshot(Baseclass.getDriver(), "compare text", "Text variefied succesful! "+actualText+ " equals " +expectedText);
				return true;
			}else {
				applyBorder(by,"red");
				System.out.println("Text are not Matching"+actualText+" not equals "+expectedText);
				ExtentManager.logFailure(Baseclass.getDriver(), "compare text failed", "Text comparision failed! "+actualText+ " not equals " +expectedText);
				return false;
			}
		} catch (Exception e) {
			logger.error("unable to compare text:"+e.getMessage());
		}
		return false;
		
	}
	
	public boolean isDisplayed(By by) {
		try {
			WaitForElementToBeVisible(by);
			applyBorder(by,"green");
			logger.info("element is displayed:" +getElementDiscription(by));
			ExtentManager.logStep("element is displayed: "+getElementDiscription(by));
			return driver.findElement(by).isDisplayed();
			
		} catch (Exception e) {
			applyBorder(by,"red");
			logger.error("element is not displayed:"+e.getMessage());
			ExtentManager.logFailure(Baseclass.getDriver(),"element isnot displayed: ","Element is not displayed"+getElementDiscription(by));
			return false;
		}
	}
	
	public void waitForThePageLoad(int timeoutInSec) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeoutInSec)).until(WebDriver -> ((JavascriptExecutor) WebDriver).executeScript("return document.readyState").equals("complete"));
			logger.info("Page loaded Successfully.");
		} catch (Exception e) {
			logger.error("Page did not load within  "+ timeoutInSec+ " seconds.exception: "+e.getMessage());
		}
		
	}
	
	public void scrollToElement(By by) {
		try {
			applyBorder(by,"green");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement element = driver.findElement(by);
			js.executeScript("arguments[0].scrollIntoView(true);",element);
		} catch (Exception e) {
			applyBorder(by,"red");
			logger.error("unable to locate element"+e.getMessage());
		}
	}

	private void waitforElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			logger.error("element is not clickable:"+e.getMessage());
		}
	} 
	
	private void WaitForElementToBeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			logger.error("element is not visible:"+e.getMessage());
		}
	}
	
	public String getElementDiscription(By locator) {
		if(driver==null)
			return "driver is null";
		if(locator==null)
			return "locator is null";
		
		try {
			WebElement element =  driver.findElement(locator);
			
			String name =  element.getDomAttribute("name");
			String id = element.getDomAttribute("id");
			String text = element.getText();
			String classname = element.getDomAttribute("class");
			String placeHolder = element.getDomAttribute("placeholder");
			
			
			if(isNotEmpty(name)) {
				return "Element with name:" +name;
			}
			else if (isNotEmpty(id)) {
				return "Element with id:" +id;
			}
			else if(isNotEmpty(text)) {
				return "Element with text:" + truncate(text,50);
			}
			else if(isNotEmpty(classname)) {
				return "Element with class:" +classname;
			}
			else if(isNotEmpty(placeHolder)) {
				return "Element with placeholder:" +placeHolder;
			}
		} catch (Exception e) {
			logger.error("Unable to describe the element"+e.getMessage());
		}
		return "Unable to describe the element";
	}
	
	
	private boolean isNotEmpty(String value) {
		return value!=null && !value.isEmpty();
	}
	
	private String truncate(String value,int maxLength) {
		if(value==null || value.length()<=maxLength) {
			return value;
		}
		return value.substring(0, maxLength)+"...";
	}
	
	//utility method to border an element
	public void applyBorder(By by,String color) {
		try {
			//locate the element
			WebElement element = driver.findElement(by);
			//apply the border
			String script = "arguments[0].style.border='3px solid "+color+"'";
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript(script, element);
			logger.info("Applied the border with color "+color+" to element "+getElementDiscription(by));
		} catch (Exception e) {
			logger.warn("Failed to apply the border to an element:"+getElementDiscription(by),e);
		}
		
}
}
