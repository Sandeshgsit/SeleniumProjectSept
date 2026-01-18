package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import drivers.DriverManager;

public class LoginPage {
	
	WebDriver driver = DriverManager.getDriver();
	
	WebElement userNameText = driver.findElement(By.xpath("//input[@data-qa='login-email']"));
	WebElement passwordText = driver.findElement(By.xpath("//input[@data-qa='login-password']"));
	
	
	
	public void enterUsername(String userName)
	{
		userNameText.sendKeys(userName);
	}
	
	public void enterPassword(String password)
	{
		passwordText.sendKeys(password);
	}
	
	

}
