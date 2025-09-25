package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.base.BaseTest;

public class LoginPageTest extends BaseTest {

	
	
	@Test
	public void loginPageTitleTest() {
		String actualTitle = loginPage.getPageTitle();
		Assert.assertEquals(actualTitle,AppConstants.LOGIN_PAGE_TITLE);
		
	}
	
	@Test
	public void loginPageUrlTest()
	{
		String actualUrl =loginPage.getPageUrl();
		Assert.assertTrue(actualUrl.contains(AppConstants.LOGIN_PAGE_FRACTION_URL));
		
	}
	
	@Test
	public void isForgotPasswordLingExistsTest() {
		
		Assert.assertTrue(loginPage.isForgotPasswordLingExists());
	}
	
	@Test
	public void isLoginPageHeaderExistsTest() {
		
		Assert.assertTrue(loginPage.isLoginPageHeaderExixts());
	}
	
	
	
	@Test(priority = Integer.MAX_VALUE)
	public void loginTest() {
		accPage=loginPage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
		
		Assert.assertTrue(accPage.islogoutButtonPresent());
		
	}
	
	
}
