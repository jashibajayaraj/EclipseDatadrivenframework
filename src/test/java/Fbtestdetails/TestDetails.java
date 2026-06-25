package Fbtestdetails;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import ExcelUtilities.Utilities;
import FBPageDetails.pageDetails;
import fbEnvSetUp.envSetUp;

public class TestDetails extends envSetUp {
	@Test
	public void login() {
		pageDetails pd = new pageDetails(driver);
		String xl = "D:\\jash\\luminar\\FBLogin.xlsx";
		String sheet = "Sheet2";
		int rowcount = Utilities.rowcount(xl, sheet);
		System.out.println("row count ="+rowcount);
		
		for (int i =1; i<=rowcount; i++) {
			String username = Utilities.getCellValue(xl, sheet, i, 0);
			System.out.println("username = "+username);
			String password = Utilities.getCellValue(xl, sheet, i, 1);
			System.out.println("password = "+password);
			
			JavascriptExecutor js=(JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,500)","");
			
			pd.loginvalidation(username, password);
			pd.buttonclick();
		}
		
		String actualresult=driver.getCurrentUrl();
		System.out.println("URL is "+actualresult);
		String expectedresult="https://practicetestautomation.com/practice-test-login/";
		Assert.assertEquals(expectedresult, actualresult);
		System.out.println("hello eclipse");
		
	}

}
