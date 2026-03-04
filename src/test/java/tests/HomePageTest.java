package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ProductPage;

public class HomePageTest extends BaseTest{
@Test
public void testSearch()
{
	HomePage homePage=new HomePage(driver);
	homePage.enterProductName("iphone 17pro max");
	homePage.clickSearchButton();
	homePage.clickProduct();
	
	//switch to the new tab(if opened)
	
	for(String window : driver.getWindowHandles()) {
		driver.switchTo().window(window);
	}
	
	ProductPage productPage=new ProductPage(driver);
	String title=productPage.getProductTitle();
	System.out.println("Product Title: " + title);
	Assert.assertTrue(title.toLowerCase().contains("iphone"), "Product Title does not contain 'iphone'");;
}
}
