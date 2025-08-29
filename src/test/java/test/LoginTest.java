package test;

import static org.testng.Assert.assertTrue;

import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pom.Login;

public class LoginTest extends BaseTest {

	//String validusername = "mangesh013@gmail.com";
	//String validpassword = "Pass123!";

	
	@Parameters({"validUsername", "validPassword"})
	@Test
	public void validUserNameValidPasswordTest(String username, String password) {

		Login login = new Login(driver);
		//login.login(username, password);	
		login.enterPassword(username);
		login.enterPassword(password);
	}
	
	@Parameters({"validUsername", "InvalidPassword"})
	@Test
	public void validUserNameInValidPasswordTest(String username, String password) {

		Login login = new Login(driver);
		login.login(username, password);
		
		login.validateErrorMessage();
	}
	
	@Parameters({"InvalidUsername", "validPassword"})
	@Test
	public void InvalidUserNameValidPasswordTest(String username, String password) {

		Login login = new Login(driver);
		login.login(username, password);	
		
		login.validateErrorMessage();
	}
	
	@Parameters({"InvalidUsername", "InvalidPassword"})
	@Test
	public void InvalidUserNameInValidPasswordTest(String username, String password) {

		Login login = new Login(driver);
		login.login(username, password);	
		
		login.validateErrorMessage();
	}
	
	@Parameters({"validPassword"})
	@Test
	public void BlankUsernameValidPasswordTest(String password) {

		String username = "";
		
		Login login = new Login(driver);
		login.login(username, password);	
		
		login.blankUserNameErrorMessage();
	}
	
	@Parameters({"validUsername"})
	@Test
	public void validUserNameBlankPasswordTest(String username) {

		String password = "";
		Login login = new Login(driver);
		login.login(username, password);	
		
		//login.blankPasswordErrorMessge();
	}
	
	@Test
	public void BlankUsernameBlankpasswordTest() {

		String username = "";
		String password = "";
		Login login = new Login(driver);
		login.login(username, password);
		
		login.blankUserNameErrorMessageGetText();
		login.blankPasswordErrorMessageGetText();
		
		Reporter.log("expected Error Message blank UserName: " + login.blankUserNameErrorMessageGetText());
		Reporter.log("expected Error Message blank Password: " + login.blankPasswordErrorMessageGetText());
		
	}

	/*
	@Test
	public void verifyLoginURL() throws InterruptedException {
		
		String expectedResult = "https://eventtest.noteaffect.com/app";
		String actualResult = driver.getCurrentUrl();
		
		Reporter.log("Expected Result : " + expectedResult);
		Reporter.log("Actual Result : " + actualResult);
		
		Thread.sleep(2000);
		assertTrue(actualResult.equals(expectedResult),"Mismatch in the page URL");
	}
	*/
}
