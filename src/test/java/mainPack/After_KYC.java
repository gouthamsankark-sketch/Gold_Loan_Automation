package mainPack;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import after_Kyc.Add_items;
import after_Kyc.Additional_details;
import after_Kyc.AdressProff;
import after_Kyc.Bank_details;
import after_Kyc.Product_Details;
import basePack.DriverSetUp;
import dataReader.GetExcelData;
import testPack.LoginPage;

public class After_KYC extends DriverSetUp {

	@Test(dataProvider = "excelData")
	public void LOS_continue(String leadId, String ad1, String pin)
			throws InterruptedException, TimeoutException, IOException {
		LoginPage login = new LoginPage(driver);

		AdressProff ap = new AdressProff(driver);

		Additional_details ad = new Additional_details(driver);

		Bank_details bd = new Bank_details(driver);

		Add_items ai = new Add_items(driver);

		Product_Details pd = new Product_Details(driver);

		String currentPage = getCurrentPage();
		if (currentPage.equals("Login")) {
			login.loginAsRM();
			System.out.println("login successfull");
			currentPage = getCurrentPage();
			System.out.println("Current page after Login: " + currentPage);
		}
		if (currentPage.equals("Dashboard")) {
			ap.searchLead(leadId);
			currentPage = getCurrentPage();
			System.out.println("Current page after Dashboard: " + currentPage);
		}

		if (currentPage.equals("ADDRESS")) {
			ap.adress(ad1, pin);
			// After address is completed, continue
			currentPage = getCurrentPage();
			System.out.println("Current page after ADDRESS: " + currentPage);
		}

		if (currentPage.equals("ADDITIONAL")) {
			ad.consuption();
			// After additional is completed, continue
			currentPage = getCurrentPage();
			System.out.println("Current page after ADDITIONAL: " + currentPage);
		}

		if (currentPage.equals("BANK")) {
			bd.Bank_Account();
			// After bank is completed, continue
			currentPage = getCurrentPage();
			System.out.println("Current page after BANK: " + currentPage);
		}

		if (currentPage.equals("Bank_Details_Verification")) {
			bd.account_verification();
			currentPage = getCurrentPage();
			System.out.println("Current page after Bank_Details_Verification: " + currentPage);
		}

		if (currentPage.equals("Employee_Declaration")) {
			bd.Employee_Declaration();
			currentPage = getCurrentPage();
			System.out.println("Current page after Employee_Declaration: " + currentPage);
		}
		if (currentPage.equals("Ornaments_Details")) {
			Object[][] goldData = GetExcelData.dataFromExcel("sheet3");
			for (Object[] row : goldData) {
				String goldLeadId = row[0].toString();
				if (!goldLeadId.equalsIgnoreCase(leadId)) {
					continue;
				}
				String category = row[1].toString();
				String itemName = row[2].toString();
				String grossWeight = row[3].toString();
				String impurity = row[4].toString();
				String quantity = row[5].toString();
				String purity = row[6].toString();
				String remark = row[7].toString();
				ai.addGold(category, itemName, grossWeight, impurity, quantity, purity, remark);
				System.out.println(itemName + " Added Successfully");
			}
			System.out.println("All Gold Items Added");
			currentPage = getCurrentPage();
			System.out.println("Current page after Ornaments_Details: " + currentPage);
		}
		if (currentPage.equals("Product_Details")) {
			pd.bullet();
			//pd.intrest();
			currentPage = getCurrentPage();
			System.out.println("Current page after Product_Details: " + currentPage);
		}
		
	}
	@DataProvider(name = "excelData")
	public Object[][] getExcelData() throws IOException {
		String sheetName = "sheet2";
		return GetExcelData.dataFromExcel(sheetName);
	}
	
	public String getCurrentPage() {
		if (!driver.findElements(By.cssSelector("input[name='userID']")).isEmpty()) {
			return "Login";
		}
		if (!driver.findElements(By.xpath("//*[@placeholder='Search for the lead ID & mobile no']")).isEmpty()) {
			return "Dashboard";
		}
		if (!driver.findElements(By.xpath("//*[@class='fs-7 fw-semibold mb-2']")).isEmpty()) {
			return "ADDRESS";
		}
		if (!driver.findElements(By.name("monthly_income")).isEmpty()) {
			return "ADDITIONAL";
		}
		if (!driver.findElements(By.xpath("//*[text()='Add Bank']")).isEmpty()) {
			return "BANK";
		}
		if (!driver.findElements(By.xpath("//*[text()='Bank Details Verification']")).isEmpty()) {
			return "Bank_Details_Verification";
		}
		if (!driver.findElements(By.xpath("//*[text()='Employee Declaration']")).isEmpty()) {
			return "Employee_Declaration";
		}
		if (!driver.findElements(By.xpath("//*[text()='Ornaments Details']")).isEmpty()) {
			return "Ornaments_Details";
		}
		if (!driver.findElements(By.xpath("(//*[@class='col-md-3 mb-3']/select)[1]")).isEmpty()) {
			return "Product_Details";
		}
		return "UNKNOWN";
	}

}
