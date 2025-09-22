package com.qa.opencart.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class AccountsPage {
	//In the AccountsPage, the driver does not have any use since ElementUtil is taking care of everything
	//In future we may need it, so lets leave it there
	private WebDriver driver;//Every page will have its own private WebDriver also. This was initially before the ElementUtil was added
	
	private ElementUtil eleUtil;
	
	//1. Create the constructor of the page
	public AccountsPage(WebDriver driver) {//Whenever we have to craete the object of this accounts page, this constructor will be called and that time we have to supply the driver
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
	}
	
	//2. Create the by locators
	
	private final By headers = By.cssSelector("div#content h2");
	private final By logoutLink = By.linkText("Logout");
	private final By search = By.name("search");
	private final By searchIcon = By.cssSelector("div#search button");
	
	public List<String> getAccPageHeaders() {
		//List<WebElement> headersList = eleUtil.waitForElementsPresence(headers, 5);
		List<WebElement> headersList = eleUtil.waitForElementsPresence(headers, AppConstants.DEFAULT_SHORT_WAIT);
		
	//	List<WebElement> headersList = driver.findElements(headers);//findElements is returning List of WebElements so store it in List<WebElement>
		System.out.println("total number of headers: " + headersList.size());
		List<String> headersValList = new ArrayList<String>();//return all 4 headers in a particular list, so maintain an array list
		for(WebElement e : headersList) {
			String text = e.getText();
			headersValList.add(text);
		
		}
		
	return headersValList;
	}
	
	public boolean isLogoutLinkExist() {//Check if logout link is available or not
	//return driver.findElement(logoutLink).isDisplayed();	
		//WebElement logoutEle =  eleUtil.waitForElementVisible(logoutLink, 10);
		WebElement logoutEle =  eleUtil.waitForElementVisible(logoutLink, AppConstants.DEFAULT_MEDIUM_WAIT);
		return eleUtil.isElementDisplayed(logoutEle);//We are getting here Boolean and we are taking only By locator, but we are getting webElement logoutEle
		//So create one more method in the EleUtil and overlaod the method with Webelement as return type
	}
	
	public SearchResultsPage doSearch(String searchKey) {//In the void, whatever you are exactly returning, you have to write there
		System.out.println("search key ---> " + searchKey);
		//eleUtil.waitForElementVisible(search, 10).sendKeys(searchKey);
		WebElement searchEle = eleUtil.waitForElementVisible(search, AppConstants.DEFAULT_MEDIUM_WAIT);
		//driver.findElement(search).sendKeys(searchKey);//SearchKey is a method parameter
		searchEle.clear();//first store the WebElement, clear the WebeElement and then enter the valueclear the 
		searchEle.sendKeys(searchKey);
		eleUtil.doClick(searchIcon);
	//	driver.findElement(searchIcon).click();//Do a search with searchKey and do a dot click and get the product information
		//This search would again give a new page. We have to create a separate page for that
		return new SearchResultsPage(driver);
	}
	
	
	
}
