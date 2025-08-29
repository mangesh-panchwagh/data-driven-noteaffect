package pom;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import test.BaseTest;

public class Login{

	private WebDriver driver;
	
	@CacheLookup
	@FindBy(id="Email")
	WebElement email;
	
	@CacheLookup
	@FindBy(id="Password")
	WebElement passwd;
	
	@CacheLookup
	@FindBy(tagName="button")
	WebElement loginBtn;
	
	@CacheLookup
	@FindBy(xpath="//span[text()='Presentations']")
	WebElement profileText;
	
	@CacheLookup
	@FindBy(xpath="//li[contains(text(),'Invalid login attempt.')]")
	WebElement loginErrorMessage;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'The Email field is required.')]")
	WebElement blankUserNameErrorMessage;
	
	@CacheLookup
	@FindBy(xpath="//li[contains(text(),'The Password field is required.')]")
	WebElement blankPasswordErrorMessage;
	
	public Login(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enteUsername(String username) {
		Reporter.log("username : " + username);
		email.clear();
		email.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		Reporter.log("password : " + password);
		passwd.clear();
		passwd.sendKeys(password);
	}
	
	public void clickLoginBtn() {
		loginBtn.click();
	}
	
	public void login(String username, String password) {
		
//		email.clear();
//		email.sendKeys(username);
//		
//		passwd.clear();
//		passwd.sendKeys(password);
		
		enteUsername(username);
		enterPassword(password);
		
		clickLoginBtn();
	}
	
	public String tabName() {
		return loginBtn.getText();
	}

	public String loginErrorMessage() {
		return loginErrorMessage.getText();
	}
	
	public String blankUserNameErrorMessageGetText() {
		return blankUserNameErrorMessage.getText();
	}
	
	public String blankPasswordErrorMessageGetText() {
		return blankPasswordErrorMessage.getText();
	}
	
	public void validateErrorMessage() {
		String expectedErrorMessage = "Invalid login attempt.";
		String actualErrorMessage = loginErrorMessage();
		
		Reporter.log("expected Error Message : " + expectedErrorMessage);
		Reporter.log("actual Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
	
	public void blankUserNameErrorMessage() {
	
		String expectedErrorMessage = "The Email field is required.";
		String actualErrorMessage = blankUserNameErrorMessageGetText();
		
		Reporter.log("expected Error Message : " + expectedErrorMessage);
		Reporter.log("actual Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
	
	public void blankPasswordErrorMessge() {
		
		String expectedErrorMessage = "The Password field is required.";
		String actualErrorMessage = blankUserNameErrorMessageGetText();
		
		Reporter.log("expected Error Message : " + expectedErrorMessage);
		Reporter.log("actual Error Message : " + actualErrorMessage);
		
		assertTrue(actualErrorMessage.equals(expectedErrorMessage),"Mismatch in the error message.");
	}
}
