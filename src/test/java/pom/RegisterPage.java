package pom;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class RegisterPage {

	private WebDriver driver;
	
	@CacheLookup
	@FindBy(linkText="Register as a new user?")
	WebElement registerLinkClick;
	
	@CacheLookup
	@FindBy(id="FirstName")
	WebElement firsName;
	
	@CacheLookup
	@FindBy(id="LastName")
	WebElement lastName;
	
	@CacheLookup
	@FindBy(id="Email")
	WebElement email;
	
	@CacheLookup
	@FindBy(id="Password")
	WebElement password;
	
	@CacheLookup
	@FindBy(id="ConfirmPassword")
	WebElement confirmPassword;
	
	@CacheLookup
	@FindBy(xpath="//button[text()='Register']")
	WebElement registerButton;
	
	@CacheLookup
	@FindBy(xpath="//span[text()='The First name field is required.']")
	WebElement firstNameValidationErrorMessage;
	
	@CacheLookup
	@FindBy(xpath="//span[text()='The Last name field is required.']")
	WebElement lastNameValidationErrorMessage;
	
	@CacheLookup
	@FindBy(xpath="//span[text()='The Email field is required.']")
	WebElement emailValidationErrorMessage;
	
	@CacheLookup
	@FindBy(xpath="//span[text()='The Email field is not a valid e-mail address.']")
	WebElement InvalidEmailValidationErrorMessage;
	
	@CacheLookup
	@FindBy(xpath="//span[text()='The Password field is required.']")
	WebElement passwordValidationErrorMessage;

	
	@CacheLookup
	@FindBy(xpath="//span[text()='The password and confirmation password do not match.']")
	WebElement confirmPasswordValidationErrorMessage;
	
	@CacheLookup
	@FindBy(xpath="//a[text()='Back to login']")
	WebElement backToLoginLink;
	
	@CacheLookup
	@FindBy(xpath = "//a[@data-target='#privacy-modal']")
	WebElement privacyPolicy;
	
	@CacheLookup
	@FindBy(xpath = "//button[@class='close']")
	WebElement closeprivacyPolicy;
	
	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enterFirstname(String fn) {
		Reporter.log("First Name : " + fn);
		firsName.clear();
		firsName.sendKeys(fn);
	}
	
	public void enterLastname(String ln) {
		Reporter.log("Last Name : " + ln);
		lastName.clear();
		lastName.sendKeys(ln);
	}
	
	public void enterEmail(String emailId) {
		Reporter.log("Email Id : " + emailId);
		email.clear();
		email.sendKeys(emailId);
	}
	
	public void enterPassword(String passwd) {
		Reporter.log("Password : " + passwd);
		password.clear();
		password.sendKeys(passwd);
	}
	
	public void enterConfirmPassword(String confirmPasswd) {
		Reporter.log("Confirm Password : " + confirmPasswd);
		confirmPassword.clear();
		confirmPassword.sendKeys(confirmPasswd);
	}
	
	public void enterInvalidEmail(String invlidEmil) {
		Reporter.log("Email Id : " + invlidEmil);
		email.clear();
		email.sendKeys(invlidEmil);
	}
	
	public void registerLinkClick() {
		registerLinkClick.click();
	}
	
	public void registerBtnClick() {
		registerButton.click();
	}
	
	public void backToLoginLinkClick() {
		backToLoginLink.click();
	}
	
	public String firstNameValidationErrorMessage() {
		return firstNameValidationErrorMessage.getText();
	}
	
	public String lastNameValidationErrorMessage() {
		return lastNameValidationErrorMessage.getText();
	}
	
	public String emailValidationErrorMessage() {
		return emailValidationErrorMessage.getText();
	}
	
	public String passwordValidationErrorMessage() {
		return passwordValidationErrorMessage.getText();
	}
	
	public String confirmPasswordValidationErrorMessage() {
		return confirmPasswordValidationErrorMessage.getText();
	}
	
	public String InvalidEmailValidationErrorMessage() {
		return InvalidEmailValidationErrorMessage.getText();
	}
	
	public void enterRegisterDetails(String fn, String ln, String emailId, String passwd, String confirmPasswd) {
		
		registerLinkClick();
		enterFirstname(fn);
		enterLastname(ln);
		enterEmail(emailId);
		enterPassword(passwd);
		enterConfirmPassword(confirmPasswd);	
	}
	
	public void validateFirstNameErrorMessage() {
		
		String expectedErrorMessage = "The First name field is required.";
		String actualErrorMessage = firstNameValidationErrorMessage();
		
		Reporter.log("expected First Name Error Message : " + expectedErrorMessage);
		Reporter.log("actual First Name Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
	
	public void validateLastNameErrorMessage() {
		
		String expectedErrorMessage = "The Last name field is required.";
		String actualErrorMessage = lastNameValidationErrorMessage();
		
		Reporter.log("expected Last Name Error Message : " + expectedErrorMessage);
		Reporter.log("actual Last Name Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
	
	public void validateEmailErrorMessage() {
		
		String expectedErrorMessage = "The Email field is required.";
		String actualErrorMessage = emailValidationErrorMessage();
		
		Reporter.log("expected Email Error Message : " + expectedErrorMessage);
		Reporter.log("actual Email Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
	
	public void validatePasswordErrorMessage() {
		
		String expectedErrorMessage = "The Password field is required.";
		String actualErrorMessage = passwordValidationErrorMessage();
		
		Reporter.log("expected Password Error Message : " + expectedErrorMessage);
		Reporter.log("actual Password Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
	
    public void validateConfirmPasswordErrorMessage() {
		
		String expectedErrorMessage = "The password and confirmation password do not match.";
		String actualErrorMessage = confirmPasswordValidationErrorMessage();
		
		Reporter.log("expected Confirm Password Error Message : " + expectedErrorMessage);
		Reporter.log("actual Confirm Password Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
	
	public void validateAllErrorMessage() {
		
		validateFirstNameErrorMessage();
		validateLastNameErrorMessage();
		validateEmailErrorMessage();
		validatePasswordErrorMessage();
	}
	
	public void clickPrivacyPolicy() {
		privacyPolicy.click();
	}
	
	public void closeprivacyPolicy() {
		closeprivacyPolicy.click();
	}
	
}
