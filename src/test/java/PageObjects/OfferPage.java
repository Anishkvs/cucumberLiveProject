package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OfferPage {

	public WebDriver driver;
	 public OfferPage(WebDriver driver) {
		 this.driver = driver;
	 }
		By search = By.xpath("//input[@type='search']");
		By Productname = By.cssSelector("tr td:nth-child(1)");
		By topDeals = By.linkText("Top Deals");

		public void searchItem(String shortName) {
			driver.findElement(search).sendKeys(shortName);
		}
	
		public String getProductName() {
			return driver.findElement(Productname).getText();
		}
		public void SelectTopDeals() {
			driver.findElement(topDeals).click();
		}
	
}
