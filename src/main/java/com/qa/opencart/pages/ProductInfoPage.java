package com.qa.opencart.pages;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class ProductInfoPage {
	
	private WebDriver driver;
	
	private ElementUtil eleUtil;
	
	private Map<String, String> productMap;//Creating a private hashmap with key and value with name productMap. This is just a reference created and is pointing to null. Product erference available, so craete the object of the productMap
	//Map is the parent interface of HashMap, so using typical top casting
	
	
	//1. Create the constructor of the page
	public ProductInfoPage(WebDriver driver) {//Whenever we have to craete the object of this SearchResults page, this constructor will be called and that time we have to supply the driver
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
		//Constructor name will be the same as class name
	}
	//2. create the private By locator
	private final By header = By.tagName("h1");
	private final By productImages = By.cssSelector("ul.thumbnails img");
	private final By productMetaData = By.xpath("(//div[@id='content']//ul[@class = 'list-unstyled'])[1]/li");
	private final By productPriceData = By.xpath("(//div[@id='content']//ul[@class = 'list-unstyled'])[2]/li");
	
	
	//3. Create the public methods
	//Validate that the Productheader actual and expected are equal on teh ProductInfo Page
	public String getProductHeader() {
		String headerVal = eleUtil.waitForElementVisible(header, AppConstants.DEFAULT_MEDIUM_WAIT).getText(); //.waitForElementVisible is returning the Webelement
	//so I can apply the .getText directly here
	//String header and By header are having the same name, so the.wait method was throwing error. So changed the names as headerVal 
		System.out.println("product header is --->" + headerVal);
	return headerVal;//return header so that TestNg can assert the value
	}
	
	//Validate that the expected numer of images and the actual number of images dispalyed are equal on the ProductIno page
	public int getProductImages() {
		int imagesCount = eleUtil.waitForElementsVisible(productImages, AppConstants.DEFAULT_MEDIUM_WAIT).size();
	//.waitforelementsVisible method will give me List<WebElement>, so apply the .size() method directly
	System.out.println("Total number of image: " + imagesCount);
	return imagesCount;//Return imagesCount so that testNg could assert that
	//instead of void make it as int
	}
	
	
	//To get the entire product data 
	
	public Map<String, String> getProductData() {
		
	//	productMap = new HashMap<String, String>();//Created the object of the productMap. When created the HashMap is totally empty[].Map is the parent interface of HashMap, so using typical top casting
		//HashMap has no order - random order
		//productMap = new LinkedHashMap<String, String>();// This will maintain the order. In whatever order we are adding the same order it will give the result. Based on the insertion order
		productMap = new TreeMap<String, String>(); //This is for the sorted order output
		
		
		
		productMap.put("productName",  getProductHeader());//This gives the header MacBook Pro and will be attached with the "productName" key
		productMap.put("productimages", String.valueOf(getProductImages()));//getProductimages is giving an integer because it is  count.HashMap that we have created is a <String, String>. Can convert to a string or maintain as an Object in the HashMap
		//But we have only two types of data - String or integer, so don't want to maintain as an object. To convert String to an integer use String.valueOf() method
	
		getProductMetaData();//m1 is calling m2 method
		getProductPriceData(); //m2 is calling m3 method
		
		System.out.println("============Product Data================: \n" + productMap);
		
		return productMap;
	
	} 
	
//	Brand: Apple
//	Product Code: Product 18
//	Reward Points: 800
//	Availability: Out Of Stock
	
	//Make the below two methods private so that it is not exposed to the user or accessed by the user. these two private methods are getting called inside the above public method which is typical encapsulation
	
	private void getProductMetaData() {
		List<WebElement> metaList = eleUtil.waitForElementsVisible(productMetaData, AppConstants.DEFAULT_SHORT_WAIT);//instead of using driver.findElements method, teh elementUtil method is used here
		System.out.println("total meta data: "+ metaList.size());
		
		
		
		for(WebElement e : metaList) {
			String metaData = e.getText();
			String meta[] = metaData.split(":");//split method returns the String array. The first element will be split as Brand as 0 and Apple as 1 on the basis of the :
			String metaKey = meta[0].trim();//We have separated as Key and Value. Brand is Key. 0 is the index of Brand
			String metaValue = meta[1].trim();//We have separated as Key and Value. Trim is to Trim the space before Apple.Apple is Value. 1 is the index of Apple
			//Store this key and value in hashmap
			productMap.put(metaKey, metaValue); //Store the value in the HashMap...just like we create an empty Array list and keep filling it with for loop. Once the loop completes productMap has all the 4 values
		}
		
		
	}
	
	//Do the same for Pricing also
	
//	$2,000.00
//	Ex Tax: $2,000.00
	
	private void getProductPriceData() {//There are only 2 data that we are getting for PriceData
		List<WebElement> priceList = eleUtil.waitForElementsVisible(productPriceData, AppConstants.DEFAULT_SHORT_WAIT);//instead of using driver.findElements method, teh elementUtil method is used here
		System.out.println("total price data: "+ priceList.size());//2
	
		//productMap = new HashMap<String, String>();//Need not initialize the product map since it is already initializes.
		//Not using the for loop to iterate since there are only 2 values, but directly applying the index to get the text
		String priceValue = priceList.get(0).getText();//This is for the first data $2,000.00 and store it in a String. WebElement is converted to a String by getting the index value
		String exTaxValue = priceList.get(1).getText().split(":")[1].trim();//getText gives the whole Ex Tax: $2,000.00, so split it on the basis of colon. split method returns the String array. Ex Tax will be 0 and $2,000.00 will be 1. Get teh first value as [1] and trim the space before it.
		
		productMap.put("productprice", priceValue);// This does not have a key and value separately specifically the first data $2000, so we can provide "productprice" as key
		productMap.put("extaxprice", exTaxValue);
	
}

}
