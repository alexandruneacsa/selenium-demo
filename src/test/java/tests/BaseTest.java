package tests;

import framework.core.ConfigReader;
import framework.core.DriverFactory;
import framework.core.DriverManager;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {
	
	protected WebDriver driver;
	
	@BeforeEach
	public void setup() {
		
		String browser = ConfigReader.get("browser");
		driver = DriverFactory.createDriver(browser);
		DriverManager.setDriver(driver);
	}
	
	@AfterEach
	public void teardown() {
		
		DriverManager.quitDriver();
	}
}
