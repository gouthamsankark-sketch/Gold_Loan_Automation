package after_Kyc;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import reusePack.Reusable;

public class AdressProff extends Reusable {
	WebDriver driver;

	public AdressProff(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// search lead
	@FindBy(xpath = "//*[@placeholder='Search for the lead ID & mobile no']")
	WebElement search;
	// loader
	@FindBy(xpath = "((//*[@class='table dataTable table-responsive'])/tbody/tr/td/a)[1]")
	WebElement lead_Id;

	// addition details

	@FindBy(xpath = "//*[text()='Enter your address manually']")
	WebElement manual;

	@FindBy(name = "address_line1")
	WebElement Address_Line_1;

	@FindBy(xpath = "//*[@placeholder='Enter Pincode']")
	WebElement Pincode;

	@FindBy(xpath = "//*[text()='Proceed']")
	WebElement proceed;

	@FindBy(name = "address_proof")
	WebElement distance;

	@FindBy(id = "file-1")
	WebElement disProof;

	@FindBy(xpath = "(//*[text()='search'])[2]")
	WebElement searchbtn;
	
	@FindBy(xpath = "//*[text()='No Data Found']")
	WebElement no_data;

	String filePath = "C:\\Users\\cf26957\\.eclipse\\Goldloan-UAT-Automation\\src\\test\\resources\\disproof\\pan.pdf";

	public void searchLead(String leadId) {

	    waitForLoaderToDisappear();

	    waitForWebElementtoDisplay(search).clear();
	    waitForWebElementtoDisplay(search).sendKeys(leadId);

	    waitForLoaderToDisappear();

	    elementToBeClickable(searchbtn).click();

	    waitForLoaderToDisappear();

	    if (isElementDisplayed(lead_Id)) {

	        String id = lead_Id.getText().trim();

	        System.out.println("Lead found: " + id);

	        if (id.equals(leadId)) {
	            elementToBeClickable(lead_Id).click();
	        }

	    } else if (isElementDisplayed(no_data)) {

	        System.out.println("Lead not found: " + leadId);

	    } else {

	        System.out.println("Search result not displayed for lead: " + leadId);
	    }

	    waitForLoaderToDisappear();
	}

	public void adress(String AD, String pin) {

		elementToBeClickable(manual).click();

		waitForWebElementtoDisplay(Address_Line_1).sendKeys(AD);
		waitForWebElementtoDisplay(Pincode).sendKeys(pin);

		elementToBeClickable(proceed).click();
		waitForLoaderToDisappear();

		Select select = new Select(distance);
		select.selectByIndex(1);

		// Don't wait for visibility or scroll to hidden input
		disProof.sendKeys(filePath);

		waitForLoaderToDisappear();

		elementToBeClickable(proceed).click();
		waitForLoaderToDisappear();
	}
	public boolean isElementDisplayed(WebElement element) {

	    try {
	        return new WebDriverWait(driver, Duration.ofSeconds(5))
	                .until(ExpectedConditions.visibilityOf(element))
	                .isDisplayed();

	    } catch (Exception e) {
	        return false;
	    }
	}
}
