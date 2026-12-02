package testPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusePack.Reusable;

public class PanVerify extends Reusable {

	WebDriver driver;

	public PanVerify(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[@placeholder='Enter the PAN number']")
	WebElement enterPan;
	
	@FindBy(xpath = "//*[text()='Verify']")
	WebElement Verifybtn;

	@FindBy(xpath = "//*[text()='Confirm']")
	WebElement ConfirmBtn;
	
	@FindBy(xpath = "//*[text()='Select']")
	WebElement language;
	
	public void EnterPanDetails(String pan) {
		
		enterPan.sendKeys(pan);
		elementToBeClickable(Verifybtn).click();
		elementToBeClickable(ConfirmBtn).click();
		waitForLoaderToDisappear();
		waitForWebElementtoDisplay(language);

	}

}
