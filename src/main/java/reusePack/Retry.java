package reusePack;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


public class Retry implements IRetryAnalyzer {
	
	private int retryCount = 1;
	private static final int maxRetry = 2;
	
	@Override
	public boolean retry(ITestResult result) {
		if(retryCount <maxRetry) {
			retryCount++;
			return true;
		}
		return false;
	}
	
	

}
