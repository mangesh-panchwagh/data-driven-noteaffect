package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Common {

	private WebDriver driver;

	public void setUpBrowser(String browser, String url) {

		if (browser.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver();
		else if (browser.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		else if (browser.equalsIgnoreCase("edge"))
			driver = new EdgeDriver();
		else {
			System.out.println("Valid browser wa nor provided. Hence quiting.");
			System.exit(0);
		}

		if (url != " ")
			driver.get(url);
		else
			driver.get("about:blank");
	}

	public WebDriver getBrowserDriver() {
		return driver;
	}

	public void closeTab() {
		driver.close();
	}

	public void quitBrowser() {
		driver.quit();
	}
	
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}
	
	public void implicitelyWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	}
}
