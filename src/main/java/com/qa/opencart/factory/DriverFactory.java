package com.qa.opencart.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.opencart.Exceptions.FrameworkExceptions;
import com.qa.opencart.errors.AppErrors;

public class DriverFactory {

	private static final Logger log = LogManager.getLogger(DriverFactory.class);

	private WebDriver driver;
	public Properties prop;

	public static String highlightElement;

	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();

	public OptionsManager optionsManager;

	public WebDriver initDriver(Properties prop) {

		String browserName = prop.getProperty("browser");
		// System.out.println("Browser is :" + browserName);
		log.info("Browser is :" + browserName);
		highlightElement = prop.getProperty("highlight");

		optionsManager = new OptionsManager(prop);

		switch (browserName.trim().toLowerCase()) {
		case "chrome":
			// driver= new ChromeDriver();
			tlDriver.set(new ChromeDriver(optionsManager.getChromeOptions()));
			break;

		case "firefox":
			// driver= new FirefoxDriver();
			tlDriver.set(new FirefoxDriver(optionsManager.getFirfoxOptions()));
			break;

		case "edge":
			// driver= new EdgeDriver();
			tlDriver.set(new EdgeDriver(optionsManager.getEdgeOptions()));
			break;

		case "safari":
			driver = new SafariDriver();
			break;

		default:

			System.out.println(AppErrors.INVALID_BROWSER_MESSAGE + " :Wrong browser " + browserName);
			throw new FrameworkExceptions("====Browser name invalid ====");

		}

		getDriver().manage().deleteAllCookies();
		getDriver().manage().window().maximize();
		getDriver().get(prop.getProperty("url"));

		return getDriver();
	}

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	// mvn clean instal-Denv=qa
	public Properties initProperties() {

		prop = new Properties();
		FileInputStream fs = null;
		String envValue = System.getProperty("env").trim().toLowerCase();

		log.info("environmnet selected in :" + envValue);

		try {
			if (envValue == null) {
				log.warn("environment details not given from command line hence running tests on default QA env");
				fs = new FileInputStream("./src/test/resources/config/config-qa.properties");
			}

			else {
				switch (envValue) {
				case "dev":
					fs = new FileInputStream("./src/test/resources/config/config.properties");
					break;
				case "qa":
					fs = new FileInputStream("./src/test/resources/config/config.qa.properties");
					break;

				case "stage":
					fs = new FileInputStream("./src/test/resources/config/config-stage.properties");
					break;

				default:
					log.error("wrong environment given . Please check");
					throw new FrameworkExceptions("Wrong environment selected");

				}
			}

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			prop.load(fs);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return prop;
	}

	public static File getScreenshotFile() {
		java.io.File sourceFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
		return sourceFile;
	}

	public static byte[] getScreenshotAsBytes() {

		byte[] sourceBytes = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
		return sourceBytes;
	}

	public static String getScreenshotAsBase64() {

		return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BASE64);

	}

}
