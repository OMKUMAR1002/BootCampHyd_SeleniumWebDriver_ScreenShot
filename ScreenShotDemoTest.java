package ScreenshotsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import library.Reusability;
public class ScreenShotDemoTest {
	 WebDriver driver;
		@Test
		public void Setup()  {
			driver = new ChromeDriver();
			driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
			driver.manage().window().maximize();
			Reusability.capturedScreenShot(driver, "A. Launch Application - TakeScreenShot");
			driver.findElement(By.id("username")).sendKeys("student");
			driver.findElement(By.id("password")).sendKeys("Password123");
		
			driver.findElement(By.xpath("//button[@id='submit']")).click();
			Reusability.capturedScreenShot(driver, "B.Click Sign In Button - TakeScreenShot");
			
			driver.quit();
			
	}
}
