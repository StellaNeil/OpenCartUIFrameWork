package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.utils.CsvUtil;
import com.qa.opencart.utils.ExcelUtil;
import com.qa.opencart.utils.StringUtils;

public class RegisterPageTest extends BaseTest{
	
	//BT (chrome+login url) ---> BC(move to register page) ---> @Test
	
	@BeforeClass
	//Pre-Condition
	public void goToRegisterPage() {
		registerPage = loginPage.navigateToRegisterPage();//Call the navigateToRegisterPage method in the loginPage to navigate to the RegisterPage
		//Object will be created inside the navigateToRegisterPage method. navigateToRegisterPage method will give the object. Immediately the TestPage will attach the object to the Object Reference
		//Object Reference is coming from BaseTest
		//Only one page (login page) is involved in the page chain for now
		
	}
	//In this data provider the data is maintained within the code
	@DataProvider
	public Object[][] getRegData() {
	
		return new Object[][] {//This data provider will return 2D Object Array
			{"stella", "seleniumautomation", "1234567890", "stella@123", "yes"},
			{"neil", "stella", "1234567899", "neil@123",  "no"},
			{"stella", "neil", "1234567888", "seleniumautomation@123", "yes"},
		};
	}
	
	//Only RegisterPageTest and ExcelUtil/CSVUtil are involved in getting the datafrom excel/csv file
	
	//While running give either the excel or the csv. change the DataProvider name in the @Test accordingly to pick the right file. The name of the method in @Test should match with the name in the @DataProvider	
	@DataProvider
	//This DataProvider gets data from Excelsheet
	//This is to get data from Excelsheet
	public Object[][] getRegSheetData() {
		return ExcelUtil.getTestData("register");//In TestNg the return type will be 2D Object array
	}
	
//	@DataProvider
//	This DataProvider is to take the data from the csv file
//	public Object[][] getRegCSVData() {
//		return CsvUtil.csvData("register");//csv name is register. return the CsvUtil. This method is returning the 2D Object array. This csvData is the method in csvUtil file that is returning the data to Test file
//	}
	
	
	
	//@Test(dataProvider = "getRegData")//add the data provider name here. This was used for the DataProvider with data within the code
	@Test(dataProvider = "getRegSheetData")//This DataProvider is used to get data from Excelsheet
//	@Test(dataProvider = "getRegCSVData")//Change the provider name when running with Excel/CSV to pick the right file. this is to run with CSV file. The name of the method in @Test should match with the name in the @DataProvider
	//public void registerTest() {//Two pages are involved here. One is the Login Page and the other is the Registration Page
		
	public void registerTest(String firstName, String lastName, String telephone, String password, String subscribe) {//we need to have 5 holding parameter for the 5 columns. The order of the column names should be the same as given in the excel sheet
	//Assert.assertTrue(registerPage.userRegister("Stella", "Automation", "stellaauto@mail.com", "1234567890", "stella@123", "yes"));//Since this is hard coded the same email id if given would not work
		//Assert.assertTrue(registerPage.userRegister("Stella", "Automation", StringUtils.getRandomEmail(), "1234567890", "stella@123", "yes"));
		//In excel sheet also maintain the same order as given here. Do not change teh data order
		Assert.assertTrue(registerPage.userRegister(firstName, lastName, StringUtils.getRandomEmail(), telephone, password, subscribe));
	
	}

}
