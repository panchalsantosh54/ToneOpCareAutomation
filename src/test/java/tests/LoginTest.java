package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void validLoginTest() {
		driver.get("https://toneop.care/login");
		LoginPage loginPage = new LoginPage(driver);

		loginPage.enterEmail("testuser@gmail.com");
		loginPage.enterPassword("Password123");
		loginPage.clickLogin();

		Assert.assertTrue(loginPage.getCurrentUrl().contains("dashboard"), "Valid login failed!");
	}

	@Test
	public void invalidLoginTest() {
		driver.get("https://toneop.care/login");
		LoginPage loginPage = new LoginPage(driver);

		loginPage.enterEmail("wrong@gmail.com");
		loginPage.enterPassword("wrongpass");
		loginPage.clickLogin();

		Assert.assertTrue(loginPage.getErrorMessage().contains("Invalid"),
				"Error message not displayed for invalid login!");
	}
}
