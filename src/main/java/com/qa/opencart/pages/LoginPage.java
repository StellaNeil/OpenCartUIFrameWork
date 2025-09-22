package com.qa.opencart.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.utils.ElementUtil;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;


public class LoginPage {
	
	private WebDriver driver;//Every page will have its own private WebDriver also
	private ElementUtil eleUtil;
	
	
	//1. private by locators: page objects
	
	private final By emailId = By.id("input-email");
	private final By password = By.id("input-password");
	private final By loginBtn = By.xpath("//input[(@value='Login')]");
	private final By forgotPwdLink = By.linkText("Forgotten Password");
	private final By header = By.tagName("h2");
	private final By registerLink = By.linkText("Register");
	
	//This is to create log4j logger
	
	public static final Logger log = LogManager.getLogger(LoginPage.class);//Each class needs to have its own private logger
	
	//2. public constructor - In this public constructor, we just supply the driver
	//If someone is creating an object of this page class they cannot access these private locators/variables outside of this class
	
	public LoginPage(WebDriver driver) { //constructor name will be the same as the class name. We have to create the object of this particular class , this constructor will be called. And then we have to supply the driver value
	this.driver = driver;// We have to supply the driver value to the page private WebDriver since that is null initially , so we use the word this
	//This page is not responsible for initializing the driver like driver = new ChromeDriver();like if you are going to use Chrome driver/firefox driver.This page is responsible only for page related work
	eleUtil = new ElementUtil(driver);
	
	}
	
	
	
	//3. public page methods/actions - create the features of the page
	//Functionality of the page method is that perform something on the page or get something from the page and return 
	//Should not validate it is correct or not. That is TestNg responsibility to Test responsibility
	//This is not test case, but just a page behavior/functionality
	//Title/URL is correct or not will be decided by the testNg or test later
	
	//This Step level annotation is for Allure Reporting
		@Step("getting the login page title...")
	public String getLoginPageTitle() {	
		//String title = eleUtil.waitForTitleIs("Account Login", 5);
		String title = eleUtil.waitForTitleIs(AppConstants.LOGIN_PAGE_TITLE, AppConstants.DEFAULT_SHORT_WAIT);
		//String title = driver.getTitle();
		//System.out.println("login page title: "+ title);Replacing the print statement with log4j
		log.info("login page title: "+ title);
		return title;
	}
	
		//This Step level annotation is for Allure Reporting
		@Step("getting the login page url...")
	public String getLoginPageURL() {
		
		//String url = eleUtil.waitForURLContains("route=account/login", 5);
		String url = eleUtil.waitForURLContains(AppConstants.ACC_PAGE_FRACTION_URL, AppConstants.DEFAULT_SHORT_WAIT);
		//String url = driver.getCurrentUrl();
		//System.out.println("login page Url: "+ url);Replacing the print statement with log4j
		log.info("login page Url: "+ url);
		return url;
	}
		
		
	//In java, in a  public method a private By locator/variable of the class is used. This concept is encapsulation
	//Page class is the classic example of the encapsulation. All the locators are private so that no one can access it outside of this particular class. Final keyword is so that no one can change the value
	//Methods are public because those have to be exposed to the other classes, so that they could use these methods and we will return something
	
		
	//This Step level annotation is for Allure Reporting
	@Step("forgot password link exist...")
	public boolean isForgotPasswordLinkExist() {
		//return driver.findElement(forgotPwdLink).isDisplayed();
		return eleUtil.isElementDisplayed(forgotPwdLink);
	}
	
	
	//This Step level annotation is for Allure Reporting
	@Step("page header exist...")
	
	public boolean isheaderExist() {
		//return driver.findElement(header).isDisplayed();
		return eleUtil.isElementDisplayed(header);
	}
		
	//These driver.findElement will be gone once ElementUtil gets added
	
	//This Step level annotation is for Allure Reporting
	@Step("login with username {0} and password: {1}")
	public AccountsPage doLogin(String appUsername, String appPassword) {
		//System.out.println("Application credentials: "+ appUsername + " :" + appPassword);Replacing the print statement with log4j
		log.info("Application credentials: "+ appUsername + " :" + appPassword);
		//eleUtil.waitForElementVisible(emailId, 10).sendKeys(appUsername);
		eleUtil.waitForElementVisible(emailId, AppConstants.DEFAULT_MEDIUM_WAIT).sendKeys(appUsername);;
		eleUtil.doSendKeys(password, appPassword);
		eleUtil.doClick(loginBtn);
		
//		driver.findElement(emailId).sendKeys(appUsername);
//		driver.findElement(password).sendKeys(appPassword);
//		driver.findElement(loginBtn).click();
		//return driver.getTitle();
		return new AccountsPage(driver);//If we are clicking on the login button (element) and we are landing on the new page like Accountspage then we should return the object of that page according to page object model
		//return the next landing page object
		//the constructor is waiting for the driver, so supply the driver also
	}
	
	//This Step level annotation is for Allure Reporting
		@Step("navigating to the registration page...")
	public RegisterPage navigateToRegisterPage() {
			log.info("trying tonavigate to register page...");
		eleUtil.waitForElementVisible(registerLink, AppConstants.DEFAULT_SHORT_WAIT).click();
		return new RegisterPage(driver);
		
	}

}

	

