package com.qa.opencart.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtil {
	
	private WebDriver driver;
	private JavascriptExecutor js;

	public JavaScriptUtil(WebDriver driver) {
		this.driver = driver;
		js = (JavascriptExecutor) driver;
	}
	
	//Flash Element
	//Only if the property of highlight is set to true then this flash method is called
	public void flash(WebElement element) {
		String bgcolor = element.getCssValue("backgroundColor");//grey
		for (int i = 0; i < 7; i++) {//Flash method will run from 0 to 7 times. Change the color to RGB and original color
			changeColor("rgb(0,200,0)", element);// green
			changeColor(bgcolor, element);// grey
		}
	}
	
	//change color WebElement

	private void changeColor(String color, WebElement element) {
//		JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
		js.executeScript("arguments[0].style.backgroundColor = '" + color + "'", element);
		try {
			Thread.sleep(20);
		} catch (InterruptedException e) {
		}
	}

	//getTitleByJS() method. This is a wrapper method/function or a utility method to get the title of the page
	
		public String getTitleByJS() {
//			JavascriptExecutor js = (JavascriptExecutor) driver;//interface to interface casting. Covert your driver into JavaScript executor. With the js reference variable execute the script.
			return js.executeScript("return document.title;").toString();//This is the javascript to getTitle. With or without semicolon is fine. dot toString is to convert the JavaScript string to Java String and then immediately return
		//document is the object already existing in the browser
			//The return type of this method is a String
			//One is the method return and the other one is the JavaScript return
		
		}
		
		//This is a wrapper method/function or a utility method to get the url of the current page
		//For getTitle and getURL we already have a driver.getTitle method and driver.geturl method in Selenium, so we would not be using the JavaScript method.
		//But in case those two methods are not working, then we could use this method
		
		public String getURLByJS() {
//			JavascriptExecutor js = (JavascriptExecutor) driver;//interface to interface casting. Covert your driver into JavaScript executor. With the js reference variable execute the script.
			return js.executeScript("return document.URL;").toString();
			
		}
		
		//To refresh the page
		
		public void refreshBrowserByJS() {
//			JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
			//history is the object already existing in the browser
			js.executeScript("history.go(0)");
		}
		
		//To navigate backward history pages
		
			public void navigateToBackPage() {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("history.go(-1)");//can use -1, -2, -3 etc. We don't need that level of back and forward navigation
			}
			
		//To navigate forward history pages
			
			public void navigateToForwardPage() {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("history.go(1)");
			}
			
		//This wrapper method/utility is to generate an alert
			public void generateAlert(String message) {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("alert('" + message + "')");
				
			}
			
		//To capture all the text that is available on a page
			
			public String getPageInnerText() {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				return js.executeScript("return document.documentElement.innerText;").toString();//Go to each and every DOM element and capture the text
			}
			
		//To scroll PageDown
			
			public void scrollPageDown() {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
			}
			
		//To scroll PageUp
			
			public void scrollPageUp() {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("window.scrollTo(document.body.scrollHeight, 0)");
			}
			
		//To scroll up to a certain height in the page
			
			public void scrollPageDown(String height) {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("window.scrollTo(0, '" + height + "')");	
			}
			
		// To scroll up to a specific element
			
			public void scrollIntoView(WebElement element) {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("arguments[0].scrollIntoView(true);", element);//argument is the array and that is the first parameter and element is the second parameter
			}
			
			// dotClick
			
			//Selenium sometimes says element not intercepted exception. In such cases java script could be used
				//1. WebElement click
				//2. actions click
				//3. javaScript click. This will always work
						
			public void clickElementByJS(WebElement element) {
//				JavascriptExecutor js = (JavascriptExecutor)driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("arguments[0].click();", element);
						}
						
					//sendKeys
						
			public void sendKeysUsingWithId(String id, String value) {
//				JavascriptExecutor js = (JavascriptExecutor)driver;// covered by this line js = (JavascriptExecutor) driver; so removed it		
				js.executeScript("document.getElementById('" + id + "').value='" + value + "'");
						}
			
		// create a border for a specific element
		//This is not coming from JavaScript. This is a method that Naveen has created
			
			public void drawBorder(WebElement element) {
//				JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
				js.executeScript("arguments[0].style.border='3px solid red'", element);//whatever element that you are giving to me, I will change its border and style to 3-pixel solid red color
			}
			
			
				
//		//change color WebElement
//				public void changeColor(String color, WebElement element1) {
////					JavascriptExecutor js = (JavascriptExecutor) driver;// covered by this line js = (JavascriptExecutor) driver; so removed it
//					js.executeScript("arguments[0].style.backgroundColor = '" + color + "'", element1);
//					try {
//						Thread.sleep(20);
//					}catch(InterruptedException e) {
//						
//				}
//				}
//			
//		//Flash Element
//				
//				public void flash(WebElement element) {
//					String bgcolor = element.getCssValue("backgroundColor");
//					for (int i=0; i<7; i++) {
//						changeColor("rgb(0, 200, 0)", element);//1-green
//						changeColor(bgcolor, element);//2-grey
//					
//					}
//		
//			}
				
}
