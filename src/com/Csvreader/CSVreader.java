package com.Csvreader;

import java.io.FileReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Library.Reusability;
import Utility.Helper;
import au.com.bytecode.opencsv.CSVReader;

public class CSVreader {
	String Csvpath = "C:\\SeleniumCompletePrograms\\DataDrivenTestingUsingCSVFile\\CSVTestData\\Csv_data1.csv";
	WebDriver driver;

	@BeforeTest
	public void setup() throws Exception {
		driver = Helper.startBrowser("Chrome");
		driver.get("https://only-testing-blog.blogspot.com/2014/05/");
		driver.navigate().refresh();
	}

	@Test
	public void locatorsTestingBlog() throws Exception {
		CSVReader reader = new CSVReader(new FileReader(Csvpath));
		String[] csvCell;
		while ((csvCell = reader.readNext()) != null) {
			String FName = csvCell[0];
			String LName = csvCell[1];
			String Email = csvCell[2];
			String MNumb = csvCell[3];
			String CName = csvCell[4];
			driver.findElement(By.name("FirstName")).sendKeys(FName);
			driver.findElement(By.name("LastName")).sendKeys(LName);
			driver.findElement(By.name("EmailID")).sendKeys(Email);
			driver.findElement(By.name("MobNo")).sendKeys(MNumb);
			driver.findElement(By.name("Company")).sendKeys(CName);
			driver.findElement(By.xpath("//input[@value='Submit']")).click();
			driver.switchTo().alert().accept();
			Reusability.capturedSceenShot(driver, "Step2. Refresh only testing blog application");

		}
		reader.close();
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
