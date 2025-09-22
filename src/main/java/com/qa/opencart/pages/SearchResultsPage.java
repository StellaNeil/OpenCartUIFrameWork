package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class SearchResultsPage {
	
	private WebDriver driver;
	
	private ElementUtil eleUtil;
	
	//1. Create the constructor of the page
	public SearchResultsPage(WebDriver driver) {//Whenever we have to craete the object of this SearchResults page, this constructor will be called and that time we have to supply the driver
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
		//Constructor name will be the same as class name
	}
	
	//2. Create the by locators
	
	private final By searchResults = By.cssSelector("div.product-thumb");
	private final By resultsHeader = By.cssSelector("div#content h1");
	
	//3. Create the methods to validate the SearchResultCount and the SearchResultHeader
	
	public int getSearchResultsCount() {
		int resultCount = eleUtil.waitForElementsPresence(searchResults, AppConstants.DEFAULT_MEDIUM_WAIT).size();//getElements method does not have any wait so use .waitforElementsPresence method
	//The return type of this method .waitForElementsPresence gives me a List<WebElement>. So can i apply directly .size() here?
	//.size() gives me an integer, so store it in integer
		System.out.println("result count ---->" + resultCount );
		return resultCount;
	}
	
	public String getResultsHeaderValue() {
		String header = eleUtil.doElementGetText(resultsHeader);//The return type of .doElementGetText() is String, so store the result in String
		System.out.println("results header ---->" + resultsHeader);
		return header;
		
		//Every page class method will return, so that on the basis of that return we can assert in the test page 
	}
	
	public ProductInfoPage selectProduct(String productName) {//The method name should define the behavior of the application
	//I will give you the product name when I call this method selectProduct, please click on that
	
	System.out.println("product name ---> " + productName);//print the name of the product and then I want to click on it
	eleUtil.doClick(By.linkText(productName));

	//	By product = By.linkText(productName);// I will give you the productName. Use this productName to find the By locator and teh same product you use it here to click on it
	//The return type of .linkText is string linkText
	//The By locator created in line 48 is a dynamic By locator. These locators will change based on the value that we are passing
	//Cannot create a Dynamic By locator above in the locator section. How will you supply the productName there?
	//This is not written in the method or constructor or anywhere, how will you supply the productName if written above?
	//When we declare the By locators at the class level, these locators are fixed locators. These will never change
	//In the WebTable, we were supplying the player name on the fly.On the basis of that it was craeting the locator and clicking on the checkbox
	//Same thing here, I will provide you the productName, you craete your By locator by using xpath or linkText and use that Bylocator to get the product
//	eleUtil.doClick(product);
	
	//On line # 48, we are clicking on a product and landing on a new page
	//So return the object class with the driver
	return new ProductInfoPage(driver);//This ProductInfoPage should be the same as the class name of that page
		
	}


}
