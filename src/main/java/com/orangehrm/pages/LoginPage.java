package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {

	private ActionDriver actionDriver;
	
	//Define locators using By class
	
	private By userNameField=By.xpath("//input[@placeholder='Username']");
    private By passworField=By.xpath("//input[@placeholder='Password']");
    private By loginButton=By.xpath("//button[normalize-space()='Login']");
    private By errorMessage=By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");
    
    
    
    //Initialize the ActionDriver object by passing WebDriver instance 
   /*  public LoginPage(WebDriver driver)
     {
    	 this.actionDriver=new ActionDriver(driver);
     }
    
    */
    
    public LoginPage(WebDriver driver)
    {
    	this.actionDriver=BaseClass.getActionDriver();
    }
    
    //Method to perform login
     public void login(String userName,String password)
     {
    	 actionDriver.enterText(userNameField, userName);
    	 actionDriver.enterText(passworField, password);
    	 actionDriver.click(loginButton);
     }
     //method to check if error message is displayed
     public boolean isErrorMessageDisplayed()
     {
    	return actionDriver.isDisplayed(errorMessage);
     }
     
     //method to get the text from error message 
     public String getErrorMessageText()
     {
    	 return actionDriver.getText(errorMessage);
     }
     
     //verify if error is correct or not
     public boolean verifyErrorMessage(String expectedError)
     {
    	return actionDriver.compareText(errorMessage, expectedError);
     }
}
