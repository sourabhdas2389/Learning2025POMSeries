package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.utils.StringUtils;

public class RegisterTest extends BaseTest {

	@BeforeClass
	public void gotoRegistrationPage() {
		registerPage = loginPage.getRegistrationDetails();
	}

	@DataProvider
	public Object[][] registerData() {

		return new Object[][] { { "Tom", "Automation", "9100123456", "Qwerty@123", "yes" } };
	}

	@Test(dataProvider = "registerData")
	public void registerTest(String fName, String lName, String tel, String pwd, String sub) {
		boolean success = registerPage.doRegister(fName, lName, StringUtils.getUniqueEmails(), tel, pwd, sub);
		Assert.assertTrue(success);
	}

}
