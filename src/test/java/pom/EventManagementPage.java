package pom;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EventManagementPage {

	private WebDriver driver;
	
	@CacheLookup
	@FindBy(xpath="//h1[contains(text(),'Event Management')]")
	public WebElement pageHeding;
	
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Maths')]")
	public WebElement presentation;
	
	@CacheLookup
	@FindBy(css=".instructor-course-group-grid")
	public List<WebElement> presentationList;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'View QR Code')]")
	public WebElement ViewQRCodeButton;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Download Broadcaster')]")
	public WebElement downloadBroadcasterButton;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Close')]")
	public WebElement closeButtoncode;
	
	
	
	public EventManagementPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	public void clickPresentation() {
		presentation.click();
	}
	
	public void clickOnViewQRCodeButton() {
		ViewQRCodeButton.click();
	}
	
	public void clickdownloadBroadcasterButton() {
		downloadBroadcasterButton.click();
	}
	
	public void clickCloseButtoncode() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated((By) closeButtoncode));
		
		closeButtoncode.click();
	}
	
}
