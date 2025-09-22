package com.qa.opencart.utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;

//In utility we will not use static

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.opencart.exceptions.ElementException;
import com.qa.opencart.factory.DriverFactory;

import io.qameta.allure.Step;

public class ElementUtil {

	private WebDriver driver;
	private Actions act;// maintain its own action reference here. Initially act is null and then we
						// have created act = new Actions(driver); and passed on the same driver
	// So whenever we are creating the ElementUtil same driver will be given to the
	// actions also
	private JavaScriptUtil jsUtil;//Create a private JavaScriptUtil for flashing the element. Create the object of JavaScriptUtil to call the flash method
	
	//This is to create log4j logger
		public static final Logger log = LogManager.getLogger(ElementUtil.class);
		
	public ElementUtil(WebDriver driver) {
		this.driver = driver;
		act = new Actions(driver);// Do not want to write the Action class multiple times . So create the object
									// of the action class in the constructor of the element util and pass the
									// driver to the action class object. So whenever we are creating the object of
									// element util, same driver will be given to the action also. The same session
									// id will be given to action also.
		jsUtil = new JavaScriptUtil(driver);//Create the object of the JavaScriptUtil and pass the driver in order to call the method of the JavaScriptUtil(flash method from JavaSriptUtil)
	//The same driver you give it to your own driver. jsUtil reference above is not null now. It is pointing to the object new JavaScript(driver);
	}
	// findElement
	// ===========

	// This method is from LocatorConcept

	public void doClick(By locator) {
		getElement(locator).click();// getElement gives the WebElement. The moment I get the webElement I perform
									// the Click action.//doClick and getElement both are static, both are in CMA
									// they can talk to each other
	}

	// This method is not needed anymore since the CharSequence...value will take
	// acre of the single String value also

	// This method is from LocatorConcept

	public void doSendKeys(By locator, String value) {// generic method for doSendKeys to send one String Value
		
		log.info("entering the value : " + value + " info locator: "+ locator);
		// who will create the WebElement to perform the action sendKeys? Which method
		// is helping to create the WebElement? getElement
		// getElement says you have to give me the By locator.
		// So I add the By locator to the doSendKeys method
		// The same locator I give to the getElement method
		// getElement gives the WebElement.class The moment I get the webElement I
		// perform the sendKeys action
		// I do not want to hard code the sendKeys value. I will supply the value in the
		// second parameter. Whatever value you are giving supply it here
		if (value == null) {
			log.error("value : "+ value +" is null...");
			throw new ElementException("===value cannot be null ====");
			
		}

		getElement(locator).sendKeys(value);// internally calls the WebElement

	}

	// Change the name of this method as multiple SendKeys
	public void doMultipleSendKeys(By locator, CharSequence... value) {// To pass multiple comma separated String values
																		// we go with CharSequence. 3 dot means multiple
																		// values can be supplied here
		log.info("clicking on element using  : " +  locator);
		getElement(locator).sendKeys(value);// internally calls the WebElement
	}

	// This method is from LocatorConcept
	//You give me the By locator, I will give you the text
	//This method is calling getElement method internally

	public String doElementGetText(By locator) {
		return getElement(locator).getText();

	}

	// utility to check if WebElement is present or not and handle the exception in
	// case the element is not present
	
	//This Step level annotation is for Allure Reporting
			@Step("checking the element : {0} is displayed on the page...")
	public boolean isElementDisplayed(By locator) {

		try {

			return getElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on the page: " + locator);
			return false;
		}
	}
	
	public boolean isElementDisplayed(WebElement element) {

		try {

			return element.isDisplayed();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on the page: " + element);
			return false;
		}
	}

	public boolean isElementEnabled(By locator) {
		try {
			return getElement(locator).isEnabled();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on the page: " + locator);
			return false;
		}
	}

	// To get the placeholder in the email ID field or any field on the UI

	public String getElementDOMAttributeValue(By locator, String attrName) {// I will give you the By locator and the
																			// attribute name also
		return getElement(locator).getDomAttribute(attrName);// I will give you the By locator, you create the Web
																// Element and Call the getDOMAttribute method
																// internally to get the attribute name
	}

	// To get the value of the text or email entered in the email ID field
	public String getElementDOMPropertyValue(By locator, String propName) {// I will give you the By locator and supply
																			// the propertyName also
		return getElement(locator).getDomProperty(propName);// Call the getDOMproperty method internally to get the
															// property name
	}

	// This method is from LocatorConcept
	// generic method for getElement - to get the WebElement from the FindElement
	// method by providing the By locator
	public WebElement getElement(By locator) {
		log.info("element is found using : "+ locator);
		// How do you supply the driver here? //By creating a private WebDriver at the
		// global/class level and giving the local driver value to global driver at the
		// public layer
		//return driver.findElement(locator);
		WebElement element = driver.findElement(locator);
		if(Boolean.parseBoolean(DriverFactory.highlightEle)){ // In the DriverFactory which variable highlightEle we have made static variable? and static variable should be accessed by class name.
			//DriverFactory says okay we are reading the highlight property and the highlight property value in the config file is true. This true in the config prop is a String true
			//All the properties read from the config file are String
			//To convert the String to a Boolean use Boolean.parseBoolean. If this condition is true then please flash that element
			jsUtil.flash(element);
			
		}
		return element;//Earlier element is removed to include this flash in the element and return
	}

	// findElements
	// ===============
	// To get the size(count) of the elements like links or images in a web page

	// This method is from FindElementsUtil

	public int getElementsCount(By locator) {
		return getElements(locator).size();
	}

	// To get the list of WebElements from the FindElements method by providing the
	// By locator

	// This method is from class FindElementsUtil

	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	// To get a list of URLs with tagName "a" from the Webpage and iterate the links
	// to get only the text in those links in a web page and print only the text in
	// those links

	// This method is from FindElementsUtil

	public List<String> getElementsTextList(By locator) {
		List<WebElement> eleList = getElements(locator);

		// create an empty ArrayList<String> to store the iterated text values
		List<String> eleTextList = new ArrayList<String>();// pc=0; vc=10 - topcasting: child class object(new Array
															// List) is referenced by parent Interface reference
															// variable

		for (WebElement e : eleList) {// e go to this particular list
			String text = e.getText();
			if (text.length() != 0) {// .length if you apply on an array, it will be a variable. If you apply on a
										// string, then it is a method
				eleTextList.add(text);// keep adding the text to the eleTextList
			}
		}
		return eleTextList;

	}

	// this method is used to check for one occurrence of an element on the web page

	// This method is from ElementIsPresent class

	public boolean isElementExist(By locator) {
		// List<WebElement> eleList = driver.findElements(locator);
		if (driver.findElements(locator).size() == 1) {
			System.out.println("the element: " + locator + " is present on the webpage");
			return true;
		} else {
			System.out.println("the element: " + locator + " is not present on the webpage");
			return false;
		}

	}
	// This method is for any occurrence of the element on the web page

	// This method is from ElementIsPresent class

	public boolean isElementExist(By locator, int expectedEleCount) {
		// List<WebElement> eleList = driver.findElements(locator);
		if (driver.findElements(locator).size() == expectedEleCount) {
			System.out.println("the element: " + locator + " is present on the webpage " + expectedEleCount + " times");
			return true;
		} else {
			System.out.println(
					"the element: " + locator + " is not present on the webpage " + expectedEleCount + " times");
			return false;
		}

	}

	// This method is to get all the links in a section of the page and find a
	// specific element link, click on it and break the loop.

	// This method is from class ClickUsingFindElements

	public void clickElement(By locator, String eleText) {
		// List<WebElement> eleList = driver.findElements(locator);
		List<WebElement> eleList = getElements(locator);
		System.out.println("total number of elements: " + eleList.size());

		for (WebElement e : eleList) {
			String text = e.getText();
			System.out.println(text);
			// if(text.equals (eleText)) {
			if (text.contains(eleText)) {
				e.click();// click and then break
				break;

			}
		}
	}
	// This method is to Search for an item in google web page and click on the
	// option list displayed for the searched text with the getText and
	// text.contains method

	// This method is from class GoogleSearchXPathClick

	public void doSearch(By searchLocator, String searchKey, By suggestionsLocator, String suggestionValue)
			throws InterruptedException {

		// driver.findElement(searchLocator).sendKeys(searchKey);
		doSendKeys(searchLocator, searchKey);
		Thread.sleep(4000);

		// List<WebElement> suggList = driver.findElements(suggestionsLocator);//This
		// gives exactly 10 elements as displayed in the search list suggesstion, but it
		// has a length x-path
		List<WebElement> suggList = getElements(suggestionsLocator);// This gives exactly 10 elements as displayed in
																	// the search list suggesstion, but it has a length
																	// x-path
		System.out.println("total number of suggestions " + suggList.size());

		for (WebElement e : suggList) {
			String text = e.getText();
			System.out.println(text);
			// if (text.contains("testing jobs")) {
			if (text.contains(suggestionValue)) {
				e.click();
				// System.out.println("text is : " + text);
				break;

			}

		}
	}

	// *********************************Select drop down// utils*******************************
	// This will work only for Select based HTML tag
	// Select drop down value by index

	// This method is from class SelectDropDownHandling

	public void doSelectByIndex(By locator, int index) {
		// create the select class object
		Select select = new Select(getElement(locator));// In the select object we have to supply the webElement and not
														// the By locator
		// call the getElement and provide the by locator which will provide the
		// WebElement
		select.selectByIndex(index);
	}

	// Select drop down value by Visible Text

	// This method is from class SelectDropDownHandling

	public void doSelectByVisibleText(By locator, String eleText) {
		// create the select class object
		Select select = new Select(getElement(locator));// In the select object we have to supply the webElement and not
														// the By locator
		// call the getElement and provide the by locator which will provide the
		// WebElement
		select.selectByVisibleText(eleText);
	}

	// Select drop down value by Value

	// This method is from class SelectDropDownHandling

	public void doSelectByValue(By locator, String value) {
		// create the select class object
		Select select = new Select(getElement(locator));// In the select object we have to supply the webElement and not
														// the By locator
		// call the getElement and provide the by locator which will provide the
		// WebElement
		select.selectByValue(value);
	}

	// To get the size/count of the drop down list

	// This method is from class SelectDropDownOptions

	public int getDropDownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}
	// To get the names of the countries/employees in the drop down list and also
	// the count of elements in each drop down using Select class

	// This method is from class SelectDropDownOptions

	public List<String> getDropDownValuesList(By locator) {

		Select select = new Select(getElement(locator)); // select country says, I don't use By locator, give me the
															// WeBelement
		// Selenium gives a list of WebElements. It does not contain the list. It is
		// having the webElement
		List<WebElement> optionsList = select.getOptions();// earlier we used driver.findElements, but now we are using
															// getOptions()
		System.out.println("total number of options: " + optionsList.size());

		List<String> optionsValueList = new ArrayList<String>();// create a blank ArrayList. pc=0. size=o
		for (WebElement e : optionsList) {
			String text = e.getText();
			optionsValueList.add(text);
			// System.out.println(text);
		}
		return optionsValueList;
	}

	// common utility to select the value from the drop down without using select
	// class and its methods

	// This common method is from SelectDropDownWithoutSelectClass

	public void selectDropDownValue(By locator, String value) {// pass the by locator and which value you have to select

		List<WebElement> optionsList = getElements(locator);// driver.findElements will return List of WebElement. So,
															// on the basis of the By locator
		// that you are giving me, I will create the list
		System.out.println(optionsList.size());

		for (WebElement e : optionsList) {
			String text = e.getText();
			if (text.contains(value)) {// Remove the hard coded value India from here and pass it as a parameter value
				e.click();
				break;

			}
		}
	}

	// common utility for select.getFirstSelectedOption() method for drop down- to
	// select the default value of the drop down when the application is launched

	// This method is from SelectDropDownDefaultOption

	public String getDropDownFirstySelectedValue(By locator) {
		// Create the object of select class and call the getElement method internally
		// by passing the By locator
		Select select = new Select(getElement(locator));

		return select.getFirstSelectedOption().getText();
	}

//		**********************************************************Actions utils*******************************************************//
	// 1. This common method is written to eliminate the act.MoveToElement getting
	// written over and over again in the below methods

	private void moveToElement(By locator) {// made it private since this is an internal method and access does not need
											// to be given to others
		act.moveToElement(getElement(locator)).perform();
	}
	// 2. This common method/utility is to mouse over menu items and sub menu items
	// and to click on the sub menu item to navigate to a page in Spice jet
	// e-commerce web site - Handling 2 Levels

	public void menuSubMenuHandling2(By parentMenu, By childMenu) throws InterruptedException {
		// 1. create the object of Action Class
		// 1. To mouse over, create the object of the Actions class. There is no default
		// constructor for the action class
		// So inside the action class object, we have to pass /supply the driver. after
		// that driver.findelement with the locator finds the WebElement
		// Actions act = new Actions(driver);//Remove this since you have added this to
		// the top of the ElementUtil
		// 2. Action to Move the Element(mouse over) and pass the WebElement
		moveToElement(parentMenu);// calling the above common method and passing the parameter. So eliminated the
									// immediate below line also
		// act.moveToElement(getElement(parentMenu)).perform();//Written a separate
		// common method above for this, so eliminated this line
		Thread.sleep(1000);// Provide the target WebElement where you have to mouse over or move to that
							// particular element
		// 3. The next action from mouse over to click on the Visa Services
		// driver.findElement(By.xpath("//div[text()='Taxi']")).click();
		// driver.findElement(childMenu).click();
		doClick(childMenu);

	}
	// 3. This common utility is to handle 2 level menu items by clicking

	public void menuSubMenuHandling3(By menuLevel1, By menuLevel2, By menuLevel3) throws InterruptedException {
		// Actions act = new Actions(driver);//Remove this since you have added this to
		// the top of the ElementUtil as a common utility
		doClick(menuLevel1);
		Thread.sleep(1000);
		moveToElement(menuLevel2);// calling the above common method and passing the parameter, so eliminated the
									// immediate below line also
		// act.moveToElement(getElement(menuLevel2)).perform();//Written a separate
		// common method above for this, so eliminated this line
		Thread.sleep(1000);
		doClick(menuLevel3);
	}

	// 4. This common method is for navigation of menus and sub menus in the big
	// basket e-commerce platform and mousing over sub menus and clicking on the
	// menus(mousing over 2 and clicking on 2 sub menus)
	// Handling 4 level click/mousing over
	public void menuSubMenuHandling4(By menuLevel1, By menuLevel2, By menuLevel3, By menuLevel4, String actionType)
			throws InterruptedException {
		// 1. create the object of Action Class
		// 1. To mouse over, create the object of the Actions class. There is no default
		// constructor for the action class
		// So inside the action class object, we have to pass /supply the driver. after
		// that driver.findelement with the locator finds the WebElement
		// Actions act = new Actions(driver);Remove this since you have added this to
		// the top of the ElementUtil as a common utility

		// In case if the first menu changes from click to mouseover, then add the if
		// condition and give String actionType as the 5th parameter in the method
		if (actionType.equalsIgnoreCase("click")) {
			doClick(menuLevel1);
		} else if (actionType.equalsIgnoreCase("mousehover")) {
			moveToElement(menuLevel1);// calling the above common method and passing the parameter also, so eliminated
										// the immediate below line also
			// act.moveToElement(getElement(menuLevel1)).perform();//Written a separate
			// common method above for this, so eliminated this line
		}
		// 2. Action to move the element (mouse over) with .perform() method or to find
		// the WebElement and click on it

		// driver.findElement(menuLevel1).click();
//			doClick(menuLevel1);
		Thread.sleep(1000);

		// The next action from mouse over to click on the sub menu
		moveToElement(menuLevel2);// calling the above common method and passing the parameter, so eliminated the
									// below immediate line also
		// act.moveToElement(getElement(menuLevel2)).perform();//Written a separate
		// common method above for this, so eliminated this line
		Thread.sleep(1000);// Provide the target WebElement where you have to mouse over or move to that
							// particular element

		// The next Action to Move the Element(mouse over) and pass the WebElement
		moveToElement(menuLevel3);// calling the above common method and passing the parameter, so eliminate the
									// immediate below line also
		// act.moveToElement(getElement(menuLevel3)).perform();//Written a separate
		// common method above for this, so eliminated this line
		Thread.sleep(1000);// Provide the target WebElement where you have to mouse over or move to that
							// particular element

		// driver.findElement(menuLevel4).click();
		doClick(menuLevel4);

	}

	// 5. This common method is for SendKeys with Actions class - moveToElement +
	// click on the middle of the element + sendKeys

	public void doActionsSendKeys(By locator, String value) {// Send the By locator and the value that you really want
																// to supply sendKeys or click

		// 1. Create the object of Actions class

		// Actions act = new Actions(driver); //Written a separate common method above
		// for this, so eliminated this line

		// 2. I have a By Locator, Create the WebElement.
		act.sendKeys(getElement(locator), value).perform();

	}

	// 6. This common method is for Click method with Actions class - moveToElement
	// + click on middle of element

	public void doActionsClick(By locator) {
		// Actions act = new Actions(driver); //Written a separate common method above
		// for this, so eliminated this line
		act.click(getElement(locator)).perform();
	}

	// 7. This method is used to print a value in teh WebElement field with a pause.
	// 3 parameters are passed in this utility

	public void doSendKeysWithPause(By locator, String value, long pauseTime) {

		if (value == null) {
			throw new RuntimeException("**********value can not be null***********");
		}

		// Actions act = new Actions(driver);//Written a separate common method above
		// for this, so eliminated this line
		char val[] = value.toCharArray();
		for (char ch : val) {
			act.sendKeys(getElement(locator), String.valueOf(ch)).pause(pauseTime).perform();
		}
	}

	// 8. Overloaded the above method - Same method name with 2 parameters. So when
	// you want to run with 200millisecond pause, call this method and if you want
	// to pass the pause value as parameter
	// call the above method by passing your own pause value

	public void doSendKeysWithPause(By locator, String value) {

		if (value == null) {
			throw new RuntimeException("**********value can not be null***********");
		}

		// Actions act = new Actions(driver);//Written a separate common method above
		// for this, so eliminated this line
		char val[] = value.toCharArray();
		for (char ch : val) {
			act.sendKeys(getElement(locator), String.valueOf(ch)).pause(200).perform();
		}
	}

	// *********************************************************Wait Util***********************************************//
	
	/**
	 * * An expectation for checking that an element is present on the DOM not on
	 * the page. This does not necessarily mean that the element is visible.
	 * 
	 * @param locator
	 * @param timeout
	 * @return
	 */

	// This method will check the DOM for the Element presence
	public WebElement waitForElementPresence(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		//return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		if(Boolean.parseBoolean(DriverFactory.highlightEle)){ // In the DriverFactory which variable highlightEle we have made static variable? and static variable should be accessed by class name.
			//DriverFactory says okay we are reading the highlight property and the highlight property value in the config file is true. This true in the config prop is a String true
			//All the properties read from the config file are String
			//To convert the String to a Boolean use Boolean.parseBoolean. If this condition is true then please flash that element
			jsUtil.flash(element);
	}
		return element;
	}

	/**
	 * * An expectation for checking that an element is present on the DOM of a page
	 * and visible. Visibility means that the element is not only dispalyed but also
	 * has a height and width that is greater than 0.
	 * 
	 * @param locator
	 * @param timeout
	 * @return
	 */

	// This method will check the presence of element in the DOM visibility of the
	// element on the page
	
	//This Step level annotation is for Allure Reporting
	@Step("waiting for element visible: {0} visible within the timeout: {1} ")
	public WebElement waitForElementVisible(By locator, int timeout) {
		log.info("waiting for element using By locator: "+ locator + " within time out: "  + timeout);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		//return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		if(Boolean.parseBoolean(DriverFactory.highlightEle)){ // In the DriverFactory which variable highlightEle we have made static variable? and static variable should be accessed by class name.
			//DriverFactory says okay we are reading the highlight property and the highlight property value in the config file is true. This true in the config prop is a String true
			//All the properties read from the config file are String
			//To convert the String to a Boolean use Boolean.parseBoolean. If this condition is true then please flash that element
			jsUtil.flash(element);
	}
		return element;
	}
	
	//Out of the below 2 methods second one is better, but performance wise first one is better
	
		/**PresenceofAllElementsLocatedBy
		 * For WebElements An expectation for checking that there is at least one element present on a web page. Then it will return the full list to you
	// For one WebElement the expectation is that the element is visible on the page
		Parameters:
		locator used to find the element
		Returns:
		the list of WebElements once they are located
			 * @param locator
			 * @param timeout
			 * @return
		 */
		
		
		public  List<WebElement> waitForElementsPresence(By locator, int timeout) {//I am supplying the footer locator and the timeout value
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));//This is a dynamic wait
				//write the expected condition
				return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
			}
		
		/**
		 * An expectation for checking that all elements present on the web page that match the locator are visible. 
		 * Visibility means that the elements are not only displayed but also have a height and width that is greater than 0.
		Parameters:
		locator used to find the element
		Returns:
		the list of WebElements once they are located
		 * @param locator
		 * @param timeout
		 * @return
		 */
		
		//All elements should be available for the list of WebElements to be displayed. If out of 16 WebElements only 14 are available then it could give the wrong list
		
		public  List<WebElement> waitForElementsVisible(By locator, int timeout) {//I am supplying the footer locator and the timeout value
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));//This is a dynamic wait
			//write the expected condition
			return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}
		/**
		 * An expectation for checking an element is visible and enabled such that you can click it.
	Parameters:
	locator used to find the element
	Returns:
	the WebElement once it is located and clickable (visible and enabled)
		 * @param locator
		 * @param timeout
		 */
		
		//This will check two things:1) If the element is visible ii) limit is enabled or not
		
		public void clickElementWhenReady(By locator, int timeout) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
			wait.until(ExpectedConditions.elementToBeClickable(locator));
		}
	


	// Whenever there is a java script alert available on the page these utilities
	// can be used

	// This method is for getting the timeout value and waiting for the alert and
	// switching to the alert and returning the alert refrenece
	public Alert waitForAlert(int timeout) {// Give me the timeout value
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));// wait for the given time for the
																					// alert to be present
		return wait.until(ExpectedConditions.alertIsPresent());// gives the alert reference. this method will wait for
																// the alert and then switch
	}

	// This method is for getting the Alert reference by calling the above method
	// internally and storing it in getText and returning it
	public String getAlertText(int timeout) {
		return waitForAlert(timeout).getText();// call the above utility internally which is giving the alert reference
												// and that is stored in the getText method

	}

	// This method is to accept the alert by giving the timeout value again wait for
	// the alert and accept it

	public void acceptAlert(int timeout) {
		waitForAlert(timeout).accept();// This method does not return anything
	}

	// This method is to dismiss the alert by giving the timeout value again wait
	// for the alert and dismiss it

	public void dismissAlert(int timeout) {
		waitForAlert(timeout).dismiss();// This method does not return anything
	}

	// This method is for the prompt alert
	// Wait for the alert to appear till the timeout and give me the value that you
	// want to supply withsendKeys and switch to the alert and use the value given
	// for sendKeys
	public void sendKeysInAlert(int timeout, String value) {
		waitForAlert(timeout).sendKeys(value);
	}

	// Two utilities have to be created for the title capture: One for the fraction
	// Value and the other for the exact value

	// This method is to wait using Explicit wait for the fraction of the value that
	// contains the title and capture the title value and compare it with the actual
	// value. If the Title is a mismatch or is not available the catch block message
	// will be displayed
	// Implicit wait cannot handle non-WebElements like page title, page url,
	// alerts, windows, frames etc
	// This is for fraction title match
	public String waitForTitleContains(String fractionTitleValue, int timeout) {// This method says give me two things:
																				// i) give me the title value what you
																				// are exactly expecting ii)timeout
																				// value

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.titleContains(fractionTitleValue));
			// This line is the culprit because if the boolean is false like the title
			// expected value and the actual value does not match or title not available ,
			// throws an exception. So put it in try catch block
		} catch (TimeoutException e) {
			System.out.println("expected title value: " + fractionTitleValue + "is not present");

		}
		return driver.getTitle();
	}

	// This method is to wait for the title and capture the exact title value and
	// compare it with the actual value. If the Title is a mismatch or is not
	// available the catch block message will be displayed
	// Implicit wait cannot handle non-WebElements like page title, page url,
	// alerts, windows, frames etc
	// This is for exact title match
	
	//Annotation at step level for Allure Report
	@Step("waiting for page title with expected value: {0}")
	public String waitForTitleIs(String expectedTitleValue, int timeout) {// This method says give me two things: i)
																			// give me the title value what you are
																			// exactly expecting ii)timeout value

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.titleIs(expectedTitleValue));
			// This line is the culprit because if the boolean is false like the title
			// expected value and the actual value does not match or title not available ,
			// throws an exception. So put it in try catch block
		} catch (TimeoutException e) {
			System.out.println("expected title value: " + expectedTitleValue + "is not present");

		}
		return driver.getTitle();

	}

	// Two utilities have to be created for the URL: One for the fraction Value and
	// the other for the exact value

	// This method is to wait for the URL using explicit wait and capture the
	// fraction of the URL value and compare it with the actual value. If the Title
	// is a mismatch or is not available the catch block message will be displayed
	// Implicit wait cannot handle non-WebElements like page title, page url,
	// alerts, windows, frames etc
	// This is for fraction URL match
	
	//Annotation at step level for Allure Report
	@Step("waiting for page url with expected fraction value: {0}")

	public String waitForURLContains(String fractionURLValue, int timeout) {// This method says give me two things: i)
																			// give me the URL value what you are
																			// exactly expecting ii)timeout value

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlContains(fractionURLValue));
			// This line is the culprit because if the boolean is false like the title
			// expected value and the actual value does not match or title not available ,
			// throws an exception. So put it in try catch block
		} catch (TimeoutException e) {
			System.out.println("expected title value: " + fractionURLValue + "is not present");

		}
		return driver.getCurrentUrl();
	}

	// This method is to wait for the URL using Explicit wait and capture the exact
	// URL value and compare it with the actual value. If the URL is a mismatch or
	// is not available the catch block message will be displayed
	// Implicit wait cannot handle non-WebElements like page title, page url,
	// alerts, windows, frames etc
	// This is for exact URL match
	public String waitForURLIs(String expectedURLValue, int timeout) {// This method says give me two things: i) give me
																		// the URL value what you are exactly expecting
																		// ii)timeout value

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlToBe(expectedURLValue));
			// This line is the culprit because if the boolean is false like the title
			// expected value and the actual value does not match or title not available ,
			// throws an exception. So put it in try catch block
		} catch (TimeoutException e) {
			System.out.println("expected title value: " + expectedURLValue + "is not present");

		}
		return driver.getCurrentUrl();
	}

	// This method is using explicit Wait for the Windows to load and returns a
	// boolean if the expected number of windows matches with the actual number of
	// windows available
	public boolean waitForWindow(int expectedNoOfWindows, int timeout) {// This method says give me two things: i) give
																		// me the number of windows that you are exactly
																		// expecting ii)timeout value

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			return wait.until(ExpectedConditions.numberOfWindowsToBe(expectedNoOfWindows));
			// This line is the culprit because if the boolean is false like the title
			// expected value and the actual value does not match or title not available ,
			// throws an exception. So put it in try catch block
		} catch (TimeoutException e) {
			System.out.println("expected number of windows are: " + expectedNoOfWindows + "is not present");
			return false;
		}
	}
	// Below are 3 overloaded methods here. Wait for frame using the frame locator,
	// by using index, by using name or ID

	// This method uses explicit wait for the frame to load by getting the
	// frameLocator/frameIndex/frameIdorName and timeout value to switch to the
	// frame once loaded and return true or false based on the frame availability
	public Boolean waitForFrame(By frameLocator, int timeout) {// give the Frame Locator and the timeout value

		// public static Boolean waitForFrame(WebElement frameElement, int timeout)
		// {//give me the WebElement for the frame and the timeout value and I will
		// create the WebDriver
		// Wait for the frame
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions// if the frame is available, the driver switches to the specified webElement ,
											// if the frame is not available it throws an exception. This is the culprit
											// so put it in try catch block
					// .frameToBeAvailableAndSwitchToIt(frameElement));//until method is returning a
					// WebDriver here.The driver is available on the frame
					.frameToBeAvailableAndSwitchToIt(frameLocator));
			return true;
		} catch (TimeoutException e) {
			System.out.println("frame is not present on the page");
			return false;
		}
	}
	// The below 2 are from FrameHandle.java class. driver.switchTo.frame by using
	// index, by using name or ID and by using Frame web element too. So the same
	// way with wait also we are doing here
	// Supply the integer frameIndex

	public Boolean waitForFrame(int frameIndex, int timeout) {// give the Frame Locator and the timeout value
		// Wait for the frame
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions// if the frame is available, the driver switches to the specified webElement ,
											// if the frame is not available it throws an exception. This is the culprit
											// so put it in try catch block
					.frameToBeAvailableAndSwitchToIt(frameIndex));
			return true;
		} catch (TimeoutException e) {
			System.out.println("frame is not present on the page");
			return false;
		}
	}

	public Boolean waitForFrame(String frameNameOrID, int timeout) {// give the Frame Locator and the timeout value
		// Wait for the frame
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions// if the frame is available, the driver switches to the specified webElement ,
											// if the frame is not available it throws an exception. This is the culprit
											// so put it in try catch block
					.frameToBeAvailableAndSwitchToIt(frameNameOrID));
			return true;
		} catch (TimeoutException e) {
			System.out.println("frame is not present on the page");
			return false;
		}
	}
	
	//**************************************FluentWait Utils***************************//
		
	//Utility for the FluentWait, wait for the element visible with the FluentWait
		
		public WebElement waitForElementVisibleWithFluentwait(By locator, int timeout, int pollingtime) {//I have to provide 3 things - 1.By Locator, 2. timeout 3. polling time
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)//you have to pick any of the constructor. In the input we are giving the driver reference. Use WebDriver on both sides just like in ArrayList
					.withTimeout(Duration.ofSeconds(timeout))
					.pollingEvery(Duration.ofSeconds(pollingtime))//Polling time is the interval time between two requests. The first request will be sent at the 0th second. If the element is not available, the next request will be sent after 2 seconds. this is the polling time.for 2 seconds polling time with 10 seconds timeout, we will be sending 6 requests and 5 polls. If polling interval is not given, the default polling time is 500 millisecond or 0.5 second
					.ignoring(NoSuchElementException.class)//Please ignore this exception for next 10 seconds. If element found within next 5 seconds the rest of the 5 seconds will be ignored. this is dynamic in nature
					.ignoring(StaleElementReferenceException.class)
					.withMessage("*****ELEMENT NOT VISIBLE ON THE PAGE******");
			
		return  wait.until(ExpectedConditions.visibilityOfElementLocated(locator));//until method is coming from the Wait interface, so the reference type check will pass. Here the until method is returning a WebElement
				

	}
		
		//Create the element utility for the presence of element located with the fluent Wait
		
		public WebElement waitForElementPresenceWithFluentwait(By locator, int timeout, int pollingtime) {//I have to provide 3 things - 1.By Locator, 2. timeout 3. polling time
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)//you have to pick any of the constructor. In the input we are giving the driver reference. Use WebDriver on both sides just like in ArrayList
					.withTimeout(Duration.ofSeconds(timeout))
					.pollingEvery(Duration.ofSeconds(pollingtime))//Polling time is the interval time between two requests. The first request will be sent at the 0th second. If the element is not available, the next request will be sent after 2 seconds. this is the polling time.for 2 seconds polling time with 10 seconds timeout, we will be sending 6 requests and 5 polls. If polling interval is not given, the default polling time is 500 millisecond or 0.5 second
					.ignoring(NoSuchElementException.class)//Please ignore this exception for next 10 seconds. If element found within next 5 seconds the rest of the 5 seconds will be ignored. this is dynamic in nature
					.ignoring(StaleElementReferenceException.class)
					.withMessage("*****ELEMENT NOT PRESENT ON THE PAGE******");
			
		return  wait.until(ExpectedConditions.presenceOfElementLocated(locator));//until method is coming from the Wait interface, so the reference type check will pass. Here the until method is returning a WebElement
}
		
		//Utility to wait for Frame
		
		public void waitForFrameWithFluentwait(By frameLocator, int timeout, int pollingtime) {//I have to provide 3 things - 1.By frameLocator, 2. timeout 3. polling time
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)//you have to pick any of the constructor. In the input we are giving the driver reference. Use WebDriver on both sides just like in ArrayList
					.withTimeout(Duration.ofSeconds(timeout))
					.pollingEvery(Duration.ofSeconds(pollingtime))//Polling time is the interval time between two requests. The first request will be sent at the 0th second. If the element is not available, the next request will be sent after 2 seconds. this is the polling time.for 2 seconds polling time with 10 seconds timeout, we will be sending 6 requests and 5 polls. If polling interval is not given, the default polling time is 500 millisecond or 0.5 second
					.ignoring(NoSuchFrameException.class)//Please ignore this exception for next 10 seconds. If element found within next 5 seconds the rest of the 5 seconds will be ignored. this is dynamic in nature
				//	.ignoring(StaleElementReferenceException.class)//Remove this
					.withMessage("*****FRAME NOT VISIBLE ON THE PAGE******");
			
		 wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));//until method is coming from the Wait interface, so the reference type check will pass. Here the until method is returning a WebElement
			//Need not return anything. This method will be void in nature	

	}
		
		//Utility to wait for Alert with Fluent Wait
		
		public Alert waitForAlertWithFluentwait( int timeout, int pollingtime) {//I have to provide 2 things -  1. timeout 2. polling time (For Alert No By locator)
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)//you have to pick any of the constructor. In the input we are giving the driver reference. Use WebDriver on both sides just like in ArrayList
					.withTimeout(Duration.ofSeconds(timeout))
					.pollingEvery(Duration.ofSeconds(pollingtime))//Polling time is the interval time between two requests. The first request will be sent at the 0th second. If the element is not available, the next request will be sent after 2 seconds. this is the polling time.for 2 seconds polling time with 10 seconds timeout, we will be sending 6 requests and 5 polls. If polling interval is not given, the default polling time is 500 millisecond or 0.5 second
					.ignoring(NoAlertPresentException.class)//Please ignore this exception for next 10 seconds. If element found within next 5 seconds the rest of the 5 seconds will be ignored. this is dynamic in nature
				//	.ignoring(StaleElementReferenceException.class)//Remove this
					.withMessage("*****ALERT NOT VISIBLE ON THE PAGE******");
			
		return  wait.until(ExpectedConditions.alertIsPresent());//until method is coming from the Wait interface, so the reference type check will pass. Here the until method is returning a WebElement	
		//This method returns the Alert Reference
		}
}
