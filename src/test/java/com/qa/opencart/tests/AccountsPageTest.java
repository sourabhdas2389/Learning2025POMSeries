package com.qa.opencart.tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.base.BaseTest;

public class AccountsPageTest extends BaseTest {
 
	@BeforeClass
	public void accnPageSetup() {
		accPage=loginPage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
		
	}
	
	@Test
	public void headersPresenceTest() {
		
	
		List<String> headersList = accPage.isHeadersExist();
		
		Assert.assertEquals(headersList.size(), AppConstants.EXPECTED_ACC_PAGE_HEADER_LIST_CNT);
		Assert.assertEquals(headersList, AppConstants.EXPECTED_ACC_PAGE_HEADER_LIST);
	}
	
	@Test
	public void isLogoutLinkPresentTest() {
		
		Assert.assertTrue(accPage.islogoutButtonPresent());
	}
	
	@Test
	public void isFooterExtrasLinkTest() {
		Assert.assertEquals(accPage.getFooterExtraLinks(), AppConstants.EXPECTED_FOOTER_EXTRAS_LINKS_CNT);
	}
	
	
}
