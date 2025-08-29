package test;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

import pom.HomePage;
import pom.pollBuilderPage;
import utils.Common;

public class pollBuilderTest extends BaseTest {
	
	@Test
	public void clickOnPollBuilder() {

		pollBuilderPage pm = new pollBuilderPage(driver);
		pm.pollBuilderClick();
	}

	@Test
	public void pageURLValidation() {

		String expectedPageURL = "https://eventtest.noteaffect.com/app/instructor/questions";
		String actulPageURL = driver.getCurrentUrl();

		Reporter.log("Expected PageHeading : " + expectedPageURL);
		Reporter.log("Actual Page Heading : " + actulPageURL);

		assertTrue(expectedPageURL.equals(actulPageURL), "Title Mismtch");
	}

	@Test
	public void pageHeaderTest() {

		pollBuilderPage pb = new pollBuilderPage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfAllElements(pb.pageHeading));
		
		String expectedHeading = "Poll Builder";
		String actualHeading = pb.pageHeading.getText();

		Reporter.log("Expected Heading : " + expectedHeading);
		Reporter.log("Actual Heading : " + actualHeading);

		assertTrue(expectedHeading.equals(actualHeading), "Title Mismtch");
	}

	@Test
	public void addNewQuestionTxt() {

		pollBuilderPage pb = new pollBuilderPage(driver);

		String expectedText = "Add new questions";
		String actualText = pb.pageText.getText();

		Reporter.log("Expected Heading : " + expectedText);
		Reporter.log("Actual Heading : " + actualText);

		assertTrue(expectedText.equals(actualText), "Title Mismtch");
	}

	@Test
	public void addNewQuestionsBtn() {

		pollBuilderPage pb = new pollBuilderPage(driver);

		String expectedBtn = "Add new question";
		String actualBtn = pb.addQuestionBtn.getText();

		Reporter.log("Expected Heading : " + expectedBtn);
		Reporter.log("Actual Heading : " + actualBtn);

		assertTrue(expectedBtn.equals(actualBtn), "Title Mismtch");
	}
	
	@Test
	public void clickAddNewButton() {
		
		pollBuilderPage pb = new pollBuilderPage(driver);
		pb.addQuestionBtnClick();
		
		//String window = driver.getWindowHandle();
		Set<String> window = driver.getWindowHandles();

		// Print each window handle
        for (String handle : window) {
            System.out.println("Window Handle: " + handle);
        }
	}
	
	@Test
	public void createRatingQuestion() {
		
		pollBuilderPage pb = new pollBuilderPage(driver);
		pb.createRatingQuestion();
			
	}
	
	
}
