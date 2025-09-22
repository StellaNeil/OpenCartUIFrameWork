package com.qa.opencart.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.AccountsPage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.ProductInfoPage;
import com.qa.opencart.pages.RegisterPage;
import com.qa.opencart.pages.SearchResultsPage;

import io.qameta.allure.Description;



//@Listeners(ChainTestListener.class)
//@Listeners({ChainTestListener.class, TestAllureListener.class })//Two listeners are activated

	public class BaseTest {
	
	protected WebDriver driver;
	protected Properties prop;
	DriverFactory df;//create the reference of the driverFactory at the class level and import it
	protected LoginPage loginPage;//In the base page to create the object of the LoginPage class, the reference of the Login page is created at the class level
	//protected keyword is added so that this reference variable can be accessed by a class/subclass method from a different package(outside of the package also)
	protected AccountsPage accPage;
	//create the reference of the Accounts page and import the AccountsPage
	//This accPage could be inherited in the AccountspageTest through inheritance because AccountsPagetest is extending the BaseTest
	//accPage and loginPage also could be accessed from the Test page
	protected SearchResultsPage searchResultsPage;
	protected ProductInfoPage productInfoPage;
	protected RegisterPage registerPage;
	
	
	//This Step level annotation is for Allure Reporting
	@Description("launch the browser: {0} and url ")//We do not need to write any severity here since this is not a test but a pre-condition
		
	@Parameters({"browser"})//This is the important annotation where it is reading the browser name from the xml file. This is for cross browser testing in parallel mode
	@BeforeTest
	
	public void setUp(@Optional("chrome") String browserName) {//String browserName is supplied for cross browser testing in parallel mode
		df = new DriverFactory();//create the object of the DriverFactory with the reference variable
		prop = df.initProp();// method is not static so we have to create the object of DriverFactory and then call this method. This will initialize the properties and will return the prop with the properties file
		//Maintain one more protected property reference - prop reference
		
		//This if condition is for cross browser testing in parallel mode
		
		if (browserName!= null) {
			prop.setProperty("browser", browserName);
		}
		
		//driver = df.initDriver("chrome");//The return type is a WebDriver, so storing it in the driver variable since the driver is already declared at the class level
		driver = df.initDriver(prop);//call by reference. This is parmeterized to handle the many parameters later like browser/url/headless mode/incoginto mode-all that is coming from the properties file
		loginPage = new LoginPage(driver);//Then with the reference variable, create the object of the LoginPage and pass the driver
		//LoginPage says so give me the driver, so supply the same driver from the initDriver to LoginPage driver
		//The session Id of this driver 123 will be given to LoginPage
		//LoginPage.doLogin(appUsername, appPassword);//writing this here will not make sense, because the loginPage method does not want a prelogin page. It also comes to the Base page and launched the chromebrowser and logins in with username and password 
		

		
	}
	
	//This is to attach screenshot after test
	
	@AfterMethod // will be running after each @test method
	public void attachScreenshot(ITestResult result) {
		
		if (!result.isSuccess()) {// only for failure test cases -- true
			ChainTestListener.embed(DriverFactory.getScreenshotFile(), "image/png");
		}
//		else {
//		ChainTestListener.embed(DriverFactory.getScreenshotFile(), "image/png");//Do not run for passed test case if not necessary. Comment this out when you need only failed test case screen shots run only the if condition. 
//		}

	}
	
	
	//This Step level annotation is for Allure Reporting
		@Description("closing the browser...")
	
	@AfterTest
	//After all test cases are done this method will be called
	public void tearDown() throws InterruptedException {
		
		Thread.sleep(2000);
			
		driver.quit();//driver has to be declared at the class level so that it could be used here as well
			
		}
	

}
