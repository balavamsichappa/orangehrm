package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	
	//Locating Elements
	
	private By username= By.xpath("//input[@name='username']");
	private By password=By.xpath("//input[@name='password']");
	private By login=By.xpath("//button[@type='submit']");
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void login(String un, String pw)
	{
		driver.findElement(login).sendKeys(un);
		driver.findElement(password).sendKeys(pw);
		driver.findElement(login).click();
		
	}
	

}
