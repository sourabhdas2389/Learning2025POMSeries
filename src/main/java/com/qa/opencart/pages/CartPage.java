package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class CartPage {

	private WebDriver driver;
	private ElementUtil eleUtil;
	
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		 eleUtil = new ElementUtil(driver);
	}

	private By checkOutLocator= By.linkText("Checkout");
	private By quantityValueLocator = By.cssSelector(".input-group.btn-block > input");
	private By grandTotal = By.xpath("(//table[@class='table table-bordered']//td)[20]");
	
	
	public String getQuantityValue() {
		String actualQtyValue=
				eleUtil.waitForElementVisible(quantityValueLocator, AppConstants.DEFAULT_MEDIUM_WAIT).getDomAttribute("value");
		
		System.out.println("quantity to buy is=" + actualQtyValue);
		return actualQtyValue;
		
		
	}
	
	
	public String getGrandTotal() {
		
		String grandTotalText =eleUtil.getElement(grandTotal).getText();
		System.out.println("Grand total = " +grandTotalText);
		return grandTotalText;
	}
	

    public CheckoutPage getCheckoutOutput() {
		
		eleUtil.clickElementWhenReady(checkOutLocator, AppConstants.DEFAULT_SHORT_WAIT);
		
	return new CheckoutPage(driver);
	}

}
