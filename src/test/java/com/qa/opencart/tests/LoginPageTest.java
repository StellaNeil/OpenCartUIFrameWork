package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

//This annotation is for Allure Reporting
@Epic("EP-100: Design the Open Cart App Login Page")
@Feature("F-101: design open cart login feature")
@Story("US-50: develop login core features: title, url, user is able to login")//Reference of the user story

public class LoginPageTest extends BaseTest {
	
	
	//This annotation is for Allure Reporting
	@Description("login page title test...")
	@Owner("Stella Neil")
	@Severity(SeverityLevel.MINOR)
	
	
	//In order for all the below methods to be run successfully the TestNg should be on the login page. I do not want to be logged in already, else these tests will fail
		@Test//TestNg will execute this method and we don't need to write any main method. In Framework we dont write the main method and TestNg will take care of everything
		public void LoginPageTitleTest() {//The naming convention says this is my test method though it is not mandatory. This will be useful when generating reports if naming convention is right. This will be visible
	
	//getLoginPageTitle() method in LoginPage class is a non static method. how to call the a non-static method of any class from LoginPageTest? We have to carete the object of Login Page
	//We need not create it here because in the BaseTest it is already created	
		
		String actTitle = loginPage.getLoginPageTitle();	//Inherited the reference variable from BaseTest, but the reference variable has to be declared as protected in the parent class since this child class is in a different package from the LoginPage
		//Base Test is the parent of all test classes and only the child classes within the package or outside the package should be able to access that, but only child classes. So protected keyword is better than public
		//Test method is calling the Page class method
		//Because the output is a string store the result in a String variable
		//Now do the assertion to see if it is the right title or not, so use the keyword assert
		//Assert.assertEquals(actTitle,"Account Login");//Page class method will give me an output in the form of String and immediately I will assert
		
		//For adding Logs:
		ChainTestListener.log("login page title:" + actTitle);
		
		
		Assert.assertEquals(actTitle,AppConstants.LOGIN_PAGE_TITLE);
		}
	
		
	//This annotation is for Allure Reporting
		@Description("login page url test...")
		@Owner("Stella Neil")
		@Severity(SeverityLevel.NORMAL)
		
		@Test
		public void LoginPageURLTest() {//test method name
		String actURL = loginPage.getLoginPageURL();
		
		//For adding Logs:
		ChainTestListener.log("login page url:" + actURL);
		//Assert.assertTrue(actURL.contains("route=account/login"));
		Assert.assertTrue(actURL.contains(AppConstants.LOGIN_PAGE_FRACTION_URL));
		}
		
		//This annotation is for Allure Reporting
		@Description("forgot password link exist test...")
		@Owner("Stella Neil")
		@Severity(SeverityLevel.CRITICAL)
		
		@Test
		public void isForgotPwdLinkExistTest() {//test method name
			Assert.assertTrue(loginPage.isForgotPasswordLinkExist());	//call the page class method
		}
		
		
		//This annotation is for Allure Reporting
		@Description("login page header test...")
		@Owner("Stella Neil")
		@Severity(SeverityLevel.MINOR)
		
		@Test
		public void isLoginPageHeaderExistTest() {//test method name
			Assert.assertTrue(loginPage.isheaderExist());	//call the page class method
		}
		
		
		//This annotation is for Allure Reporting
		@Description("User is able to Login to app...")
		@Owner("Stella Neil")
		@Severity(SeverityLevel.BLOCKER)
		
		@Test
		public void loginTest() {
			//String actAccPageTitle = loginPage.doLogin("march2024@open.com", "Selenium@12345");//This will come from config file later
			//accPage = loginPage.doLogin("march2024@open.com", "Selenium@12345");//This need not be stored in the title because this method doLogin is giving the accoubts Page object now
			//We have to store it in AccountsPage reference variable only
			//So inherit from the BaseTest
			//Assert.assertEquals(actAccPageTitle,"My Account");
			accPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));//Use the object reference prop to get the username and password as paarmeters from the config.properties file
			//prop is created as a protected reference variable in the parentBaseTest class, so that it could be accessed/inherited by all the child classes when needed
			//This enabled to remove all the hardcoded value
			
			//How will I know that i have successfully logged in?
			//Check that logout link exists or not
			Assert.assertTrue(accPage.isLogoutLinkExist());
		}


}
