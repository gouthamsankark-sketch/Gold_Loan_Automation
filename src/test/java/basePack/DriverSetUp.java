package basePack;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class DriverSetUp {

	protected WebDriver driver;
	String dev = "https://devgoldfin.chola.murugappa.com/login";
	String uat = "https://uatgoldfin.chola.murugappa.com/login";

	
	@BeforeClass
	public void DriverSet() throws TimeoutException, InterruptedException {

		// Configure Chrome options
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--use-fake-ui-for-media-stream"); // Auto allow camera permission 
		options.addArguments("--disable-notifications");
		 
		String profilePath = System.getProperty("user.dir")
		        + "\\src\\main\\resources\\automatedChrome";

		options.addArguments("user-data-dir=" + profilePath);

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.media_stream_camera", 1);
		prefs.put("profile.default_content_setting_values.media_stream_mic", 1);
		prefs.put("profile.default_content_setting_values.geolocation", 1);

		options.setExperimentalOption("prefs", prefs);

		driver = new ChromeDriver(options);

		// Open application
		driver.get(uat);

		// Maximize window
		driver.manage().window().maximize();

		// Login process
	}

	@AfterClass
	public void tearDown() {

		if (driver != null) {
			//driver.quit();
		}

	}
}