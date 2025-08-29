package test;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pom.HomePage;
import pom.Login;
import pom.RegisterPage;


public class RegisterTest extends BaseTest {

	@Parameters({ "firstname", "lastname", "email", "passwd", "confirmPasswd" })
	@Test()
	public void enterRegistrationDetails(String firstname, String lastname, String email, String passwd,
			String confirmPasswd) {

		RegisterPage register = new RegisterPage(driver);
		register.enterRegisterDetails(firstname, lastname, email, passwd, confirmPasswd);
		register.registerBtnClick();
	}
	
	
	@Test
	public void psswordMismatchErrorCheck() {
		
		RegisterPage registerPage = new RegisterPage(driver);
		registerPage.validateConfirmPasswordErrorMessage();
	}
	
	
	@Test()
	public void registerBtnClickAllFieldsEmpty() {
		
		RegisterPage register = new RegisterPage(driver);
		
		register.backToLoginLinkClick();
		register.registerLinkClick();
		register.registerBtnClick();	
		
		register.validateAllErrorMessage();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)", "");
	}
	
	@Parameters({"invalidEmail"})
	@Test
	public void invlidEmailCheckTest(String invalidEamilId) {
		
		RegisterPage register = new RegisterPage(driver); 
		
		register.enterInvalidEmail(invalidEamilId);
		
		register.InvalidEmailValidationErrorMessage();
		
		Reporter.log("Error message for invalid email : " + register.InvalidEmailValidationErrorMessage());
	}
	
	@Test
	public void privacyStatement() {
		
		RegisterPage register = new RegisterPage(driver); 
		register.clickPrivacyPolicy();
		
	}
	
	@Test
	public void closeprivacyPolicy() {
		
		RegisterPage register = new RegisterPage(driver); 
		register.closeprivacyPolicy();
	}
	/*
	@Parameters({"confirmPasswd","passwd"})
	@Test
	public void checkBothPsswordsMtches(String confirmPasswd, String passwd) {
		
		RegisterPage register = new RegisterPage(driver);
		register.enterPassword(passwd);
		register.enterConfirmPassword(confirmPasswd);
		register.validateConfirmPasswordErrorMessage();
	}
	*/
	
}
