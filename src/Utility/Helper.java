package Utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
public class Helper {
	public WebDriver driver;
	
	@Test
	public static WebDriver startBrowser(String browser) {
		
		WebDriver driver = null;
		if (browser.equalsIgnoreCase("Chrome") || browser.equalsIgnoreCase("GC")
				|| browser.equalsIgnoreCase("Google Chrome")) {
			System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompletePrograms\\DataDrivenTestingUsingCSVFile\\Chrome_Browser_jars\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		}
		else if (browser.equalsIgnoreCase("FF") || browser.equalsIgnoreCase("Firefox")
				|| browser.equalsIgnoreCase("Mozila")) {
			System.setProperty("webdriver.gecko.driver", "C:\\SeleniumCompletePrograms\\MouseOverMomentsinSelenium\\Firefox_driver_jars\\geckodriver.exe");
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		}
		else if (browser.equalsIgnoreCase("Edge") || browser.equalsIgnoreCase("EG")
				|| browser.equalsIgnoreCase("Microsoft Edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\SeleniumCompletePrograms\\MouseOverMomentsinSelenium\\Edge_Driver_jars\\msedgedriver.exe");
			driver = new EdgeDriver();
			driver.manage().window().maximize();
		}
		else {
			System.out.println("Sorry we do not support this browser");
		}
		return driver;
	}
	public static void closeBrowser(WebDriver driver) {
		driver.quit();
	}
}