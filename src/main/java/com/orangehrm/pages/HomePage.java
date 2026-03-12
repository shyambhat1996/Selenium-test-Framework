package com.orangehrm.pages;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import org.apache.poi.ss.formula.functions.Value;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.Actiondriver;
import com.orangehrm.base.Baseclass;

public class HomePage {
	
	private Actiondriver actiondriver;
	
	private By adminTab = By.xpath("//span[text()='Admin']");
	
	private By userIdButton = By.className("oxd-userdropdown-img");
	
	private By logoutButton = By.xpath("//a[text()='Logout']");
	
	private By orangeHRMLogo = By.xpath("//img[@alt=\"client brand banner\"]");
	
	private By pimTab = By.xpath("//h6[text()='PIM']");
	
	private By employeeSearch = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div/div/div/input");
	
	private By searchButton = By.xpath("//button[@type = 'submit']");
	
	private By emplFirstAndMiddlename = By.xpath("//div[@class='oxd-table-card']/div/div[3]");

	private By emplLastName = By.xpath("//div[@class='oxd-table-card']/div/div[4]");
	//public HomePage(WebDriver driver) {
	//	this.actiondriver =  new Actiondriver(driver);
//	}
	
	public HomePage(WebDriver driver) {
		this.actiondriver = Baseclass.getActionDriver();
	}
	
	public boolean isAdminTabVisible() {
		return actiondriver.isDisplayed(adminTab);
		
	}
	
	public boolean verifyOrangHRMLogo() {
		return actiondriver.isDisplayed(orangeHRMLogo);
	}
	
	//method to naavigate to pim tab
	public void clickOnPimTab() {
		actiondriver.click(pimTab);
	}
	
	//employee search
	public void employeeSearch(String value) {
		actiondriver.enterText(employeeSearch, value);
		actiondriver.click(searchButton);
		actiondriver.scrollToElement(emplFirstAndMiddlename);	
		
	}
	
	//verify employee Last name
	public boolean verifyEmployeeLastName(String empLastNameFromDB) {
		return actiondriver.compareText(emplLastName, empLastNameFromDB);
	}
	//verify employee first and middle name
	public boolean verifyEmployeeFirstAndMiddleName(String empFirstAndMiddleNameFromDB) {
		return actiondriver.compareText(emplFirstAndMiddlename, empFirstAndMiddleNameFromDB);
	}
	
	public void logOut() {
		actiondriver.click(userIdButton);
		actiondriver.click(logoutButton);
	}
	
}
