package test;

import static org.testng.Assert.assertTrue;

import java.io.File;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pom.Login;

public class BaseValidation extends BaseTest{

	@Test
	public void pageTitleValidation() {
		
		String expectedResult = "Log in - NoteAffect";
		String actualResult = driver.getTitle();
		
		Reporter.log("Expected Result : " + expectedResult);
		Reporter.log("Actual Result : " + actualResult);
		
		assertTrue(actualResult.equals(expectedResult),"Mismatch in the page title");
	}
	
	@Test
	public void urlValidation() {
		
		String expectedResult = "https://eventtest.noteaffect.com/Account/Login?ReturnUrl=%2Fapp";
		String actualResult = driver.getCurrentUrl();
		
		Reporter.log("Expected Result : " + expectedResult);
		Reporter.log("Actual Result : " + actualResult);
		
		assertTrue(actualResult.equals(expectedResult),"Mismatch in the page title");
	}
	
	@Parameters({"validUsername","InvalidPassword"})
	@Test
	public void validationErrorCheck(String username, String password) {
		
		Login login = new Login(driver);
		login.login(username, password);
		
		//login.clickLoginBtn();
		
		String expectedErrorMessage = "Invalid login attempt.";
		String actualErrorMessage = login.loginErrorMessage();
		
		Reporter.log("expected Error Message : " + expectedErrorMessage);
		Reporter.log("actual Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
}
