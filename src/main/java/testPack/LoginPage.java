package testPack;

import java.util.List;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import reusePack.Reusable;

public class LoginPage extends Reusable {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "input[name='userID']")
	WebElement username;
	@FindBy(css = "input[name='password']")
	WebElement password;
	@FindBy(css = ".btn-lg")
	WebElement loginbut;
	@FindBy(css = ".modal-header h4")
	WebElement popup;
	@FindBy(xpath = "(//button[@type='submit'])[2]")
	WebElement loginbutinPopup;
	@FindBy(xpath = "//span[@class='text-white']")
	WebElement logout;
	String BCSOM = "CF22756";
	String Goutham = "CF26957";
	String karthi = "CF27139";
	String BT = "CF22072";
	@FindBy(xpath = "//*[text()='Create Lead']")
	WebElement createLeadBtn;

	public void loginAsRM() throws TimeoutException, InterruptedException {
		// Enter username
		waitForWebElementtoDisplay(username);
		elementToBeClickable(username);
		username.clear();
		username.sendKeys(Goutham);

		// Enter password
		waitForWebElementtoDisplay(password);
		elementToBeClickable(password);
		password.clear();
		password.sendKeys("123456789");

		// Click login
		elementToBeClickable(loginbut);
		loginbut.click();
		// Handle popup only if it appears
		Thread.sleep(1000);
		handleLoginPopup();
		waitForLoaderToDisappear();
		waitForWebElementtoDisplay(createLeadBtn);
		

	}

	public void loginAsBT() throws TimeoutException, InterruptedException {
		waitForWebElementtoDisplay(username);
		elementToBeClickable(username);
		username.clear();
		username.sendKeys(BT);

		// Enter password
		waitForWebElementtoDisplay(password);
		elementToBeClickable(password);
		password.clear();
		password.sendKeys("123456789");

		// Click login
		elementToBeClickable(loginbut);
		loginbut.click();

		// Handle popup only if it appears
		handleLoginPopup();

	}

	@FindBy(xpath = "(//*[@class='text-white'])[1]")
	WebElement empID;
	@FindBy(xpath = "(//*[text()='Sign out'])[1]")
	WebElement signOut;
	@FindBy(xpath = "(//*[text()='Logout'])")
	WebElement log;

	public void logOut() {
		waitForLoaderToDisappear();
		empID.click();
		waitForWebElementtoDisplay(signOut).click();
		waitForWebElementtoDisplay(log).click();

	}

	@FindBy(xpath = "//*[text()='User Reassign']")
	WebElement UserReassign;
	@FindBy(name = "lead_id")
	WebElement leadID;
	@FindBy(name = "assign_to")
	WebElement assign_to;
	@FindBy(name = "reason")
	WebElement comments;
	@FindBy(xpath = "//*[text()='Proceed']")
	WebElement proceed;

	public void loginAsBCSOM(String BTleadID) throws TimeoutException, InterruptedException {
		// Enter username
		waitForWebElementtoDisplay(username);
		elementToBeClickable(username);
		username.clear();
		username.sendKeys(BCSOM);

		// Enter password
		waitForWebElementtoDisplay(password);
		elementToBeClickable(password);
		password.clear();
		password.sendKeys("123456789");

		// Click login
		elementToBeClickable(loginbut);
		loginbut.click();

		// Handle popup only if it appears
		handleLoginPopup();

		waitForLoaderToDisappear();
		empID.click();
		UserReassign.click();
		waitForWebElementtoDisplay(leadID);
		leadID.sendKeys(BTleadID);
		Select s = new Select(assign_to);
		s.selectByValue(karthi);
		comments.sendKeys("None");
		proceed.click();
		waitForLoaderToDisappear();

	}

	private void handleLoginPopup() {
		List<WebElement> popupList = driver.findElements(By.cssSelector(".modal-header h4"));

		if (!popupList.isEmpty()) {
			WebElement popupElement = popupList.get(0);
			if (popupElement.isDisplayed()) {
				waitForWebElementtoDisplay(loginbutinPopup);
				elementToBeClickable(loginbutinPopup);
				loginbutinPopup.click();
			}
		}

	}
}
