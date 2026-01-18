package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import drivers.DriverFactory;
import drivers.DriverManager;

public class BaseTest {
	WebDriver driver = DriverFactory.createDriver("chrome");
	
	@BeforeMethod
	public void setUp()
	{
		DriverManager.setDriver(driver);
		
		driver.get("https://automationexercise.com/login");
	}
	
	
	@AfterMethod
	public void tearDown()
	{
			driver.quit();
			DriverManager.unload();
	}

}
