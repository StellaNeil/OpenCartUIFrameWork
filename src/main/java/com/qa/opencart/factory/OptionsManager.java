package com.qa.opencart.factory;

import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class OptionsManager {// Use this particular class OptionsManager in the DriverFactory

	// This method is responsible for the getChromeOptions

	// Maintain the property reference

	private Properties prop;
	private ChromeOptions co; // maintain a ChroemOptions reference here
	private FirefoxOptions fo;
	private EdgeOptions eo;// private reference variable

	private static final Logger log = LogManager.getLogger(OptionsManager.class);

	// Create a constructor of the particular class and supply the properties prop
	// reference to the constructor class

	public OptionsManager(Properties prop) {// This same prop will be given to the private prop. When we create the
											// object of the OptionsManager that time we will supply the prop here and
											// that will be given to the global prop
		this.prop = prop;// give the local properties prop to the global prop
	}

	// create a method here

	public ChromeOptions getChromeOptions() {// This method is responsible to supply the Chromeoptions and it will
												// return the ChromeOptions object reference

		co = new ChromeOptions();// ChromeOptions object got created
		if (Boolean.parseBoolean(prop.getProperty("headless"))) { // the(prop.getProperty) property that is defined in
																	// the property file for headless feature
			// this is a string true with double quotes. Whatever is read from the
			// properties file is always a string. So convert the string to a boolean by
			// using Boolean.parseBooloean
			// If true, run in the headless mode, then you have to supply this argument
			// co.addArguments(--headless") here
			log.info("Running tests in headless mode");
			co.addArguments("--headless"); // you don't need to run this always in headless mode, so put it in a
											// condition
		}

		// Same condition for incognito

		if (Boolean.parseBoolean(prop.getProperty("incognito"))) { // the(prop.getProperty) property that is defined in
																	// the property file for incognito feature
			// this is a string true with double quotes. Whatever is read from the
			// properties file is always a string. So convert the string to a boolean by
			// using Boolean.parseBooloean
			// If true, run in the headless mode, then you have to supply this argument
			// co.addArguments(--incognito") here
			log.info("Running tests in incognito mode");
			co.addArguments("--incognito");

		}

		// This is for running in Docker grid/remote grid

		if (Boolean.parseBoolean(prop.getProperty("remote"))) {
			co.setCapability("browserName", "chrome");// This will run only when remote = true
			// co.setBrowserVersion(prop.getProperty("browserversion").trim());
		}

		return co;// return the ChromeOptions reference from here. Replace void with
					// ChromeOptions, the class name. This is returned to the ChroemOptions in the
					// DriverFactory from where this method is called
	}

	// For fireFox

	public FirefoxOptions getFirefoxOptions() {// This method is responsible to supply the Chromeoptions and it will
												// return the ChromeOptions object reference

		fo = new FirefoxOptions();// FirefoxOptions object got created
		if (Boolean.parseBoolean(prop.getProperty("headless"))) {
			log.info("Running tests in headless mode");
			fo.addArguments("--headless");
		}

		if (Boolean.parseBoolean(prop.getProperty("incognito"))) {
			log.info("Running tests in incognito mode");
			fo.addArguments("--incognito");
		}

		// This is for running in Docker grid/remote grid

		if (Boolean.parseBoolean(prop.getProperty("remote"))) {
			fo.setCapability("browserName", "firefox");// This will run only when remote = true
			// co.setBrowserVersion(prop.getProperty("browserversion").trim());
		}
		return fo;
	}

	public EdgeOptions getEdgeOptions() {// This method is responsible to supply the Chromeoptions and it will return
											// the ChromeOptions object reference

		eo = new EdgeOptions();// FirefoxOptions object got created
		if (Boolean.parseBoolean(prop.getProperty("headless"))) {
			log.info("Running tests in headless mode");
			eo.addArguments("--headless");
		}

		if (Boolean.parseBoolean(prop.getProperty("incognito"))) {
			log.info("Running tests in incognito mode");
			eo.addArguments("--inPrivate");
		}

		// This is for running in Docker grid/remote grid

		if (Boolean.parseBoolean(prop.getProperty("remote"))) {
			eo.setCapability("browserName", "edge");// This will run only when remote = true
			// co.setBrowserVersion(prop.getProperty("browserversion").trim());
		}
		return eo;
	}

}
