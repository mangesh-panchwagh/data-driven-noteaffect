package test;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

import pom.EventManagementPage;
import pom.HomePage;

public class EventManagementTest extends BaseTest {

	@Test
	public void verifyPageHeading() {
		
		HomePage hm = new HomePage(driver);
		hm.PresenterToolsTabClick();
	}
	
	@Test
	public void verifyHederEventManagement() {
		
		EventManagementPage em = new EventManagementPage(driver);
		
		String EventManagementTabExpected = "Event Management";
		String EventManagementActual = em.pageHeding.getText();
		
		Reporter.log("Event Management: " + em.pageHeding.getText());
		
		assertTrue(EventManagementActual.equals(EventManagementTabExpected), "Mismtch in content");
	}
	
	@Test
	public void OpenPresentation() {
		
		EventManagementPage em = new EventManagementPage(driver);
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//WebElement Maths = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(em.presentation)));
		
		
		
		
		em.clickPresentation();
		
		/*
		Reporter.log("Text : " + em.presentationList.get(0).getText());
		
		if(!em.presentationList.isEmpty()) {
			
			WebElement firstItem = em.presentationList.get(0);	
			
			firstItem.click();
			
			Reporter.log("Text : " + firstItem.getText());
			
			System.out.println("Selected item text: " + firstItem.getText());
		}else {
			System.out.println("No items found in the list.");
		}
		*/
	}
	
	@Test
	public void ViewQRCodeClick() throws Exception  {
		
		Thread.sleep(2000);
		EventManagementPage em = new EventManagementPage(driver);
		em.clickOnViewQRCodeButton();	
		em.clickCloseButtoncode();
	}
	
	@Test
	public void OpenBroadcasterWindow() {
		
		EventManagementPage em = new EventManagementPage(driver);
		
		em.clickdownloadBroadcasterButton();
	}
}
