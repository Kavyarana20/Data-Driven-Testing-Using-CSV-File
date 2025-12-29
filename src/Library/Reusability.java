package Library;
import java.io.File;
import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
public class Reusability {
	
	public static void capturedSceenShot(WebDriver driver, String screenShotName) {
		try {
			TakesScreenshot ts=(TakesScreenshot) driver;
	        File source = ts.getScreenshotAs(OutputType.FILE);
	        FileUtils.copyFile(source, new File("./Screenshot/"+ screenShotName + ".png"));
	        System.out.println("captured ScreenShot - By Selenium WebDriver");
	}
		catch(Exception e){
			System.out.println("Exception while capturing screen shot :"+ e.getMessage());
		}
		
			
		}
	public static String getCurrentDate()
	{
		DateFormat customformat= new SimpleDateFormat ("MM_dd_yyyy_HH_mm_ss");
		Date currentdate= new Date();
		return customformat.format(currentdate);
	}
}