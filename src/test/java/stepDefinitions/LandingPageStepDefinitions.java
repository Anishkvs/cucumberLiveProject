package stepDefinitions;

import org.openqa.selenium.edge.EdgeDriver;
import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utils.TextContextSetup;

public class LandingPageStepDefinitions {

//	public WebDriver driver;
//	public String productName;
//	public String OfferProductName;
	public TextContextSetup tcs;
	
	public LandingPageStepDefinitions(TextContextSetup tcs)
	{
		this.tcs=tcs;
	}
	@Given("User is on GreenCart Landing page")
	public void user_is_on_green_cart_landing_page() {
       System.setProperty("webdriver.edge.driver", "D:\\ADriver\\msedgedriver.exe");
	//	WebDriverManager.edgedriver().setup();
		tcs.driver = new EdgeDriver();
		tcs.driver.manage().window().maximize();
		tcs.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
	}
	@When("user searched with Shortname {string} and extracted actual name of product")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) {
      	LandingPage landingPage = new LandingPage(tcs.driver);
      	landingPage.searchItem(shortName);
	//	tcs.driver.findElement(By.xpath("//input[@placeholder='Search for Vegetables and Fruits']")).sendKeys(shortName);
	
      	tcs.productName = landingPage.getProductName().split("-")[0].trim();
//		tcs.productName = tcs.driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();

		System.out.println(tcs.productName);
		}
	
		
	
}
