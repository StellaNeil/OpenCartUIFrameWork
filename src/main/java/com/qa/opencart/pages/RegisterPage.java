package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class RegisterPage {
	
	//1. Create the driver
	
	//Registration Page will have its own driver and the ElemenyUtil
	
	private WebDriver driver;
	private ElementUtil eleUtil;
	
	//2. Create the constructor
	
	//Registration Page will have its own constructor also. Constructor Name will be the same as the class name
	
	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
		
	}
	
	//3. Create the By Locator
	
	private final By firstName = By.id("input-firstname");
	private final By lastName = By.id("input-lastname");
	private final By email = By.id("input-email");
	private final By telephone = By.id("input-telephone");
	private final By password = By.id("input-password");
	private final By confirmpassword = By.id("input-confirm");
	
	private final By subscribeYes = By.xpath("(//label[@class='radio-inline'])[position()=1]/input[@type='radio']");
	private final By subscribeNo = By.xpath("(//label[@class='radio-inline'])[position()=2]/input[@type='radio']");
	
	private final By agreeCheckBox = By.name("agree");
	private final By continueButton = By.xpath("//input[@type = 'submit' and @value='Continue']");
	
	private final By successMessg = By.cssSelector("div#content h1");
	
	private final By logoutLink = By.linkText("Logout");
	private final By registerLink = By.linkText("Register");
			
	
	//4. Create the public method which will use the above by locators
	
	public boolean userRegister(String firstName, String lastName, String email, String telephone, String password, String subscribe ) {
		eleUtil.waitForElementVisible(this.firstName, AppConstants.DEFAULT_SHORT_WAIT).sendKeys(firstName);//this keyword is used because the parameter by locator firstname and the doSendKeys firstName used here have the same spelling. Just to differentiate, this keyword is used
		//eleUtil.doSendKeys(this.firstName, firstName, TimeUtil.DEFAULT_MEDIUM_TIME);
		eleUtil.doSendKeys(this.lastName,  lastName);
		eleUtil.doSendKeys(this.email, email);
		eleUtil.doSendKeys(this.telephone,  telephone);
		eleUtil.doSendKeys(this.password,  password);
		eleUtil.doSendKeys(this.confirmpassword,  password);
		
		if (subscribe.equalsIgnoreCase("yes")) {
			eleUtil.doClick(subscribeYes);
		}
		else {
			eleUtil.doClick(subscribeNo);
		}
		
		eleUtil.doClick(agreeCheckBox);
		eleUtil.doClick(continueButton);
		
		String successMesg = eleUtil.waitForElementVisible(successMessg, AppConstants.DEFAULT_MEDIUM_WAIT).getText();
		
		System.out.println(successMesg);
		
		if (successMesg.contains(AppConstants.USER_REGISTER_SUCCESS_MESSG)) {
			eleUtil.doClick(logoutLink);//When sending data in Data provider, to register the second user, the user has to logout and click on register link to create the second user
			eleUtil.doClick(registerLink);
			return true;
		} else {
			return false;
		}
		
	}
	
			
	

}
