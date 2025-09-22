package com.qa.opencart.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.utils.CsvUtil;
import com.qa.opencart.utils.ExcelUtil;

public class ProductInfoTest extends BaseTest{

	//@BT(chrome+url) -> @BC(login) -> @test
	
	@BeforeClass
	
	
	public void ProdInfoSetup() {
	//perform the login	
	//	accPage = loginPage.doLogin("march2024@open.com", "Selenium@12345");
		
		accPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));//Use the object reference prop to get the username and password as paarmeters from the config.properties file
		//prop is created as a protected reference variable in the parentBaseTest class, so that it could be accessed/inherited by all the child classes when needed
		//This enabled to remove all the hardcoded value
		
	}
	
	@DataProvider
	//DataProvider will return two-dimensional object array
	//Object array can hold any kind of data type
	
	public Object[][] getProducts() {
		return new Object [][] {
			{"macbook", "MacBook Pro"},
			{"Samsung", "Samsung SyncMaster 941BW"},
			{"imac", "iMac"},
			{"canon", "Canon EOS 5D"}
		};
		
	}
	//Only ProductInfoTest and excelUtil/csvUtil are involved in getting data from Excelfile
	
	@DataProvider
	//This is to get the product data from the excel sheet OpenCartTestData
	//Getting data from Excel file was failing earlier for one product because in the excel I had given the data as IMac instead of iMac. But now after correcting it is working fine. So data is case sensitive.
	public Object[][] getProductTestData() {
		return ExcelUtil.getTestData("product");//This getTestData is the method in ExcelUtil file that is returning the data to Test file
	}
	
	//The @Test and @DataProvider name for Excel should match
	//Data provider is used to remove the hardcoded values and make it generic and also reduces writing a test cases for each row(multiple test cases)
		@Test(dataProvider = "getProductTestData")
		public void productHeaderTest(String searchKey, String productName) {
			searchResultsPage = accPage.doSearch(searchKey);
			productInfoPage = searchResultsPage.selectProduct(productName);
			String actHeader = productInfoPage.getProductHeader();
			Assert.assertEquals(actHeader, productName);
		}
		
		
	
	//Data provider is used to remove the hardcoded values and make it generic and also reduces writing a test cases for each row(multiple test cases)
//	@Test(dataProvider = "getProducts")
//	public void productHeaderTest(String searchKey, String productName) {
//		searchResultsPage = accPage.doSearch(searchKey);
//		productInfoPage = searchResultsPage.selectProduct(productName);
//		String actHeader = productInfoPage.getProductHeader();
//		Assert.assertEquals(actHeader, productName);
//	}
	
	@Test
	
//	public void productHeaderTest() {
		//doSearch() method is already available on the AccountsPage, so we can call that method using the Account Page object reference
		
//		searchResultsPage = accPage.doSearch("macbook");
		//so far two pages have been connected. First perform the login. Login method will give you teh account page. From account page perform the doSearch method
		//doSearch method gives the SearchResultsPage (next landing page) class object, so store it in SearchResultsPage reference variable
		//All the reference variables are in the BaseTest so that the child classes can access it. So create the SearchResultsPage reference variable also in the BaseTest
		
//		productInfoPage = searchResultsPage.selectProduct("MacBook Pro");//selectProduct method is available on the SearchResultsPage class
		//So this selectProduct method will take the product name, it will print it on the console, create the dynamic By locator,  click on the product and land on the new ProductInfoPage
		//When SelectProduct method is called it is returning the ProductInfoPage, so store it in the ProductInfoPage
		//All the reference variables are stored in the BaseTest, so create the protected ProductInfoPage reference variable in the BaseTest page
		//Now 4 pages are involved
		
		//Now what do you want to do in productInfo page?
		//In the productInfoPage we have written only one method to get the productHeader.
		//So call that particular method and get the product header
		
//		String actHeader = productInfoPage.getProductHeader();
		//getProduct method is giving me a String
		//Now Verify it. Test is not complete without the validation
//		Assert.assertEquals(actHeader, "MacBook Pro");
//		}
	
	//In order to get the below from the csv file and convert the string to an integer use Integer.parseinteger
	@DataProvider
	public Object[][] getProductImages() {
		return new Object [][] {
			{"macbook", "MacBook Pro", 4},
			{"Samsung", "Samsung SyncMaster 941BW", 1},
			{"canon", "Canon EOS 5D", 3}
		};
		
	}
	
	
	@Test(dataProvider = "getProductImages")
	public void productImagesCountTest(String searchKey, String productName, int imageCount) {
		searchResultsPage = accPage.doSearch(searchKey);
		productInfoPage = searchResultsPage.selectProduct(productName);
		int actImagesCount = productInfoPage.getProductImages();
		Assert.assertEquals(actImagesCount, imageCount);
	}
	
	
	
//	@Test
	
//	public void productImagesCountTest() {
		//doSearch() method is already available on the AccountsPage, so we can call taht method using the Account Page object reference
		
//		searchResultsPage = accPage.doSearch("samsung");
		//so far two pages have been connected. First perform the login. Login method will give you teh account page. From account page perform the doSearch method
		//doSearch method gives the SearchResultsPage (next landing page) class object, so store it in SearchResultsPage reference variable
		//All the reference variables are in the BaseTest so that the child classes can access it. So create the SearchResultsPage reference variable also in the BaseTest
		
//		productInfoPage = searchResultsPage.selectProduct("Samsung SyncMaster 941BW");//selectProduct method is available on the SearchResultsPage class
		//So this selectProduct method will take the product name, it will print it on the console, create the dynamic By locator,  click on the product and land on the new ProductInfoPage
		//When SelectProduct method is called it is returning the ProductInfoPage, so store it in the ProductInfoPage
		//All the reference variables are stored in the BaseTest, so create the protected ProductInfoPage reference variable in the BaseTest page
		//Now 4 pages are involved
		
		//Now what do you want to do in productInfo page?
		//In the productInfoPage we have written only one method to get the productHeader.
		//So call that particular method and get the product header
		
//		int actImagesCount = productInfoPage.getProductImages();
		//getProduct method is giving me a String
		//Now Verify it. Test is not complete without the validation
//		Assert.assertEquals(actImagesCount, 1);
		
		//Later we will provide the data from the data provider, so we don't need to write the hardcoded values
//		}
	
	
	
	@Test
	
	public void productInfoTest() {
		searchResultsPage = accPage.doSearch("macbook");
		productInfoPage = searchResultsPage.selectProduct("MacBook Pro");
		Map<String, String> productDataMap = productInfoPage.getProductData();
		
		SoftAssert softassert = new SoftAssert();//Create the object of the SoftAssert. SoftAssert is coming from TestNg
		
		softassert.assertEquals(productDataMap.get("productName"), "MacBook Pro");
		
		softassert.assertEquals(productDataMap.get("Brand"), "Apple");
		softassert.assertEquals(productDataMap.get("Availability"), "Out Of Stock");
		softassert.assertEquals(productDataMap.get("Reward Points"), "800");
		softassert.assertEquals(productDataMap.get("Product Code"), "Product 18");
		
		
		softassert.assertEquals(productDataMap.get("productprice"), "$2,000.00");
		softassert.assertEquals(productDataMap.get("extaxprice"), "$2,000.00");
		
		softassert.assertAll();//This is to tell me finally how many assertions got failed

		
	}
	
	//AAA pattern -- Arrange Act Assert
	//Only one hard assert in the test case
	//but we can have multiple soft assertions
	//Disadvantage of using multiple hard Asserts: If one hard assert fails, it will not go to the next assert. It will immediately terminate the program and the test will be failed
	//If multiple asserts are used, then in reports also it will show only 1 pass/fail and not in detail about the features tested
	//To use Soft Assert create the object of softAssert class
	//We can have multiple softAssertions in a test case

	//In the hard Assert, all asserts are static in nature
	//Property of softAssert is that even if one test fails it will not stop, it will continue
	//medium.com blogs
	
	
	
	
	
	
	
	
}
