package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class CheckoutTest extends BaseTest{

	@BeforeClass
	public void checkoutSetup() {
		
		accPage=loginPage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
	}
	
	@Test
	public void chekOutTest() {
		searchResultsPage=accPage.doSearch("samsung");
		productInfoPage=searchResultsPage.selectProduct("Samsung SyncMaster 941BW");
		cartPage= productInfoPage.selectCart("1");
		checkOutPage=cartPage.getCheckoutOutput();
		String output = checkOutPage.getCheckoutDetails();
		Assert.assertNotEquals(output, "Shopping Cart", "There is no page after checkout");
	}
}
