package after_Kyc;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import reusePack.Reusable;

public class Additional_details extends Reusable {

	private WebDriver driver;

	private static final String FILE_PATH = "C:\\Users\\cf26957\\.eclipse\\Goldloan-UAT-Automation"
			+ "\\src\\test\\resources\\disproof\\pan.pdf";

	// Input date format
	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

	// Used for month/year comparison
	private static final DateTimeFormatter MONTH_YEAR_FORMAT = DateTimeFormatter.ofPattern("MMM yyyy", Locale.ENGLISH);

	// Application date picker header format
	private static final DateTimeFormatter HEADER_DATE_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy",
			Locale.ENGLISH);

	public Additional_details(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// ============================================================
	// CONSUMPTION LOAN
	// ============================================================

	@FindBy(xpath = "(//*[contains(@class,'MuiButtonBase-root')])[1]")
	private WebElement consuption_loan;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and contains(@class,'null')])[1]")
	private WebElement Profession;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and contains(@class,'null')])[2]")
	private WebElement Marital_Status;

	@FindBy(name = "monthly_income")
	private WebElement Monthly_Income;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and not(contains(@class,'null'))])[1]")
	private WebElement Differently_Abled;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and not(contains(@class,'null'))])[3]")
	private WebElement Type_of_Residence;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and not(contains(@class,'null'))])[4]")
	private WebElement Loan_Purpose;

	@FindBy(name = "nominee_name")
	private WebElement Nominee_name;

	@FindBy(name = "nominee_contact_number")
	private WebElement nominee_contact_number;

	@FindBy(name = "nominee_dob")
	private WebElement nomineeDob;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and not(contains(@class,'null'))])[5]")
	private WebElement Nominee_Relationship;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and not(contains(@class,'null'))])[6]")
	private WebElement Relative_of_Employee;

	@FindBy(css = ".btn-primary")
	private WebElement proceed;

	// ============================================================
	// SELF EMPLOYER / INCOME
	// ============================================================

	@FindBy(name = "regNo")
	private WebElement reg_No;

	@FindBy(css = "select.form-select.is-invalid")
	private WebElement Secondary_Self_Employer_Document;

	@FindBy(css = ".f-upload input[type='file']")
	private WebElement Primary_Self_Employer_Document;

	@FindBy(name = "secondary_self_employer_remarks")
	private WebElement secondary_self_employer_remarks;

	@FindBy(xpath = "//*[normalize-space()='Verify']")
	private WebElement VerifyBtn;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and not(contains(@class,'null'))])[4]")
	private WebElement Nominee_Relationship_i;
	@FindBy(xpath = "(//select[contains(@class,'form-select') and not(contains(@class,'null'))])[5]")
	private WebElement Relative_of_Employee_i;
	@FindBy(xpath = "(//select[contains(@class,'form-select') and not(contains(@class,'null'))])[6]")
	private WebElement Loan_Purpose_i;
	// ============================================================
	// INCOME LOAN
	// ============================================================

	@FindBy(xpath = "(//*[contains(@class,'MuiButtonBase-root')])[2]")
	private WebElement Income_loan;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and contains(@class,'null')])[1]")
	private WebElement Marital_Status_i;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and contains(@class,'null')])[2]")
	private WebElement Business_Category;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and contains(@class,'null')])[3]")
	private WebElement Profession_i;

	@FindBy(xpath = "(//select[contains(@class,'form-select') and contains(@class,'null')])[4]")
	private WebElement Self_Employer_Type;

	@FindBy(className = "btn-close")
	WebElement Xbtn;

	@FindBy(xpath = "(//*[@class='btn btn-primary btn-wt gold-btn-clr'])[3]")
	WebElement busproceed;

	// ============================================================
	// CONSUMPTION
	// ============================================================

	public void consuption() {

		waitForLoaderToDisappear();

		selectByText(Profession, "Drivers");

		selectByText(Marital_Status, "Married");

		selectByText(Differently_Abled, "No");

		selectByText(Type_of_Residence, "Own");

		selectByText(Loan_Purpose, "Medical");

		waitForWebElementtoDisplay(Monthly_Income).clear();
		waitForWebElementtoDisplay(Monthly_Income).sendKeys("50000");

		waitForWebElementtoDisplay(Nominee_name).clear();
		waitForWebElementtoDisplay(Nominee_name).sendKeys("Sai");

		// Date format: dd-MM-yyyy
		selectDate("05-05-2007");

		selectByText(Nominee_Relationship, "Son");

		waitForWebElementtoDisplay(nominee_contact_number).clear();
		waitForWebElementtoDisplay(nominee_contact_number).sendKeys("9876789878");

		selectByText(Relative_of_Employee, "No");
		
		elementToBeClickable(proceed).click();

		waitForLoaderToDisappear();

		wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//*[contains(normalize-space(.),'Add Bank')]")
		));

	}

	// ============================================================
	// INCOME
	// ============================================================

	public void income() {

		waitForLoaderToDisappear();

		Income_loan.click();

		waitForLoaderToDisappear();

		waitForWebElementtoDisplay(Monthly_Income).sendKeys("50000");

		selectByText(Marital_Status_i, "Married");

		selectByText(Differently_Abled, "No");

		selectByText(Type_of_Residence, "Own");

		waitForWebElementtoDisplay(Nominee_name).sendKeys("Sai");

		selectDate("05-05-2007");

		scrollToElement(Nominee_Relationship);

		selectByText(Nominee_Relationship_i, "Daughter");

		waitForWebElementtoDisplay(nominee_contact_number).sendKeys("9876789878");

		selectByText(Relative_of_Employee_i, "No");

		selectByText(Loan_Purpose_i, "Business & Service");

		selectByText(Business_Category, "Industry-All Engineering");

		selectByText(Profession_i, "Self Employed Person");

		waitForWebElementtoDisplay(Self_Employer_Type);

		selectByText(Self_Employer_Type, "Architect");

		waitForWebElementtoDisplay(reg_No).sendKeys("ID12345");

		waitForWebElementtoDisplay(Secondary_Self_Employer_Document);

		selectByText(Secondary_Self_Employer_Document, "No");

		waitForWebElementtoDisplay(secondary_self_employer_remarks).sendKeys("no");

		uploadFile();

		waitForLoaderToDisappear();

		waitForWebElementtoDisplay(VerifyBtn).click();

		waitForLoaderToDisappear();

		elementToBeClickable(busproceed).click();

		waitForLoaderToDisappear();

		elementToBeClickable(proceed).click();

		waitForLoaderToDisappear();

	/*	wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//*[contains(normalize-space(.),'Add Bank')]")
		));*/
	}

	// ============================================================
	// REUSABLE SELECT METHOD
	// ============================================================

	private void selectByText(WebElement element, String text) {

		waitForWebElementtoDisplay(element);

		Select select = new Select(element);

		select.selectByContainsVisibleText(text);
	}

	// ============================================================
	// FILE UPLOAD
	// ============================================================

	private void uploadFile() {

		/*
		 * File input can be hidden. Do not wait for visibility here.
		 */

		Primary_Self_Employer_Document.sendKeys(FILE_PATH);
	}

	// ============================================================
	// DYNAMIC DATE SELECTION
	// ============================================================

	public void selectDate(String date) {

		LocalDate requiredDate;

		try {

			requiredDate = LocalDate.parse(date, DATE_FORMAT);

		} catch (DateTimeParseException e) {

			throw new IllegalArgumentException("Invalid date format: " + date + ". Expected format: dd-MM-yyyy", e);
		}

		String requiredDay = String.valueOf(requiredDate.getDayOfMonth());

		String requiredMonthYear = requiredDate.format(MONTH_YEAR_FORMAT);

	//	System.out.println("Required date: " + requiredDate);

		//System.out.println("Required month/year: " + requiredMonthYear);

		// --------------------------------------------------------
		// OPEN DATE PICKER
		// --------------------------------------------------------

		wait.until(ExpectedConditions.elementToBeClickable(nomineeDob)).click();

		// --------------------------------------------------------
		// MONTH / YEAR HEADER
		// --------------------------------------------------------

		By monthYearLocator = By.xpath("//div[contains(@class,'ant-picker-dropdown')]" + "//div[contains(@class,"
				+ "'ant-picker-header-view')]");

		wait.until(ExpectedConditions.visibilityOfElementLocated(monthYearLocator));

		// --------------------------------------------------------
		// NAVIGATE TO REQUIRED MONTH
		// --------------------------------------------------------

		while (true) {

			WebElement monthYearElement = driver.findElement(monthYearLocator);

			String displayedHeader = monthYearElement.getText().replaceAll("\\s+", " ").trim();

			LocalDate displayedDate = parseDatePickerHeader(displayedHeader);

			String displayedMonthYear = displayedDate.format(MONTH_YEAR_FORMAT);

			// ----------------------------------------------------
			// REQUIRED MONTH REACHED
			// ----------------------------------------------------

			if (displayedMonthYear.equals(requiredMonthYear)) {

			//	System.out.println("Required month reached.");

				break;
			}

			// ----------------------------------------------------
			// MOVE FORWARD
			// ----------------------------------------------------

			if (displayedDate.isBefore(requiredDate)) {

				By nextMonthLocator = By.xpath("(//div[contains(@class,'ant-picker-dropdown')]"
						+ "//button[contains(@class,'ant-picker-header-next-btn')])[1]");

				wait.until(ExpectedConditions.elementToBeClickable(nextMonthLocator)).click();

			}

			// ----------------------------------------------------
			// MOVE BACKWARD
			// ----------------------------------------------------

			else {

				By previousMonthLocator = By.xpath("//div[contains(@class," + "'ant-picker-dropdown')]"
						+ "//button[contains(@class," + "'ant-picker-header-prev-btn')]");

				wait.until(ExpectedConditions.elementToBeClickable(previousMonthLocator)).click();
			}
		}

		// --------------------------------------------------------
		// SELECT REQUIRED DAY
		// --------------------------------------------------------

		By dayLocator = By.xpath("//div[contains(@class," + "'ant-picker-dropdown')]" + "//td[contains(@class,"
				+ "'ant-picker-cell-in-view')]" + "//div[contains(@class," + "'ant-picker-cell-inner')"
				+ " and normalize-space(.)='" + requiredDay + "']");

		wait.until(ExpectedConditions.elementToBeClickable(dayLocator)).click();

		System.out.println("Selected date: " + date);
	}

	// ============================================================
	// PARSE DATE PICKER HEADER
	// ============================================================

	private LocalDate parseDatePickerHeader(String displayedHeader) {

		/*
		 * Expected UI value:
		 *
		 * 01 Aug 2026
		 *
		 * But this method also supports:
		 *
		 * Aug 2026
		 */

		try {

			return LocalDate.parse(displayedHeader, HEADER_DATE_FORMAT);

		} catch (DateTimeParseException e) {

			/*
			 * Fallback:
			 *
			 * If UI gives only:
			 *
			 * Aug 2026
			 *
			 * then add day 01.
			 */

			try {

				return LocalDate.parse("01 " + displayedHeader, HEADER_DATE_FORMAT);

			} catch (DateTimeParseException secondException) {

				throw new IllegalStateException("Unable to parse date picker header: [" + displayedHeader
						+ "]. Expected format: " + "dd MMM yyyy or MMM yyyy", secondException);
			}
		}
	}
}
