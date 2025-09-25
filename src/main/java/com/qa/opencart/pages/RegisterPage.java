package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;
import com.qa.opencart.utils.StringUtils;

public class RegisterPage {

	private WebDriver driver;
	private ElementUtil eleUtil;

	public RegisterPage(WebDriver driver) {

		this.driver = driver;
		eleUtil = new ElementUtil(driver);
		
	}

	By fName = By.id("input-firstname");
	By lName = By.id("input-lastname");
	By email = By.id("input-email");
	By telephone = By.id("input-telephone");
	By password = By.id("input-password");
	By confirmPassword = By.id("input-confirm");
	By subscribe = By.xpath("//*[@id=\"content\"]/form/div/div/input[1]");
	By continueBtn = By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
	
	By subscribeYes = By.xpath("//input[@name='newsletter' and @value='1']");
	By subscribeNo = By.xpath("//input[@name='newsletter' and @value='0']");
	
	By privacyPolicy = By.name("agree");
	By accountCreationMsg = By.tagName("h1");

	public boolean doRegister(String firstName, String lastName, String email, String tel, String password,
			String subscribe) {

		eleUtil.waitForElementVisible(fName, AppConstants.DEFAULT_MEDIUM_WAIT).sendKeys(firstName);
		eleUtil.doSendKeys(lName, lastName);
		eleUtil.doSendKeys(this.email, email);
		eleUtil.doSendKeys(this.telephone, tel);
		eleUtil.doSendKeys(this.password, password);
		eleUtil.doSendKeys(confirmPassword, password);
		
		
		if(subscribe.equalsIgnoreCase("yes")) {
			eleUtil.doClick(subscribeYes);
		}
		else
		{
			eleUtil.doClick(subscribeNo);
		}
		
		eleUtil.doClick(privacyPolicy);

		eleUtil.doClick(continueBtn);

		String sucMsg = eleUtil.waitForElementVisible(accountCreationMsg, AppConstants.DEFAULT_MEDIUM_WAIT).getText();

		if (sucMsg.contains(AppConstants.EXPECTED_ACC_CREATION_MSG)) {

			return true;
		}

		else
			return false;

	}

}
