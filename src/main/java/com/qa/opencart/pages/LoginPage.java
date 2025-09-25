package com.qa.opencart.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class LoginPage {
	
	private static final Logger log = LogManager.getLogger(LoginPage.class);

	private WebDriver driver;
	private ElementUtil eleUtil ;

	private final By emailLocator = By.id("input-email");
	private final By passwordLocator = By.xpath("//input[@id='input-password']");
	private final By forgotPasswordLink = By.linkText("Forgotten Password");
	private final By loginBtnLocator = By.xpath("//input[@class='btn btn-primary']");
	private final By loginPageHeader = By.tagName("h2");
	private final By searchTextArea= By.xpath("//input[@class='form-control input-lg']");
	private final By searchButton= By.xpath("//button[@class='btn btn-default btn-lg']");
	
	private final By registerLink = By.linkText("Register");

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		eleUtil=new ElementUtil(driver);
	}

	public String getPageTitle() {

		String pageTitle = eleUtil.waitForTitleIs(AppConstants.LOGIN_PAGE_TITLE, AppConstants.DEFAULT_SHORT_WAIT);
		System.out.println("Title of the page is " + pageTitle);
		log.info("the page title from log4j log" + pageTitle);
		
		return pageTitle;
	}

	public String getPageUrl() {

		String url = eleUtil.waitForURLContains(AppConstants.LOGIN_PAGE_FRACTION_URL, AppConstants.DEFAULT_SHORT_WAIT);
		System.out.println("URL of the page is " + url);
		return url;
	}

	public boolean isForgotPasswordLingExists() {

		return eleUtil.isElementDisplayed(forgotPasswordLink);

	}

	public boolean isLoginPageHeaderExixts() {

		return eleUtil.isElementDisplayed(loginPageHeader);

	}

	public AccountsPage doLogin(String appUserName, String appPwd) {
		
		eleUtil.waitForElementVisible(emailLocator, AppConstants.DEFAULT_MEDIUM_WAIT).sendKeys(appUserName);
		eleUtil.doSendKeys(passwordLocator, appPwd);
		eleUtil.doClick(loginBtnLocator);

		//driver.findElement(emailLocator).sendKeys(appUserName);;
		//driver.findElement(passwordLocator).sendKeys(appPwd);;
		//driver.findElement(loginBtnLocator).click();

		 return new AccountsPage(driver);
	}
	
	
	public RegisterPage getRegistrationDetails() {
		
		eleUtil.clickElementWhenReady(registerLink, AppConstants.DEFAULT_SHORT_WAIT);
		return new RegisterPage(driver);
		
	}
	
}
