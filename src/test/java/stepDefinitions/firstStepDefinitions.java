//package stepDefinitions;
//
//import java.util.Iterator;
//import java.util.Set;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.testng.Assert;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class firstStepDefinitions {
//
//	public WebDriver driver;
//	public String productName;
//	public String OfferProductName;
//	
//	@Given("User is on GreenCart Landing page")
//	public void user_is_on_green_cart_landing_page() {
//       System.setProperty("webdriver.edge.driver", "D:\\ADriver\\msedgedriver.exe");
//	//	WebDriverManager.edgedriver().setup();
//		driver = new EdgeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
//		
//	}
//	@When("user searched with Shortname {string} and extracted actual name of product")
//	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) {
//	    driver.findElement(By.xpath("//input[@placeholder='Search for Vegetables and Fruits']")).sendKeys(shortName);
//	    productName = driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
//	    System.out.println(productName);
//		}
//	
//	@Then("user searched for {string} shortname in offers page")
//	public void user_searched_for_same_shortname_in_offers_page(String shortName) throws InterruptedException {
//		// driver.findElement(By.xpath("//a[normalize-space()='Top Deals']")).click();
//
//		driver.findElement(By.linkText("Top Deals")).click();
//		Set<String> s1 = driver.getWindowHandles();
//		Iterator<String> i1 = s1.iterator();
//		String parentWindow = i1.next();
//		String childWindow = i1.next();
//		driver.switchTo().window(childWindow);
//		driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
//		Thread.sleep(5000);
//		OfferProductName = driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
//		
//	}
//
//	@And("validate product name in offer page matches with Landing page")
//	public void validate_product_name_matches_with_Landing_page() {
//
//		 Assert.assertEquals(productName, OfferProductName);
//	}
//
//	
//}
