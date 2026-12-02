package mainPack;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basePack.DriverSetUp;
import dataReader.GetExcelData;
import testPack.DashBoardPack;
import testPack.Initial_Eligibility;
import testPack.LoginPage;
import testPack.PanVerify;

public class Branch_LeadCreation extends DriverSetUp {

	@Test(dataProvider = "excelData")
	public void creatLead(int row, String name, String number, String pan, String Grams)
			throws InterruptedException, IOException, TimeoutException {
		LoginPage login = new LoginPage(driver);
		DashBoardPack ds = new DashBoardPack(driver);
		PanVerify pv = new PanVerify(driver);
		Initial_Eligibility ie = new Initial_Eligibility(driver);
		
		String currentPage = getCurrentPage();
		
		if (currentPage.equals("Login")) {
			login.loginAsRM();

			currentPage = getCurrentPage();
			System.out.println("Current page after Login: " + currentPage);
		}
		if (currentPage.equals("Create_lead")) {
			String createdLead = ds.createBranchLead(name, number);

			if (createdLead != null && !createdLead.isEmpty()) {

				GetExcelData.writeCellData("Created_leads", row, 0, createdLead);
				System.out.println("Lead ID written to Excel: " + createdLead);
			} else {
				System.out.println("Lead already exists. Existing Lead ID will not be overwritten.");
			}

			currentPage = getCurrentPage();
			System.out.println("Current page after Create_lead: " + currentPage);
		}
		if (currentPage.equals("Pan")) {
			pv.EnterPanDetails(pan);

			currentPage = getCurrentPage();
			System.out.println("Current page after Pan: " + currentPage);

		}
		if (currentPage.equals("Initial")) {
			ie.Eligibility(Grams);

			currentPage = getCurrentPage();

		}
	}

	@DataProvider(name = "excelData")
	public Object[][] getExcelData() throws IOException {

		Object[][] excelData = GetExcelData.dataFromExcel("lead_details");
       
		Object[][] data = new Object[excelData.length][5];

		for (int i = 0; i < excelData.length; i++) {

			data[i][0] = i + 1; // Excel row
			data[i][1] = excelData[i][0]; // Name
			data[i][2] = excelData[i][1]; // Number
			data[i][3] = excelData[i][2]; // PAN
			data[i][4] = excelData[i][3]; // Grams
		}

		return data;
	}

	public String getCurrentPage() {
		if (!driver.findElements(By.cssSelector("input[name='userID']")).isEmpty()) {
			return "Login";
		}
		if (!driver.findElements(By.xpath("//*[text()='Create Lead']")).isEmpty()) {
			return "Create_lead";
		}
		if (!driver.findElements(By.xpath("//*[@placeholder='Enter the PAN number']")).isEmpty()) {
			return "Pan";
		}
		if (!driver.findElements(By.xpath("//*[text()='Select']")).isEmpty()) {
			return "Initial";
		}
		return "Unknown";
	}
}
