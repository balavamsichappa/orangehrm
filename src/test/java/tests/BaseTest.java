package tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	
	WebDriver driver;
	Properties prop;
	
	@BeforeMethod
	public void setup() throws IOException
	{
		prop=new Properties();
		FileInputStream fis=new FileInputStream("C:\\Users\\chapp\\eclipse-workspace\\seleniumtutorial\\Orangehrm\\src\\main\\resources\\supportfiles\\config.properties");
		prop.load(fis);
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get(prop.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
		
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
		

	
	

}
