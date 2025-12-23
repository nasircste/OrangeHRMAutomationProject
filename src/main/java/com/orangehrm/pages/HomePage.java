package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {
 
	private ActionDriver actionDriver;
	
	//define locators using By class
	private By adminTab=By.xpath("//span[text()='Admin']");
	private By userIDButton=By.xpath("//span[@class='oxd-userdropdown-tab']");
	private By logoutButton=By.xpath("//a[normalize-space()='Logout']");
	private By orangeHRMlogo=By.xpath("//img[@alt='client brand banner']");
	
	//Initialize the ActionDriver object by passing webdriver instance 
	/*public HomePage (WebDriver driver)
	{
		this.actionDriver=new ActionDriver(driver);
	}
	*/
	
	
	  public HomePage(WebDriver driver)
	    {
	    	this.actionDriver=BaseClass.getActionDriver();
	    }
	
	//method to verify if admin tab is visible
	public boolean isAdminTabVisible()
	{
		return actionDriver.isDisplayed(adminTab);
	}
	public boolean verifyOrangeHRMlogo()
	{
		return actionDriver.isDisplayed(orangeHRMlogo);
	}
	
	//method to perform logout operation 
	public void logout()
	{
		actionDriver.click(userIDButton);
		actionDriver.click(logoutButton);
	}
}
