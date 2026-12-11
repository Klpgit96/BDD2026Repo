package pageObject;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.*;


public class AutomationtestingPOM {

	public WebDriver driver;
     
	public AutomationtestingPOM(WebDriver ldriver) {
		driver = ldriver;
		PageFactory.initElements(ldriver, this);
		// base = new BaseClass(driver);
		// wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	@FindBy(xpath = "//a[contains(@href,'Register')]")
	WebElement Register;
	@FindBy(xpath = "//input[starts-with(@placeholder,'First')]")
	WebElement fname;
	@FindBy(xpath = "//input[contains(@placeholder,'Last')]")
	WebElement Lname;
	@FindBy(xpath = "//textarea[starts-with(@class,'form-control ng-pristine ng-')]")
	WebElement addres;
	@FindBy(xpath = "//input[contains(@class,\"form-control ng-pristine ng-untouched ng-valid-em\")]")
	WebElement email;
	@FindBy(xpath = "//input[starts-with(@class,\"form-control ng-pristine ng-untouched ng-invalid ng-inv\") and @type=\"tel\"]")
	WebElement phone;
	@FindBy(xpath = "//input[contains(@class,'ng-pristine ng-untouched ng-invalid') and @value=\"Male\"]")
	WebElement gender;
	@FindBy(xpath = "//input[contains(@value,\"Cric\")]")
	WebElement hobbies;
	@FindBy(xpath = "//div[starts-with(@class,'ui-autocomplete-multiselect ui-state')]")
	WebElement language;
	@FindBy(xpath = "//select[contains(@class,'form-control ng-pristine ng-untouched n') and @id=\"Skills\"]")
	WebElement skils;
	@FindBy(xpath = "//a[starts-with(text(),'Eng')]")
	WebElement eng;
	@FindBy(xpath = "//a[starts-with(text(),'Esto')]")
	WebElement Esto;

	public void clickonRegister_Hyperlink() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(Register));
		Register.click();
	}

	public void Fill_Register_Form() {
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.visibilityOf(hobbies));
		fname.sendKeys("fname");
		Lname.sendKeys("Lname");
		addres.sendKeys("pune");
		email.sendKeys("lpyayya34@gmail.com");
		phone.sendKeys("9182736450");
		gender.click();
		jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", hobbies);
		hobbies.click();
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait1.until(ExpectedConditions.visibilityOf(language));
		jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", language);
		language.click();
		eng.click();
		Esto.click();
		jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", skils);
		Select skil = new Select(skils);
		skil.selectByIndex(2);

	}

}
