package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignupPage;

public class SignupTest extends BaseTest {

	@Test
	public void invalidEmailSignupTest() {
		driver.get("https://toneop.care/signup");
		SignupPage signupPage = new SignupPage(driver);

		signupPage.enterEmail("invalidEmail");
		signupPage.enterPassword("Password123");
		signupPage.enterConfirmPassword("Password123");
		signupPage.clickSignup();

		Assert.assertTrue(signupPage.getErrorMessage().contains("Invalid"), "Invalid email signup did not show error!");
	}

	@Test
	public void validSignupTest() {
		driver.get("https://toneop.care/signup");
		SignupPage signupPage = new SignupPage(driver);

		signupPage.enterEmail("newuser" + System.currentTimeMillis() + "@gmail.com");
		signupPage.enterPassword("Password123");
		signupPage.enterConfirmPassword("Password123");
		signupPage.clickSignup();

		Assert.assertTrue(signupPage.getCurrentUrl().contains("welcome"), "Signup failed with valid details!");
	}
}
