package com.simplilearn.Goibibo_Selenium_Project.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.simplilearn.Goibibo_Selenium_Project.pages.DashboardPage;
import com.simplilearn.Goibibo_Selenium_Project.pages.LoginPage;

public class Test_GoibiboQuickLaunch extends BaseTest {
	
	@Test(description = "Valid the web site GOIBIBO is launched")
	public void test() {
		LoginPage login = new LoginPage(driver);	

		
		//Validation page title
		Assert.assertTrue(driver.getTitle().toLowerCase().contains("goibibo"), "Page title does not contain 'Goibibo'");
	}
}
