package com.qa.opencart.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class AccountsPage {

	private WebDriver driver;
	private ElementUtil eleUtil;

	public AccountsPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
	}

	private final By pageheadersAccount = By.cssSelector("#content h2");
	private final By logoutLinkLocator = By.cssSelector("a.list-group-item:nth-child(13)");
	private final By searchLocator = By.cssSelector(".form-control.input-lg");
	private final By searchButton = By.cssSelector("button.btn.btn-default.btn-lg");
	private final By footerExtraLinks = By.xpath("//footer//div[3]/ul//li/a");

	public List<String> isHeadersExist() {

		List<WebElement> headerElement = eleUtil.waitForElementsPresence(pageheadersAccount,
				AppConstants.DEFAULT_SHORT_WAIT);
		List<String> headerText = new ArrayList<String>();
		for (WebElement e : headerElement) {
			String text = e.getText();
			// System.out.println(text);
			headerText.add(text);
		}

		return headerText;

	}

	public boolean islogoutButtonPresent() {

		WebElement logoutElement = eleUtil.waitForElementVisible(logoutLinkLocator, AppConstants.DEFAULT_SHORT_WAIT);
		return eleUtil.isElementDisplayed(logoutElement);
	}

	public SearchResultsPage doSearch(String searchKey) {

		WebElement element = eleUtil.waitForElementVisible(searchLocator, AppConstants.DEFAULT_MEDIUM_WAIT);
		element.clear();
		element.sendKeys(searchKey);
		eleUtil.doClick(searchButton);
		return new SearchResultsPage(driver);

	}
	
    public int getFooterExtraLinks() {
    	return eleUtil.getElementsCount(footerExtraLinks);
    	
    }

}
