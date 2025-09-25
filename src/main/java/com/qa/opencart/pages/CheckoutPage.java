package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class CheckoutPage {
	
	private WebDriver driver;
	private ElementUtil eleUtil;
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		eleUtil= new ElementUtil(driver);
	}
	
	
	public String getCheckoutDetails() {
		
		String title= driver.getTitle();
		System.out.println( title+" is the tile of the page");
		return title;
	
		
		
	}
	
	
	
	
	
}
