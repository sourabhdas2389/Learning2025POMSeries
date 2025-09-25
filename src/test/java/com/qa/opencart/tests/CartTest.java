package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class CartTest extends BaseTest {
	
	@BeforeClass
	public void CartSetup() {
		
		accPage=loginPage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
		
	}
	
	@Test
	public void cartQuantityTest() {
		
		searchResultsPage=accPage.doSearch("macbook");
		productInfoPage=searchResultsPage.selectProduct("MacBook Pro");
		cartPage=productInfoPage.selectCart("5");
		String actualQtyValue=cartPage.getQuantityValue();
		Assert.assertEquals(actualQtyValue, "5");
		
	}

	@Test
	public void grandTotalTest() {
		
		searchResultsPage= accPage.doSearch("samsung");
		productInfoPage= searchResultsPage.selectProduct("Samsung SyncMaster 941BW");
		cartPage= productInfoPage.selectCart("1");
		String actualGrandTotal = cartPage.getGrandTotal();
		Assert.assertEquals(actualGrandTotal, "$12,000.00");
	}
}
