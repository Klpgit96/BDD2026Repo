package steps;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.apache.logging.log4j.*;
import basepackage.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObject.AutomationtestingPOM;

public class AutomationtestingSteps  {

	public WebDriver driver;
	public AutomationtestingPOM pom;
	public static final Logger log = LogManager.getLogger(AutomationtestingSteps.class);
	@Given("user launch automationtesting browser")
	public void user_launch_automationtesting_browser() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		pom = new AutomationtestingPOM(driver);
		log.info("user launched automationtesting browser successfully");

	}

	@When("user enter an automationtesting url {string}")
	public void user_enter_an_automationtesting_url(String autourl) {
		driver.get(autourl);
		log.info("user entered an automationtesting url: ");
	}

	@When("click on Register hyperlink in header")
	public void click_on_register_hyperlink_in_header() {
		pom.clickonRegister_Hyperlink();
		log.info("successfully clicked on Register hyperlink in header");
	}

	@When("fill required field of register form")
	public void fill_required_field_of_register_form() {
		pom.Fill_Register_Form();
		log.info("Successfully filled required field of register form");
	}

	@Then("click on submit button to submit application")
	public void click_on_submit_button_to_submit_application() {
		System.out.println("clicked_on_submit_button_to_submit_application");
		log.info("succesfully clicked on submit button to submit application");
	}

	@Then("close automationtesting browser")
	public void close_automationtesting_browser() {
		driver.close();
		log.info("successfully closed automationtesting browser");
		driver.quit();
		log.info("============================================================================");
	}

}
