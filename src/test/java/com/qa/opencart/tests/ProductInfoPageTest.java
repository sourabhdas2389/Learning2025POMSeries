package com.qa.opencart.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.qa.opencart.base.BaseTest;

public class ProductInfoPageTest extends BaseTest {

	@BeforeClass
	public void productInfoPageTestSetup() {

		accPage=loginPage.doLogin(prop.getProperty("username"),prop.getProperty("password"));

	}

	@DataProvider
	public Object[][] getProducts() {
		
		return new Object[][] {{"macbook","MacBook Pro"},
			{"samsung" , "Samsung SyncMaster 941BW"}};
	}
	
	@Test(dataProvider="getProducts")
	public void getProductHeaderTest(String searchKey,String ProductName) {
		searchResultsPage = accPage.doSearch(searchKey);
		productInfoPage = searchResultsPage.selectProduct(ProductName);
		String productActualHeader = productInfoPage.getProductHeader();
		Assert.assertEquals(productActualHeader, ProductName);
	}

	
	@DataProvider
	public Object[][] getProductsImgCnt() {
		
		return new Object[][] {{"macbook","MacBook Pro",4},
			{"samsung" , "Samsung SyncMaster 941BW",1}};
	}
	@Test(dataProvider="getProductsImgCnt")
	public void getProductImagesCountTest(String searchKey,String ProductName,int imgCount) {
		searchResultsPage = accPage.doSearch(searchKey);
		productInfoPage = searchResultsPage.selectProduct(ProductName);
		Integer productActualImgCount = productInfoPage.getProductImagesCount();
		Assert.assertEquals(productActualImgCount,imgCount );
	}

	@Test
	public void getProductDataTest(){
		
		searchResultsPage=accPage.doSearch("macbook");
		productInfoPage=searchResultsPage.selectProduct("MacBook Pro");
		Map<String, String> productDataMap = productInfoPage.getProductDetails();
		
//		Assert.assertEquals(productDataMap.get("ProductHeader"), "MacBook pro");
		
		System.out.println(productDataMap.get("ProductHeader"));;
		
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(productDataMap.get("ProductHeader"), "MacBook Pro");
		
		softAssert.assertEquals(productDataMap.get("Product Code"), "Product 18");
		softAssert.assertEquals(productDataMap.get("product price"), "$2,000.00");
		softAssert.assertEquals(productDataMap.get("Product Code"), "Product 18");
		softAssert.assertAll();
		
		
		
	}
	
}
