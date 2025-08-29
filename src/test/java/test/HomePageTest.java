package test;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import dev.failsafe.spi.FailurePolicy;
import pom.HomePage;
import pom.Login;
import pom.RegisterPage;
import pom.pollBuilderPage;

public class HomePageTest extends BaseTest {

	@Parameters({ "adminUsernme", "adminPassword" })
	@Test
	public void verifyAdminLogin(String username, String password) throws InterruptedException {

		Login login = new Login(driver);
		login.login(username, password);

		String expectedResult = "https://eventtest.noteaffect.com/app";
		String actualResult = driver.getCurrentUrl();

		Reporter.log("Expected Result URL : " + expectedResult);
		Reporter.log("Actual Result URL : " + actualResult);

		Thread.sleep(2000);
		assertTrue(actualResult.equals(expectedResult), "Mismatch in the page URL");
	}

	@Test
	public void verifyAdminLoginTitle() {

		String expectedTitle = "NoteAffect";
		String actulTitle = driver.getTitle();

		Reporter.log("Expected Title : " + expectedTitle);
		Reporter.log("Actual Title : " + actulTitle);

		assertTrue(actulTitle.equals(expectedTitle), "Title Mismtch");
	}

	@Test
	public void verifyllTabsPresent() {

		String expectedTitle = "Presenter Tools";
		String actulTitle = driver.findElement(By.xpath("//button[contains(text(),'Presenter Tools')]")).getText();

		Reporter.log("Expected Title Presenter Tools : " + expectedTitle);
		Reporter.log("Actual Title Presenter Tools : " + actulTitle);

		assertTrue(actulTitle.equals(expectedTitle), "Title Mismtch");

		String expectedTitleAdminTools = "Admin Tools";
		String actulTitleAdminTools = driver.findElement(By.xpath("//button[contains(text(),'Admin Tools')]"))
				.getText();

		Reporter.log("Expected Title Presenter Tools : " + expectedTitleAdminTools);
		Reporter.log("Actual Title Presenter Tools : " + actulTitleAdminTools);

		assertTrue(actulTitleAdminTools.equals(expectedTitleAdminTools), "Title Mismtch");
	}

	@Test

	public void verifyPresenterToolsSubTabsPresent() throws InterruptedException {

		HomePage hm = new HomePage(driver);
		hm.PresenterToolsTabClick();
		
		Thread.sleep(2000);

		String EventManagementTbExpected = "Event Management";
		String PollBuilderTbExpected = "Poll Builder";

		String EventManagementTbActul = hm.EventManagement.getText();
		String PollBuilderTbActul = hm.PollBuilder.getText();

		Reporter.log("Presenter Tools : Event Management text : " + hm.EventManagement.getText());
		Reporter.log("Presenter Tools: Poll Builder text: " + hm.PollBuilder.getText());

		assertTrue(EventManagementTbActul.equals(EventManagementTbExpected), "Mismtch in content");
		assertTrue(PollBuilderTbActul.equals(PollBuilderTbExpected), "Mismtch in content");
	}

	@Test
	public void verifyAdminToolsSubTabsPresent() {

		HomePage hm = new HomePage(driver);
		hm.AdminToolsTabClick();

		String presentationsAndDeptManagementTabExpected = "Presentations & Department Management";
		String siteAdminExpected = "Site Admin";
		String mangeUsersExpected = "Manage Users";
		String importDataExpected = "Import Data";
		String downlodAnalyticsExpected = "Download Analytics";
		String downlodVideoExpected = "Download Video";

		String presentationsAndDeptManagementTabActual = hm.presentationsAndDeptManagementTab.getText();
		String siteAdminActual = hm.siteAdminTab.getText();
		String mangeUsersActual = hm.mangeUsersTab.getText();
		String importDataActual = hm.importDataTab.getText();
		String downlodAnalyticsActual = hm.downlodAnalyticsTab.getText();
		String downlodVideoActual = hm.downlodVideoTab.getText();

		Reporter.log("Admin Tools : Presentations & Department Management text : "
				+ hm.presentationsAndDeptManagementTab.getText());
		Reporter.log("Admin Tools: Site Admin text: " + hm.siteAdminTab.getText());
		Reporter.log("Admin Tools : Manage Users text : " + hm.mangeUsersTab.getText());
		Reporter.log("Admin Tools: Import Data text: " + hm.importDataTab.getText());
		Reporter.log("Admin Tools : Download Analytics text : " + hm.downlodAnalyticsTab.getText());
		Reporter.log("Admin Tools: Download Vide text: " + hm.downlodVideoTab.getText());

		assertTrue(presentationsAndDeptManagementTabActual.equals(presentationsAndDeptManagementTabExpected), "Mismtch in content");
		assertTrue(siteAdminActual.equals(siteAdminExpected), "Mismtch in content");
		assertTrue(mangeUsersActual.equals(mangeUsersExpected), "Mismtch in content");
		assertTrue(importDataActual.equals(importDataExpected), "Mismtch in content");
		assertTrue(downlodAnalyticsActual.equals(downlodAnalyticsExpected), "Mismtch in content");
		assertTrue(downlodVideoActual.equals(downlodVideoExpected), "Mismtch in content");
	}
}
