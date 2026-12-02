package testPack;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import reusePack.Reusable;

public class DashBoardPack extends Reusable {

	WebDriver driver;

	public DashBoardPack(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// ---------------- LOCATORS ----------------

	@FindBy(xpath = "//button[contains(@class,'MuiButtonBase-root')]")
	List<WebElement> leadsTabs;

	@FindBy(xpath = "//a[text()='Next']")
	WebElement nextButton;

	@FindBy(css = ".modal-header h4")
	WebElement popup;
	@FindBy(xpath = "(//input[@name='customer_name'])[2]")
	WebElement cusName;

	@FindBy(xpath = "//*[@placeholder='Enter mobile number']")
	WebElement mobNum;

	@FindBy(name = "lead_source")
	WebElement leadSource;

	@FindBy(xpath = "//*[text()='Send OTP']")
	WebElement sendOTP;

	@FindBy(xpath = "//*[text()='Please Enter OTP']")
	WebElement enterOTPpage;

	@FindBy(xpath = "//*[text()='Enter The Customer Details']")
	WebElement customerDetails;

	@FindBy(css = ".p-inputotp-input")
	WebElement enterOTP;

	@FindBy(xpath = "//*[text()='Verify OTP']")
	WebElement verifyOTP;

	@FindBy(className = "LeadCreate_leadId__GEbTk")
	WebElement leadID;

	@FindBy(xpath = "//*[text()='Continue']")
	WebElement Continue;
	@FindBy(xpath = "//*[text()='Continue']")
	WebElement Continue_1;

	@FindBy(className = "welcome-popup")
	WebElement welcomePopup;

	@FindBy(className = "close-icon")
	WebElement welcomePopupClose;

	@FindBy(xpath = "//*[text()='Create Lead']")
	WebElement createLeadBtn;

	@FindBy(xpath = "//*[text()='Assign']")
	WebElement assignBtn;

	@FindBy(xpath = "//input[contains(@name,'pan') or contains(@id,'pan') or contains(@placeholder,'PAN')]")
	WebElement enterPan;

	@FindBy(css = ".link-verify")
	WebElement verifyPanBtn;

	@FindBy(css = ".fw-medium")
	List<WebElement> panDetails;

	@FindBy(xpath = "(//button[@type='button'])[4]")
	WebElement confirmPan;

	@FindBy(css = "svg.MuiSvgIcon-root.MuiSvgIcon-fontSizeMedium.css-q7mezt")
	WebElement popupClose;
	String branchTab = "BRANCH LEAD";

	@FindBy(xpath = "//*[text()='Mobile Number already exists']")
	WebElement numberExist;

	@FindBy(xpath = "//*[@placeholder='Enter the PAN number']")
	WebElement enterPan_1;

	// ---------------- CREATE LEAD ----------------

	public String createBranchLead(String name, String number) throws InterruptedException {

		waitForLoaderToDisappear();
		closePopup();

		// -------------------------------------------------
		// 1. Click Create Lead
		// -------------------------------------------------
		elementToBeClickable(createLeadBtn).click();

		// -------------------------------------------------
		// 2. Enter customer details
		// -------------------------------------------------
		elementToBeClickable(cusName).sendKeys(name);
		elementToBeClickable(mobNum).sendKeys(number);

		// -------------------------------------------------
		// 3. Select Lead Source
		// -------------------------------------------------
		Select selectLeadSource = new Select(leadSource);
		selectLeadSource.selectByIndex(2);

		// -------------------------------------------------
		// 4. Send OTP
		// -------------------------------------------------
		elementToBeClickable(sendOTP).click();

		waitForLoaderToDisappear();

		// -------------------------------------------------
		// 5. Check application response
		// -------------------------------------------------
		if (isExistingLeadMessageDisplayed()) {

			// ---------------------------------------------
			// RERUN SCENARIO
			// Lead already exists for this mobile number
			// ---------------------------------------------
			System.out.println("Lead already exists for mobile number: " + number);

			System.out.println("Existing lead flow detected. Clicking Continue.");

			elementToBeClickable(Continue_1).click();

			waitForLoaderToDisappear();

			// No new Lead ID is created in this run
			return null;
		}

		// -------------------------------------------------
		// 6. NEW LEAD SCENARIO
		// -------------------------------------------------
		createNewLeadWithOTP();

		// -------------------------------------------------
		// 7. Capture newly created Lead ID
		// -------------------------------------------------
		String createdLead = leadID.getText().trim();

		System.out.println("Lead Created: " + createdLead);

		// -------------------------------------------------
		// 8. Click Continue
		// -------------------------------------------------
		waitForLoaderToDisappear();
		elementToBeClickable(Continue).click();

		waitForLoaderToDisappear();
		waitForWebElementtoDisplay(enterPan_1);

		return createdLead;
	}

	public void closePopup() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

			WebElement close = wait.until(ExpectedConditions.elementToBeClickable(popupClose));

			close.click();

			System.out.println("Popup closed successfully");

		} catch (Exception e) {
			System.out.println("Popup not displayed");
		}
	}

	private void createNewLeadWithOTP() throws InterruptedException {

		waitForWebElementtoDisplay(enterOTPpage);

		elementToBeClickable(enterOTP).sendKeys("123456");

		elementToBeClickable(verifyOTP).click();

		waitForWebElementtoDisplay(leadID);
	}

	private boolean isExistingLeadMessageDisplayed() {

		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

			return wait.until(driver -> {

				List<WebElement> existingLead = driver.findElements(
						org.openqa.selenium.By.xpath("//*[normalize-space()='Mobile Number already exists']"));

				List<WebElement> otpPage = driver
						.findElements(org.openqa.selenium.By.xpath("//*[normalize-space()='Please Enter OTP']"));

				// Existing lead message appeared
				if (!existingLead.isEmpty() && existingLead.get(0).isDisplayed()) {
					return true;
				}

				// OTP page appeared -> new lead flow
				if (!otpPage.isEmpty() && otpPage.get(0).isDisplayed()) {
					return false;
				}

				// Neither appeared yet -> keep waiting
				return null;
			});

		} catch (Exception e) {

			System.out.println("Could not determine lead creation response: " + e.getMessage());

			return false;
		}
	}

}