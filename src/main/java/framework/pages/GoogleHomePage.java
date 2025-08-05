package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class GoogleHomePage extends BasePage {
	
	@FindBy(name = "q")
	private WebElement searchBox;
	
	public GoogleHomePage(WebDriver driver) {
		
		super(driver);
	}
	
	public void searchFor(String keyword) {
		
		searchBox.sendKeys(keyword);
		searchBox.submit();
	}
}
