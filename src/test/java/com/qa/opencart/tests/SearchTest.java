package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class SearchTest extends BaseTest{//BaseTest is the global pre-condition for us and calls the BeforeTest annotation and then the setUp

//In order to perform the SearchTest also we need to login. So where can I call the login method?
	
//In the BaseTest we have the login object reference ready. Use that and call the doLogin method and supply your username and password in the BaseTest class
	
	
	//@BT(chrome+url) -> @BC(login) -> @test
	
	@BeforeClass
	
	//Can I inherit the login page reference from the parent class Base Test?
	
	public void searchSetUp() {
	//	accPage = loginPage.doLogin("march2024@open.com", "Selenium@12345");//just call the dologin method and not create the method again and again
		//doLogin method returns the next landing page class object which is accountsPage object
		//So this method is giving me the Accounts Page object. So store it in the AccPage reference variable
		//accPage reference variable is coming from the BaseTest. The refernce variables are maintained in BaseTest so that any child class whenever required can access it
		//They can inherit from the parent
		//Before Test is launching the chrome browser and getting the URL. Before Class is doing the login
		//We have now logged in . So start the test cases
		
		accPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));//Use the object reference prop to get the username and password as paarmeters from the config.properties file
		//prop is created as a protected reference variable in the parentBaseTest class, so that it could be accessed/inherited by all the child classes when needed
		//This enabled to remove all the hardcoded value
	
	}
	
	
	@Test
	
	//After login what you want to do? I want to perform the search
	
	public void searchTest() {
	//doSearch() method is already available on the AccountsPage, so we can call taht method using the Account Page object reference
	
	searchResultsPage = accPage.doSearch("macbook");
	//so far two pages have been connected. First perform the login. Login method will give you teh account page. From account page perform the doSearch method
	//doSearch method gives the SearchResultsPage (next landing page) class object, so store it in SearchResultsPage reference variable
	//All the reference variables are in the BaseTest so that the child classes can access it. So create the SearchResultsPage reference variable also in the BaseTest
	
	productInfoPage = searchResultsPage.selectProduct("MacBook Pro");//selectProduct method is available on the SearchResultsPage class
	//So this selectProduct method will take the product name, it will print it on the console, create the dynamic By locator,  click on the product and land on the new ProductInfoPage
	//When SelectProduct method is called it is returning the ProductInfoPage, so store it in the ProductInfoPage
	//All the reference variables are stored in the BaseTest, so create the protected ProductInfoPage reference variable in the BaseTest page
	//Now 4 pages are involved
	
	//Now what do you want to do in productInfo page?
	//In the productInfoPage we have written only one method to get the productHeader.
	//So call that particular method and get the product haeder
	
	String actHeader = productInfoPage.getProductHeader();
	//getProduct method is giving me a String
	//Now Verify it. Test is not complete without the validation
	Assert.assertEquals(actHeader, "MacBook Pro");
	}
	
	//In order to perform the search test 4 pages are involved
	
}
