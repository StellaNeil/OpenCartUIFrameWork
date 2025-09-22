package com.qa.opencart.utils;

public class StringUtils {
	
	//This utility is to give random email ids for the registration page to craete new user registration
	
	public static String getRandomEmail() {
		return "uiautomation" + System.currentTimeMillis()+"@open.com";//The email id will start with uiautomation and tehn whatever the current time in millisecond and end with @open.com
				
	//select* from user where email like 'uiautomation%';
	
	}

}
