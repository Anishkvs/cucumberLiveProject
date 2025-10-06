package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {

	public WebDriver driver;
	
	 public LandingPage(WebDriver driver) {
		 this.driver = driver;
	 }
		By search = By.xpath("//input[@placeholder='Search for Vegetables and Fruits']");
		By Productname = By.cssSelector("h4.product-name");
		
		public void searchItem(String shortName) {
			driver.findElement(search).sendKeys(shortName);
		}
	
		public String getProductName() {
			return driver.findElement(Productname).getText();
		}
	
}
