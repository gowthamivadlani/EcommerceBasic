package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
	public WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver=new EdgeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void teardown()
	{
		if(driver != null)
		{
			driver.quit();
		}
	}
}
