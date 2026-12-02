package after_Kyc;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import reusePack.Reusable;

public class Product_Details extends Reusable {

	private WebDriver driver;
	private WebDriverWait wait;

	public Product_Details(WebDriver driver) {

		super(driver);

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		PageFactory.initElements(driver, this);
	}

	// ============================================================
	// LOCATORS
	// ============================================================

	@FindBy(xpath = "(//*[@class='col-md-3 mb-3']/select)[1]")
	private WebElement repayment;

	@FindBy(xpath = "(//*[@class='col-md-3 mb-3']/select)[2]")
	private WebElement interestType;

	@FindBy(xpath = "(//*[@class='col-md-3 mb-3']/select)[3]")
	private WebElement tenure;

	/*
	 * Scheme popup/card.
	 *
	 * If this locator matches multiple elements in your application, replace it
	 * with the exact locator of the scheme you need.
	 */
	@FindBy(css = ".MuiPaper-root")
	private WebElement scheme;

	/*
	 * IMPORTANT:
	 *
	 * Do not use: //*[@type='submit']
	 *
	 * because it can match the wrong submit button.
	 *
	 * This assumes your button contains the text "Proceed". If your actual button
	 * text is different, change it accordingly.
	 */
	@FindBy(xpath = "//button[@type='submit' and normalize-space()='Proceed']")
	private WebElement proceed;

	@FindBy(css = ".modal-title")
	private WebElement popup;

	@FindBy(css = ".MuiAlert-message.css-127h8j3")
	private WebElement error;

	@FindBy(xpath = "//*[normalize-space()='Continue']")
	private WebElement continueButton;

	// ============================================================
	// BULLET
	// ============================================================

	public void bullet() {

		System.out.println("Starting Bullet product selection...");

		selectProductDetails("Bullet", "Rebate", "9");
	}

	// ============================================================
	// INTEREST ONLY
	// ============================================================

	public void intrest() {

		System.out.println("Starting Interest-only product selection...");

		selectProductDetails("Interest-only", null, "6");
	}

	// ============================================================
	// COMMON PRODUCT SELECTION METHOD
	// ============================================================

	private void selectProductDetails(String repaymentType, String interestTypeValue, String tenureValue) {

		try {

			// ----------------------------------------------------
			// STEP 1 - Wait for page to become ready
			// ----------------------------------------------------

			waitForLoaderToDisappear();

			// ----------------------------------------------------
			// STEP 2 - Select repayment type
			// ----------------------------------------------------

			selectByText(repayment, repaymentType);

			// ----------------------------------------------------
			// STEP 3 - Select interest type if required
			// ----------------------------------------------------

			if (interestTypeValue != null && !interestTypeValue.trim().isEmpty()) {

				selectByText(interestType, interestTypeValue);
			}

			// ----------------------------------------------------
			// STEP 4 - Select tenure
			// ----------------------------------------------------

			selectByText(tenure, tenureValue);

			// ----------------------------------------------------
			// STEP 5 - Wait for API/UI processing
			// ----------------------------------------------------

			waitForLoaderToDisappear();

			// ----------------------------------------------------
			// STEP 6 - Wait for either Scheme or Error
			// ----------------------------------------------------

			String result = waitForSchemeOrError();

			// ----------------------------------------------------
			// ERROR CASE
			// ----------------------------------------------------

			if ("ERROR".equals(result)) {

				printErrorMessage();

				return;
			}

			// ----------------------------------------------------
			// SCHEME CASE
			// ----------------------------------------------------

			if ("SCHEME".equals(result)) {

				System.out.println("Scheme displayed.");

				// Click scheme
				clickScheme();

				// ------------------------------------------------
				// After scheme selection, wait for loader
				// ------------------------------------------------

				waitForLoaderToDisappear();

				// ------------------------------------------------
				// STEP 7 - Wait for Proceed OR Error
				// ------------------------------------------------

				String proceedResult = waitForProceedOrError();

				// ------------------------------------------------
				// ERROR AFTER SCHEME
				// ------------------------------------------------

				if ("ERROR".equals(proceedResult)) {

					printErrorMessage();

					return;
				}

				// ------------------------------------------------
				// PROCEED AVAILABLE
				// ------------------------------------------------

				if ("PROCEED".equals(proceedResult)) {

					System.out.println("Proceed button is clickable.");

					clickProceed();

					// --------------------------------------------
					// STEP 8 - Wait for loader
					// --------------------------------------------

					waitForLoaderToDisappear();

					// --------------------------------------------
					// STEP 9 - Check popup
					// --------------------------------------------

					if (isElementDisplayed(popup, 10)) {

						System.out.println("Product selection completed successfully.");

					} else {

						System.out.println("Proceed clicked, but confirmation popup was not displayed.");
					}
				}
			}

		} catch (Exception e) {

			System.out.println("Product selection failed: " + e.getMessage());

			throw e;
		}
	}

	// ============================================================
	// WAIT FOR SCHEME OR ERROR
	// ============================================================

	private String waitForSchemeOrError() {

		try {

			wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOf(scheme),
					ExpectedConditions.visibilityOf(error)));

			/*
			 * Check error first.
			 *
			 * Sometimes scheme and error elements can both exist in the DOM. We only want
			 * the visible error to take priority.
			 */

			if (isElementDisplayed(error, 1)) {

				return "ERROR";
			}

			if (isElementDisplayed(scheme, 1)) {

				return "SCHEME";
			}

		} catch (TimeoutException e) {

			System.out.println("Neither scheme nor error message appeared.");

			return "NONE";
		}

		return "NONE";
	}

	// ============================================================
	// WAIT FOR PROCEED OR ERROR
	// ============================================================

	private String waitForProceedOrError() {

		try {

			wait.until(ExpectedConditions.or(ExpectedConditions.elementToBeClickable(proceed),
					ExpectedConditions.visibilityOf(error)));

			/*
			 * Error should have priority.
			 */

			if (isElementDisplayed(error, 1)) {

				return "ERROR";
			}

			if (isElementClickable(proceed, 2)) {

				return "PROCEED";
			}

		} catch (TimeoutException e) {

			System.out.println("Proceed button did not become clickable.");

			/*
			 * Check if an error appeared while waiting.
			 */

			if (isElementDisplayed(error, 2)) {

				return "ERROR";
			}

			return "NONE";
		}

		return "NONE";
	}

	// ============================================================
	// CLICK SCHEME
	// ============================================================

	private void clickScheme() {

		try {

			WebElement schemeElement = new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.elementToBeClickable(scheme));

			schemeElement.click();

			System.out.println("Scheme selected.");

		} catch (StaleElementReferenceException e) {

			/*
			 * Page may have refreshed the scheme element. Re-fetch it through PageFactory
			 * and try once again.
			 */

			System.out.println("Scheme element became stale. Retrying...");

			WebElement freshScheme = new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.elementToBeClickable(scheme));

			freshScheme.click();

			System.out.println("Scheme selected after retry.");
		}
	}

	// ============================================================
	// CLICK PROCEED
	// ============================================================

	private void clickProceed() {

		try {

			WebElement proceedElement = new WebDriverWait(driver, Duration.ofSeconds(15))
					.until(ExpectedConditions.elementToBeClickable(proceed));

			proceedElement.click();

			System.out.println("Proceed clicked.");

		} catch (StaleElementReferenceException e) {

			System.out.println("Proceed element became stale. Retrying...");

			WebElement freshProceed = new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.elementToBeClickable(proceed));

			freshProceed.click();

			System.out.println("Proceed clicked after retry.");
		}
	}

	// ============================================================
	// SELECT DROPDOWN VALUE
	// ============================================================

	private void selectByText(WebElement element, String text) {

		WebElement dropdown = new WebDriverWait(driver, Duration.ofSeconds(15))
				.until(ExpectedConditions.elementToBeClickable(element));

		Select select = new Select(dropdown);

		select.selectByContainsVisibleText(text);

		System.out.println("Selected: " + text);
	}

	// ============================================================
	// CHECK ELEMENT DISPLAYED
	// ============================================================

	public boolean isElementDisplayed(WebElement element, int timeoutInSeconds) {

		try {

			WebDriverWait elementWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));

			return elementWait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();

		} catch (TimeoutException | NoSuchElementException | StaleElementReferenceException e) {

			return false;
		}
	}

	// ============================================================
	// CHECK ELEMENT CLICKABLE
	// ============================================================

	private boolean isElementClickable(WebElement element, int timeoutInSeconds) {

		try {

			WebDriverWait elementWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));

			elementWait.until(ExpectedConditions.elementToBeClickable(element));

			return true;

		} catch (TimeoutException | NoSuchElementException | StaleElementReferenceException e) {

			return false;
		}
	}

	// ============================================================
	// PRINT ERROR
	// ============================================================

	private void printErrorMessage() {

		try {

			String message = error.getText().trim();

			if (!message.isEmpty()) {

				System.out.println("Product selection error: " + message);

			} else {

				System.out.println("Product selection failed. Error message is empty.");
			}

		} catch (Exception e) {

			System.out.println("Product selection failed, but error message could not be read.");
		}
	}
}