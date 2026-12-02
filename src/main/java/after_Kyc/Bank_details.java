package after_Kyc;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import reusePack.Reusable;

public class Bank_details extends Reusable {

	WebDriver driver;

	public Bank_details(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[text()='Add Bank']")
	WebElement add_bank;
	@FindBy(css = ".form-select.null")
	WebElement Account_type;
	@FindBy(name = "account_number")
	WebElement Account_number;
	@FindBy(name = "re_enter_account_number")
	WebElement Re_enter;
	@FindBy(name = "IFSC_code")
	WebElement IFSC_code;
	@FindBy(name = "bank_name")
	WebElement bank_name;
	@FindBy(xpath = "//*[text()='Save']")
	WebElement savebtn;
	@FindBy(xpath = "//*[text()='Proceed']")
	WebElement proceed;
	@FindBy(css = "span.MuiRadio-root")
	WebElement radioButton;
	@FindBy(xpath = "//*[text()='Bank Details Verification']")
	WebElement Bank_Details_Verification;
	@FindBy(xpath = "//*[text()='Account Verified Successfully']")
	WebElement Account_Verified_Successfully;
	@FindBy(name = "chola_consent")
	WebElement chola_consent;
	@FindBy(name = "employee_declaration")
	WebElement employee_declaration_1;
	@FindBy(xpath = "//*[text()='Submit Application']")
	WebElement Sub_application;
	@FindBy(xpath = "(//*[@class='MuiTypography-root MuiTypography-body1 leftSideCard_value__qK-fQ css-5so8i8'])[4]")
	WebElement Customer;
	
	

	public void Bank_Account() throws InterruptedException {
		waitForLoaderToDisappear();
		String cusType = Customer.getText().trim();
		if (cusType.equalsIgnoreCase("NEW")) {
			waitForWebElementtoDisplay(add_bank).click();
			Select s = new Select(Account_type);
			s.selectByContainsVisibleText("Savings");
			Account_number.sendKeys("447701500020");
			Re_enter.sendKeys("447701500020");
			IFSC_code.sendKeys("icic0004477");
			waitForValueToBePopulated(bank_name);

			// String name = bank_name.getAttribute("value");

			// System.out.println("Fetched Bank Name: " + name);

			elementToBeClickable(savebtn).click();
			System.out.println("Radio count: " + driver.findElements(By.cssSelector("span.MuiRadio-root")).size());

			elementToBeClickable(radioButton).click();

			elementToBeClickable(proceed).click();

			waitForLoaderToDisappear();
		} else if (cusType.equalsIgnoreCase("EXISTING")){

		//	System.out.println("Radio count: " + driver.findElements(By.cssSelector("span.MuiRadio-root")).size());

			elementToBeClickable(radioButton).click();

			elementToBeClickable(proceed).click();

			waitForLoaderToDisappear();

		}else {
			System.out.println("unablke to verify Customer type");
		}

	}

	public void account_verification() {
		waitForWebElementtoDisplay(Bank_Details_Verification);
		System.out.println(Account_Verified_Successfully.getText());
		elementToBeClickable(proceed).click();
		waitForLoaderToDisappear();
		
		waitForWebElementtoDisplay(employee_declaration_1);
	}

	public void Employee_Declaration() {
		waitForLoaderToDisappear();
		scrollToElement(chola_consent);
		elementToBeClickable(chola_consent).click();
		employee_declaration_1.click();
		elementToBeClickable(Sub_application).click();
	}

	public void waitForValueToBePopulated(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait.until(driver -> {
			String value = element.getAttribute("value");
			return value != null && !value.trim().isEmpty();
		});
	}
}
