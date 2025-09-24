package test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import utils.Common;

public class BaseTest {

	//String browser = "chrome";
	//String url = "https://eventtest.noteaffect.com/";
	
	Common common;
	static WebDriver driver;
	
	@Parameters({"browser","url"})
	@BeforeTest
	//@BeforeMethod
	public void beforeTest(@Optional("chrome")String browser, @Optional("https://eventtest.noteaffect.com/")String url){
		// opening the browser and url
		common = new Common();
		common.setUpBrowser(browser, url);
		driver = common.getBrowserDriver();
		common.maximizeWindow();
		common.implicitelyWait();
	}
	
	@AfterTest
	//@AfterMethod
	public void afterTest() {
		// quit the browser
		//common.quitBrowser();
	}
}
