package steps;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import pageObject.Sapian_obj;

public class SapianSteps {

	public WebDriver driver;
	public Sapian_obj obj;
	@Given("user launch firefox browser")
	public void user_launch_firefox_browser() {
	   driver=new EdgeDriver();
	   driver.manage().window().maximize();
	   obj = new Sapian_obj(driver);
		
	}

	@When("user entar an sapiens url {string}")
	public void user_entar_an_sapiens_url(String sapianUrl) {
	   driver.get(sapianUrl);
	   obj.acceptAllCookies();
		
	}
	
	@When("click on contact US button")
	public void click_on_contact_us_button() {
	    obj.clickonContactUS();
	}

	@Then("user should be navigate to contact us page url {string}")
	public void user_should_be_navigate_to_contact_us_page_url(String expurl) {
		obj.acceptAllCookies();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.urlContains(expurl));
	    String acturl=driver.getCurrentUrl();
	    System.out.println("contact us url : "+acturl);
	    Assert.assertEquals(expurl, acturl);
		
	}

	@Then("fill contact sales form")
	public void fill_contact_sales_form() throws InterruptedException {
	  obj.enterfname();
	  obj.enterlname();
	  obj.enteremail();
	  obj.entercompanyName();
	  obj.selectCountry();
	  obj.enterPhoneNumber();
	  obj.selecttopicOfInterest();
	  obj.selectHowdoyouhearAbout();
	  obj.enterContactUsDescription();
	  obj.clickonIagree();
		
	}

	@When("submit contact sales form")
	public void submit_contact_sales_form() {
	 obj.clickonSubmit();
		
	}

	@Then("user Select a day and time to schedule a meeting.")
	public void user_select_a_day_and_time_to_schedule_a_meeting() {
	    System.out.println("selectdate and time");
		
	}

	@Then("close firefox browser")
	public void close_firefox_browser() {
	   driver.close();
	   driver.quit();
		
	}



	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
