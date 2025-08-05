package tests;

import framework.pages.GoogleHomePage;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GoogleSearchTest extends BaseTest {
	
	@Test
	@DisplayName("User searches for 'Selenium WebDriver' and sees relevant results")
	public void whenUserSearchesForSelenium_thenRelevantResultsShouldBeDisplayed() {
		
		driver.get("https://www.google.com");
		var google = new GoogleHomePage(driver);
		google.searchFor("Selenium WebDriver");
		
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.titleContains("Selenium"));
		
		var title = driver.getTitle();
		assertTrue(title.toLowerCase().contains("selenium"), "Page title should contain 'selenium'");
		assertTrue(driver.getCurrentUrl().contains("search"), "URL should indicate a search results page");
	}
	
	@Test
	@DisplayName("User searches for 'JUnit 5 tutorials' and gets proper suggestions")
	public void whenUserSearchesForJUnit_thenTitleShouldReflectSearch() {
		
		driver.get("https://www.google.com");
		var google = new GoogleHomePage(driver);
		google.searchFor("JUnit 5 tutorials");
		
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.titleContains("JUnit"));
		
		var title = driver.getTitle();
		assertTrue(title.toLowerCase().contains("junit"), "Page title should contain 'junit'");
	}
	
	@Test
	@DisplayName("User searches for 'Java programming language' successfully")
	public void whenUserSearchesForJava_thenJavaResultsShouldBeShown() {
		
		driver.get("https://www.google.com");
		var google = new GoogleHomePage(driver);
		google.searchFor("Java programming language");
		
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.titleContains("Java"));
		
		var title = driver.getTitle();
		assertTrue(title.toLowerCase().contains("java"), "Page title should contain 'java'");
	}
	
	@Test
	@DisplayName("User searches for 'Macbook Air M3' and gets product results")
	public void whenUserSearchesForMacbook_thenAppleProductResultsShouldBeDisplayed() {
		
		driver.get("https://www.google.com");
		var google = new GoogleHomePage(driver);
		google.searchFor("Macbook Air M3");
		
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.titleContains("Macbook"));
		
		var title = driver.getTitle();
		assertTrue(title.toLowerCase().contains("macbook"), "Page title should contain 'macbook'");
	}
}
