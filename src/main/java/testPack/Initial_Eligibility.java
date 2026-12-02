package testPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusePack.Reusable;

public class Initial_Eligibility extends Reusable {

	WebDriver driver;

	public Initial_Eligibility(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[text()='Select']")
	WebElement language;

	@FindBy(xpath = "//*[text()='English']")
	WebElement eng;

	@FindBy(name = "gold_weight")
	WebElement gram;

	@FindBy(xpath = "//*[text()='Calculate']")
	WebElement cal;

	@FindBy(xpath = "(//*[@class='d-block pt-1 fs-3 fw-bold'])[1]")
	WebElement Min;

	@FindBy(xpath = "(//*[@class='d-block pt-1 fs-3 fw-bold'])[2]")
	WebElement Max;

	@FindBy(name = "soft_offer_consent")
	WebElement ckbox;

	@FindBy(xpath = "//*[text()='Apply']")
	WebElement applybtn;

	@FindBy(xpath = "(//*[text()='home'])[1]")
	WebElement home;

	public void Eligibility(String Grams) throws InterruptedException {

		waitForWebElementtoDisplay(language).click();
		waitForWebElementtoDisplay(eng).click();
		elementToBeClickable(gram);
		gram.sendKeys(Grams);
		elementToBeClickable(cal).click();
		waitForLoaderToDisappear();
		// System.out.println("Min amt: " + waitForWebElementtoDisplay(Min).getText());
		// System.out.println("Max amt: " + waitForWebElementtoDisplay(Max).getText());
		ckbox.click();
		elementToBeClickable(applybtn).click();
		waitForLoaderToDisappear();
		elementToBeClickable(home).click();

	}

}
