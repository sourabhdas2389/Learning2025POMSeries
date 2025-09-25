package com.qa.opencart.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.AccountsPage;
import com.qa.opencart.pages.CartPage;
import com.qa.opencart.pages.CheckoutPage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.ProductInfoPage;
import com.qa.opencart.pages.RegisterPage;
import com.qa.opencart.pages.SearchResultsPage;


public class BaseTest {
	
	protected WebDriver driver;
	protected DriverFactory df ;
	protected Properties prop;
	protected LoginPage loginPage;
	protected AccountsPage accPage;
	protected SearchResultsPage searchResultsPage;
	protected ProductInfoPage productInfoPage;
	protected CartPage cartPage;
	protected CheckoutPage checkOutPage;
	
	protected RegisterPage registerPage;
	
	@Parameters({"browser"})
	@BeforeTest
	public void setup(@Optional("chrome")String browserName) {
		
		df= new DriverFactory();
		prop=df.initProperties();
		
		if(browserName!=null) {
			prop.setProperty("browser", browserName);
		}
		
		driver = df.initDriver(prop);
		loginPage = new LoginPage(driver);
		
		
		
	}
	
	@AfterMethod
	public void getTestfailureScreenshot(ITestResult result) {
		
		//condition that only the test fails
		if(!result.isSuccess()) {
			ChainTestListener.embed(df.getScreenshotFile(), "image/png");
		}
		
	}
	
	
	
	
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	

}
