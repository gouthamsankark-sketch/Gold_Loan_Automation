package after_Kyc;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import reusePack.Reusable;

public class Add_items extends Reusable {
	WebDriver driver;

	public Add_items(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "item_category")
	WebElement Category;

	@FindBy(name = "item_name")
	WebElement item_name;

	@FindBy(name = "gross_weight")
	WebElement gross_weight;

	@FindBy(name = "impurity")
	WebElement impurity;

	@FindBy(xpath = "//*[@name='quantity']")
	WebElement qnt;

	@FindBy(xpath = "(//*[@class='form-select select-wt null'])[3]")
	WebElement purity;

	@FindBy(xpath = "//*[@name='remarks']")
	WebElement remarks;

	@FindBy(xpath = "//*[@data-testid='CameraAltIcon']")
	WebElement cam;

	public void addGold(String Category_1, String item_name_1, String gross_weight_1, String impurity_1, String qnt_1,
			String purity_1, String remark) {
		
		waitForLoaderToDisappear();
		selectByText(Category, Category_1);
		selectByText(item_name, item_name_1);
		gross_weight.sendKeys(gross_weight_1);
		impurity.sendKeys(impurity_1);
		qnt.sendKeys(qnt_1);
		selectByText(purity, purity_1);
		remarks.sendKeys(remark);
		cam.click();
		waitForLoaderToDisappear();

	}

	private void selectByText(WebElement element, String text) {

		waitForWebElementtoDisplay(element);

		Select select = new Select(element);

		select.selectByContainsVisibleText(text);
	}
}
