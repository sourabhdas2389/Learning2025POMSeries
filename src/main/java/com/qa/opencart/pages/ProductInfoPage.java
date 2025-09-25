package com.qa.opencart.pages;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;

public class ProductInfoPage {
	
	private WebDriver driver;
	private ElementUtil eleUtil;
	
	public Map<String,String> productMap;
	
	
	

	public ProductInfoPage(WebDriver driver) {
		this.driver=driver;
		 eleUtil = new ElementUtil(driver);
	}

	private By productHeader = By.tagName("h1");
	private By productImages = By.xpath("//ul[@class='thumbnails']//li");
	private By productQty = By.id("input-quantity");
	private By btnCart= By.id("button-cart");
	private By prodMeta= By.xpath("(//ul[@Class='list-unstyled'])[8]//li");
	private By prodPrice= By.xpath("(//ul[@Class='list-unstyled'])[9]//li");
	
	
	
	public String getProductHeader() {
		
		String prodHeaderText =eleUtil.waitForElementVisible(productHeader, AppConstants.DEFAULT_LONG_WAIT).getText();
		System.out.println("Product header =" + prodHeaderText);
		return prodHeaderText;
		
	}
	
	
	public Map<String, String> getProductDetails() {
		
		productMap = new HashMap<String,String>();
		getProductMetadata();
		 getProdPriceDetails();
		 
		 productMap.put("ProductHeader", getProductHeader());
		 
		 System.out.println("================================================");
		 System.out.println(productMap.get("ProductHeader"));
		 productMap.put("Imagecount", String.valueOf(getProductImagesCount()) );
		 
		 System.out.println("=======Product Metadata====="+ productMap);
		 
		 return productMap;
		
	}
	
	private void getProductMetadata() {
		
		List<WebElement> liDetails= eleUtil.getElements(prodMeta);
		
		for(WebElement lineElement:liDetails) {
			String line = lineElement.getText();
			String[] halfLine= line.split(":");
			productMap.put(halfLine[0].trim(), halfLine[1].trim());
			
		}
		
		
	}
	
private void getProdPriceDetails() {
		
		List<WebElement> priceDetails= eleUtil.waitForElementsVisible(prodPrice, AppConstants.DEFAULT_SHORT_WAIT);
		
			String prodPrice=priceDetails.get(0).getText().trim();
		String	exTaxPrice=priceDetails.get(1).getText().split(":")[1].trim();
		productMap.put("product price", prodPrice);
		productMap.put("ex tax price", exTaxPrice);
		
		
		
		
	}
	
	
	public int getProductImagesCount(){
		int imageCount=eleUtil.waitForElementsVisible(productImages, AppConstants.DEFAULT_MEDIUM_WAIT).size();
		System.out.println("Count of image thumbnails =" + imageCount);
		return imageCount;
		
	}
	

	
	public CartPage selectCart(String qty) {
		
		eleUtil.getElement(productQty).clear();
		eleUtil.doSendKeys(productQty, qty);
		eleUtil.waitForElementVisible(btnCart,AppConstants.DEFAULT_LONG_WAIT).click();
		System.out.println("qty of product selected =" + qty);
		By shoppingCartLocator = By.xpath("//a[text()='shopping cart']");
		
		eleUtil.clickElementWhenReady(shoppingCartLocator, AppConstants.DEFAULT_LONG_WAIT);
		
		System.out.println("shopping cart link clicked");
		
		return new CartPage(driver);
		
		
	}
	
	
}
