package framework.core;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtil {
	
	public static void takeScreenshot(WebDriver driver, String filePath) {
		
		var src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		var dest = new File(filePath);
		try {
			Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}
