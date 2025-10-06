package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.testng.Assert;

import PageObjects.OfferPage;
import PageObjects.PageObjectManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import utils.TextContextSetup;

public class OfferPageStepDefinitions {
	PageObjectManager pom;
	TextContextSetup tcs;
	public OfferPageStepDefinitions(TextContextSetup tcs)
	{
		this.tcs=tcs;
	}
	@Then("user searched for {string} shortname in offers page")
	public void user_searched_for_same_shortname_in_offers_page(String shortName) throws InterruptedException {

		switchToOffersPage();
		
		OfferPage offerPage = new OfferPage(tcs.driver);
		offerPage.searchItem(shortName);
		Thread.sleep(5000);
		tcs.OfferProductName = offerPage.getProductName();

	}
	
	public void switchToOffersPage() {
		pom = new PageObjectManager(tcs.driver);
		pom.getLandingPage();
		OfferPage offerPage = new OfferPage(tcs.driver);
		offerPage.SelectTopDeals();
		Set<String> s1 = tcs.driver.getWindowHandles();
		Iterator<String> i1 = s1.iterator();
		String parentWindow = i1.next();
		String childWindow = i1.next();
		tcs.driver.switchTo().window(childWindow);
	}

	@And("validate product name in offer page matches with Landing page")
	public void validate_product_name_matches_with_Landing_page() {
	Assert.assertEquals(tcs.productName, tcs.OfferProductName);
	tcs.driver.quit();

	}

}
