package com.qa.opencart.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
//import com.qa.opencart.pages.AccountsPage;
import com.qa.opencart.constants.AppConstants;

public class AccountsPageTest extends BaseTest{
	
	//In order to write the test cases for the AccountsPageTest the user has to be logged in to the application

	//Create a pre-condition only for Accounts related page
	
	//Create a before class annotation
	
	
	//BT -→ BC
	//So in TestNg, first BT(from BaseTest) and then BC (fromAccountsPageTest class) will be running
	
	@BeforeClass
	public void accPageSetup() {
		//accPage = loginPage.doLogin("march2024@open.com", "Selenium@12345");//Without the login page you cannot check the logoutlink
		//This method will enter the user name and password and click the login button
		//This .doLogin method is giving me AccountsPage page class object now, so store it in Accounts page refernce variable
		//This accPage reference is coming from the BaseTest
		
		accPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));//Use the object reference prop to get the username and password as paarmeters from the config.properties file
		//prop is created as a protected reference variable in the parentBaseTest class, so that it could be accessed/inherited by all the child classes when needed
		//This enabled to remove all the hardcoded value
		
		//accPage = new AccountsPage(driver);//make the driver in the baseTest as protecetd to access the driver in the AccountsPageTest
		//This is the pre-condition only for AccountsPage
		//this means whenever Accountspagetest is run the BeforeClass which annotation will be running first according to TestNg?
		//First it will go to the BaseTest will be run first and @BeforeTest annotation will be run first not @BeforeClass
		//The .doLogin method in the loginPage is creating the reference object of the AccountsPage class. So we are removing this line
		
	}
	
	@Test
	public void islogoutLinkExistTest() {//To access the logoutLinkExist method from AccountsPage, use the accPage refrence access 
		Assert.assertTrue(accPage.isLogoutLinkExist());
	}
	
	@Test
	public void accPageHeadersTest() {
		List<String> actHeadersList = accPage.getAccPageHeaders(); //This method will return List<String> to give complete list of headers, so store it in List<String>
		//Assert.assertEquals(actHeadersList.size(), 4);
		Assert.assertEquals(actHeadersList.size(), AppConstants.ACC_PAGE_HEADERS_COUNT);
		Assert.assertEquals(actHeadersList, AppConstants.expectedAccPageHeadersList);
	
	}
}


