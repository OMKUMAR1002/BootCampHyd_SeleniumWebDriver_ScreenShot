package com.screenshot.test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScreenShotDemo {

	 WebDriver driver;
		@BeforeTest
		public void Setup() {
			driver = new ChromeDriver();
			driver.navigate().to("https://only-testing-blog.blogspot.com/2014/05/form.html");
			driver.manage().window().maximize();
			
	}
		@Test
		public void ScreenShotTest() throws IOException {
			File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File("./Screenshots/Homepage.png"));
			driver.quit();
		}
	
	
}
