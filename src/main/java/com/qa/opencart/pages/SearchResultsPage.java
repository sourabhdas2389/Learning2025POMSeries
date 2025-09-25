package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class SearchResultsPage {
	
	private WebDriver driver;
	private ElementUtil eleUtil;
	
	public SearchResultsPage(WebDriver driver) {
		
		this.driver=driver;
		eleUtil=new ElementUtil(driver);
	}
	
	By searchList = By.xpath("//div[@class='product-thumb']");
	By searchHeader= By.cssSelector("div#content h1");
	
	
	public int getSearchResultCount() {
		int resultCount = eleUtil.waitForElementsVisible(searchList, AppConstants.DEFAULT_MEDIUM_WAIT).size();
		System.out.println("Search Reult count is =" + resultCount);
		return resultCount;
	}
	
	public String getResultHeader() {
		String resultHeader= eleUtil.waitForElementVisible(searchHeader, AppConstants.DEFAULT_MEDIUM_WAIT).getText();
		System.out.println("Result header is = "+resultHeader);
		return resultHeader;
	}
	
	public ProductInfoPage selectProduct(String ProductName) {
		
		System.out.println("productName selected is =" + ProductName);
		
		//dynamic by locator created on the basis of dynamic product name selected by user
		By productLocator = By.linkText(ProductName);
		//By productLocator=By.xpath("(//a[text()='"+ProductName+"'])[2]");
		eleUtil.clickElementWhenReady(productLocator, AppConstants.DEFAULT_LONG_WAIT);
		return new ProductInfoPage(driver);
	}

}
