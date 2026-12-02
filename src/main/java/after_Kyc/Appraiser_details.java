package after_Kyc;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import reusePack.Reusable;

public class Appraiser_details extends Reusable {
	WebDriver driver;

	public Appraiser_details(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
