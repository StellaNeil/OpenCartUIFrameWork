package com.qa.opencart.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.opencart.errors.AppError;
import com.qa.opencart.exceptions.FrameWorkException;

//This class is responsible for supplying the driver
//When you use this method create the object of this DriverFactory and call this method

//Do not make this WebDriver static then your WebDriver declaration will also be static and cannot be used for parallel execution. Avoid static whenever using the driver
public class DriverFactory {
	
	public WebDriver driver;
	public Properties prop;
	
	public static String highlightEle;
	
		
	/**
	 * This is for creating reports or screen shots by creating thread local so that I could use the driver to generate reprot or take screen shot in other classes without creating the object of the Webdriver
	 * So creating a public static variable here
	 * The ThreadLocal driver has two methods i) getter ii)setter
	 */
	
	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	
	//This is to create log4j logger
	
		public static final Logger log = LogManager.getLogger(DriverFactory.class);
		
		public OptionsManager optionsManager;// Create the reference for Options Manager and create the object of the OptionsManager. So optionsManager is the reference
	
	/**
	 * This method is to initialize the driver on the basis of browser...
	 * @param browserName
	 * @return it returns driver
	 */
	
	//In this initialize driver method, I need two things
	//1. One is browser
	//2. I want a URL also
	//move this method?I need these things from the prop. So instead of using String browser, can we remove this parameter? Because in the initialize driver we are passing the prop. So in which parameter we have to hold the value?
	
	//public WebDriver initDriver(String browserName) {//initialize the driver and supply the browser
	public WebDriver initDriver(Properties prop) {//get the browser from the property file. We are getting the prop object here
		
		String browserName = prop.getProperty("browser");
		//System.out.println("browser name is: " + browserName);Replacing the print statement with log4j
		log.info("browser name is: " + browserName);
		
	//Add Logs	- This does not get displayed in the logs because only the logs from the test will get displayed in the log report
		//ChainTestListener.log("Running Browser:" + browserName);
		
	highlightEle = prop.getProperty("highlight");//The value of highlightEle is set to true in the property file is a String
		
		optionsManager = new OptionsManager(prop);//initialize the OptionsManager by creating the object of the ReferenceManager to call the method of this class
		//This constructor is waiting for the prop. Whatever prop I am getting form the properties, will be given to this prop 
		//This will be given to the OptionsManager prop in OptionsManager class
		//So that all the methods in the OptionsmNagare class can use it
		//That is the reason for maintaining a constructor in OptionsManager class
		
		//The below is for running the test cases in the remote DockerGris
		//String remote = prop.getProperty("remote");//Store it in String variable and this will give me the true in double quotes. But I really need it in boolean , so convert to boolean with Boolean.parseBoolean
		boolean remoteExecution = Boolean.parseBoolean(prop.getProperty("remote"));//this will give the actual boolean true
		
		
		switch (browserName.trim().toLowerCase()) {
		case "chrome":
			
		//For remote execution with DockerGrid/SeleniumGrid
		if(remoteExecution) {
			//run test cases on remote - grid
			//create a method here
			init_remoteDriver("chrome");
		}
		else {	
		//Implementing the ThreadLocal driver for reports and screenshots instead of the WebDriver
		//	driver = new ChromeDriver();This is commented out because we have implemented the threadlocalDriver
			//The ChromeOption is for running the test in the headless mode/incognito mode
			tlDriver.set(new ChromeDriver(optionsManager.getChromeOptions()));//This getChromeOptions is returning the co from the OptionsManager class
		}
			break;
			
		case "firefox":
			//For remote execution with DockerGrid/SeleniumGrid
			if(remoteExecution) {
				//run test cases on remote - grid
				//create a method here
				init_remoteDriver("firefox");
			}
			else {
		//	driver = new FirefoxDriver();This is commented out because we have implemented the threadlocalDriver
			tlDriver.set(new FirefoxDriver(optionsManager.getFirefoxOptions()));//This getChromeOptions is returning the co from the OptionsManager class
			}
			break;
			
		case "edge":
			//For remote execution with DockerGrid/SeleniumGrid
			if(remoteExecution) {
				//run test cases on remote - grid
				//create a method here
				init_remoteDriver("edge");
			}
			else {
		//	driver = new EdgeDriver();This is commented out because we have implemented the threadlocalDriver
			tlDriver.set(new EdgeDriver(optionsManager.getEdgeOptions()));
			}
			break;
			
		case "safari":
		//Safari is not supported by Apple for Docker grid/remote execution
		//	driver = new SafariDriver();This is commented out because we have implemented the threadlocalDriver
			tlDriver.set(new SafariDriver());
			break;
					
		default:
		//	System.out.println("AppError.INVALID_BROWSER_MESSAGE" + " : " +  browserName);Replacing the print statement with log4j
			log.error("AppError.INVALID_BROWSER_MESSAGE" + " : " +  browserName);
			FrameWorkException fe = new FrameWorkException(AppError.INVALID_BROWSER_MESSAGE + " : " + browserName);
			log.error("Exception occurred while initializing driver: ", fe);
			throw new FrameWorkException("**************INVALID BROWSER***************");//this is a custom exception message. 
			//When a wrong browser is given, throw the custom exception and do not want to proceed further here
			
		
	}
		
		/**
		 * Change the below to gerDriver since now the static method can be called directly or we could use within the same class DriverFactory.getDriver also
		 * Within the same class I need not use the class name, but simply call the getDriver method, so I am calling it
		 */
	
//	driver.manage().deleteAllCookies();
	//driver.manage().window().fullscreen();//make it s maximize() instaed of fullscreen()
		getDriver().manage().deleteAllCookies();
//	driver.manage().window().maximize();
	//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");//This should come from properties file. But for now hardcoded
		getDriver().manage().window().maximize();
//	driver.get(prop.getProperty("url"));//get the url from the property file
		getDriver().get(prop.getProperty("url"));
		//return driver;
		return getDriver(); //Whenever you are calling me I will return the local copy of this particular driver
	}
	
	/**
	 * this is used to init the remote webDriver with selenium grid
	 * @param string
	 */
	
	//This is the new method created to run from renote grid
	private void init_remoteDriver(String browserName) {
		log.info("Running tests on the selenium grid --" + browserName);
		//instead of 3 try catch separately for each browser write one try catch
		try {
		switch (browserName) {
		
		
		case "chrome":
//			try {
				
			
			//tlDriver.set(new RemoteWebDriver(RemoteAddress, capabilities
			tlDriver.set(new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getChromeOptions()));//Need to give the particular address. The hub url is given in the config prioperties file.
			//import this particular URL class
			//use the object of new URL here and supply the prop.gerProperty and the Property name is huburl
			//The capabilities are coming from the optionsManager(to run headless/incognito mode/which browser or OS to run the test cases)
			//ChromeOptions will tell me what I wat to run whether headless or incognitive mode inside the container
//			}
//			catch (MalformedURLException e) {
//			e.printStackTrace();
//			}
			break;
			
		case "firefox":
//			try {
//				
			
			//tlDriver.set(new RemoteWebDriver(RemoteAddress, capabilities
			tlDriver.set(new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getFirefoxOptions()));//Need to give the particular address. The hub url is given in the config prioperties file.
			//import this particular URL class
			//use the object of new URL here and supply the prop.gerProperty and the Property name is huburl
			//The capabilities are coming from the optionsManager(to run headless/incognito mode/which browser or OS to run the test cases)
			//ChromeOptions will tell me what I wat to run whether headless or incognitive mode inside the container
//			}
//			catch (MalformedURLException e) {
//			e.printStackTrace();
//			}
			break;
			
		case "edge":
//			try {
				
			
			//tlDriver.set(new RemoteWebDriver(RemoteAddress, capabilities
			tlDriver.set(new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getEdgeOptions()));//Need to give the particular address. The hub url is given in the config prioperties file.
			//import this particular URL class
			//use the object of new URL here and supply the prop.gerProperty and the Property name is huburl
			//The capabilities are coming from the optionsManager(to run headless/incognito mode/which browser or OS to run the test cases)
			//ChromeOptions will tell me what I wat to run whether headless or incognitive mode inside the container
//			}
//			catch (MalformedURLException e) {
//			e.printStackTrace();
//			}
		
			break;

		default:
			log.error("Plz supply the right browser name for selenium grid...");
			FrameWorkException fe = new FrameWorkException(AppError.INVALID_BROWSER_MESSAGE + " : " + browserName);
			throw new FrameWorkException("**************INVALID BROWSER***************");
		//	break;break and throw cannot be together
		}
	}
		catch (MalformedURLException e) {
			e.printStackTrace();
			}
		
	}

	/**
	 * this is used to get the local copy of the driver anytime
	 */
	
	public static WebDriver getDriver() {
		return tlDriver.get(); //This is the getter method and get method says we will give you the webDriver. Why WebDriver();? Because the ThreadLocal driver is initialized or provided the generics with the WebDriver only
	//and we are giving you the object of ChromeDriver
		//Return the WebDriver
	}
	
	/**
	 * This method is initializing the prop with properties file
	 * @return
	 */
	
	//Call this method from BaseTest
	
	//This methods only 3 purpose is that :
	//1. Create the object of properties
	//2. Create the object of the input file stream
	//3. Make the connection with the properties file and load the property
	
	public Properties initProp()  {//Load all the properties from the properties file
		//Properties is a class coming from Java properties. Import the Properties (above). Properties is a class name
		//Create a properties class reference variable
		prop = new Properties();//Properties is a class name. This is coming from Java package from JDK. It is an existing Java class
		try {
		FileInputStream ip = new FileInputStream(".\\src\\test\\resources\\config\\config.properties");// Create the object of the file input stream class. File input stream makes the connection with the config.properties
		prop.load(ip);//all the key and value formats will be loaded in the prop object. Object name is prop. And by loading any kind of exception is coming , so we can add one more catch clause
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException e) {//can we have two catch block with single try? Yes.
			e.printStackTrace();
		}
		return prop;
	}
	
	/**
	 * takescreenshot
	 */

	public static File getScreenshotFile() {
		File srcFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);// temp dir
		return srcFile;
	}

	public static byte[] getScreenshotByte() {
		return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);// temp dir

	}

	public static String getScreenshotBase64() {
		return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BASE64);// temp dir

	}
}
