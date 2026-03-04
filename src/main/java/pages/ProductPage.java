package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
WebDriver driver;

By productTitle=By.id("productTitle");

public ProductPage(WebDriver driver)
{
	this.driver=driver;
}

public String getProductTitle()
{
	return driver.findElement(productTitle).getText().trim();
}
}
