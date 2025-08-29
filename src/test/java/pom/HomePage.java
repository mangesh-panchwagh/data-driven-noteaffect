package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	private WebDriver driver;
	
	@CacheLookup
	@FindBy(xpath="//a[text()='Back to login']")
	WebElement backToLoginLink;
	
	@CacheLookup
	@FindBy(xpath="//button[contains(text(),'Presentations')]")
	WebElement PresentationsTab;
	
	@CacheLookup
	@FindBy(xpath="//button[contains(text(),'Presenter Tools')]")
	WebElement PresenterToolsTab;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Event Management')]")
	public WebElement EventManagement;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Poll Builder')]")
	public WebElement PollBuilder;
	
	@CacheLookup
	@FindBy(xpath="//button[contains(text(),'Admin Tools')]")
	WebElement AdminToolsTab;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Presentations & Department Management')]")
	public WebElement presentationsAndDeptManagementTab;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Site Admin')]")
	public WebElement siteAdminTab;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Manage User')]")
	public WebElement mangeUsersTab;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Import Data')]")
	public WebElement importDataTab;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Download Analytics')]")
	public WebElement downlodAnalyticsTab;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Download Video')]")
	public WebElement downlodVideoTab;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	public void backToLoginLinkClick(){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Back to login']")));
		
		backToLoginLink.click();
	}
	
	public void PresentationsTabClick() {
		PresentationsTab.click();
	}
	
    public void PresenterToolsTabClick() {
    	PresenterToolsTab.click();
	}
    
    public void AdminToolsTabClick() {
    	AdminToolsTab.click();
	}
    
    
}

