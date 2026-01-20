package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	LoginPage loginpage = new LoginPage(DriverManager.getDriver());
	
	
	@Test()
	public void performLogin(String userName, String password) 
	{
		loginpage.enterUsername("Admin@gmail.com");
		loginpage.enterPassword("password");
		loginpage.clickLogin();
	}
	
	
}
