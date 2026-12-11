package pageObject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import basepackage.BaseClass;

public class Sapian_obj {

	public WebDriver driver;
	public BaseClass base;
	public WebDriverWait wait;

	public Sapian_obj(WebDriver ldriver) {
		driver = ldriver;
		PageFactory.initElements(ldriver, this);
		//base = new BaseClass(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	@FindBy(xpath = "(//span[text()=\"Contact Us\" and @class=\"btn-secondary__text\"])[1]")
	public WebElement contctUS;

	@FindBy(xpath = "//input[contains(@id,\"firstname-73f5f863-\")]")
	public WebElement fname;

	@FindBy(xpath = "//input[starts-with(@id,\"lastname-73f\")]")
	public WebElement lname;

	@FindBy(id = "email-73f5f863-8d16-489d-81a2-3f94fa841f14")
	public WebElement email;

	@FindBy(xpath = "//select[@id=\"country__c-73f5f863-8d16-489d-81a2-3f94fa841f14\"]")
	public WebElement selcountry;

	@FindBy(xpath = "//select[@id=\"f__toi_for_demo_form-73f5f863-8d16-489d-81a2-3f94fa841f14\"]")
	public WebElement topicOfInterest;

	@FindBy(xpath = "//select[@id=\"what_best_describes_you-73f5f863-8d16-489d-81a2-3f94fa841f14\"]")
	public WebElement whtbestDescribeYou;

	@FindBy(xpath = "//textarea[@id=\"contact_us_description__c-73f5f863-8d16-489d-81a2-3f94fa841f14\"]")
	public WebElement cntactDescription;

	@FindBy(xpath = "//input[@id=\"communications_opt_in__c-73f5f863-8d16-489d-81a2-3f94fa841f14\"]")
	public WebElement Iagree;

	@FindBy(xpath = "(//input[@value=\"Submit\"])[1]")
	public WebElement submitt;

	@FindBy(xpath = "//input[starts-with(@id,\"company-73f\")]")
	public WebElement company;

	@FindBy(xpath = "(//input[@name=\"phone\"])[1]")
	public WebElement phone;

	@FindBy(xpath = "//select[@id=\"how_did_you_hear_about_us-73f5f863-8d16-489d-81a2-3f94fa841f14\"]")
	public WebElement hearabout;

	 @FindBy(xpath="//button[@id=\"CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll\"]")
	 public WebElement acceptAllCookies;

	 public void acceptAllCookies() {
		 wait.until(ExpectedConditions.elementToBeClickable(acceptAllCookies));
		 acceptAllCookies.click();
	 }
	 
	 
	public void enteremail() {
		wait.until(ExpectedConditions.elementToBeClickable(email));
		email.sendKeys("email123@infosys.com");
	}

	public void enterlname() {
		wait.until(ExpectedConditions.elementToBeClickable(lname));
		lname.sendKeys("lname");
	}

	public void enterfname() {
		wait.until(ExpectedConditions.elementToBeClickable(fname));
		fname.sendKeys("fname");
	}

	public void selectHowdoyouhearAbout() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(hearabout));
		Select hrhr = new Select(hearabout);
		for (int i = 0; i <= 10; i++) {
			hrhr.selectByIndex(i);
			Thread.sleep(300);
		}

	}

	public void entercompanyName() {
		wait.until(ExpectedConditions.elementToBeClickable(company));
		company.sendKeys("Infosys");
	}

	public void enterPhoneNumber() {
		wait.until(ExpectedConditions.elementToBeClickable(phone));
		phone.sendKeys("9182736455");
	}

	public void clickonSubmit() {
		wait.until(ExpectedConditions.elementToBeClickable(submitt));
		submitt.click();
	}

	public void clickonIagree() {
		wait.until(ExpectedConditions.elementToBeClickable(Iagree));
		Iagree.click();
	}

	public void enterContactUsDescription() {
		wait.until(ExpectedConditions.elementToBeClickable(cntactDescription));

		cntactDescription.sendKeys("cntactDescription");
	}

	public void select_whtbestDescribeYou() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(whtbestDescribeYou));
		Select intrest = new Select(whtbestDescribeYou);
		for (int i = 0; i <= 12; i++) {
			intrest.selectByIndex(i);
			Thread.sleep(300);
		}
	}

	public void selecttopicOfInterest() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(topicOfInterest));
		Select intrest = new Select(topicOfInterest);
		for (int i = 0; i <= 4; i++) {
			intrest.selectByIndex(i);
			Thread.sleep(300);
		}

	}

	public void clickonContactUS() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(contctUS));
		contctUS.click();
	}

	public void selectCountry() {
		wait.until(ExpectedConditions.elementToBeClickable(selcountry));
		Select country = new Select(selcountry);
		List<WebElement> ele = country.getAllSelectedOptions();
		int size = ele.size();
		for (int i = 0; i <= size - 1; i++) {
			country.selectByIndex(i);
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}
