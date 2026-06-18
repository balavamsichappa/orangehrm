package tests;

import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void testLogin()
	{
		LoginPage testlogin=new LoginPage(driver);
		String user=prop.getProperty("username");
		String pass=prop.getProperty("password");
		
		testlogin.login(user, pass);
		
	}
	
	
	

}
