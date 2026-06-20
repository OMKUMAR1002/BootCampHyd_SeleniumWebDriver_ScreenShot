package library;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Reusability {

	public static void capturedScreenShot(WebDriver driver,String screenShotName) {
		
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File("./Screenshots/"+screenShotName+".png"));
			System.out.println("Captured Screenshot - By Selenium WebDriver");
		} catch (IOException e) {
			System.out.println("Exception While Taking Screen Shot"+e.getMessage());
			e.printStackTrace();
		}
	}
	
}
