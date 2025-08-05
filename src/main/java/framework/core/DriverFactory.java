package framework.core;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverFactory {
	
	public static WebDriver createDriver(String browser) {
		
		WebDriver driver;
		
		switch(browser.toLowerCase()) {
			case "edge":
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				break;
			case "safari":
				driver = new SafariDriver();
				break;
			default:
				throw new IllegalArgumentException("Browser necunoscut: " + browser);
		}
		
		driver.manage().window().maximize();
		return driver;
	}
}
