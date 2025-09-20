package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactPage;

public class ContactTest extends BaseTest {

	@Test
	public void submitContactForm() {
		driver.get("https://toneop.care/contact");
		ContactPage contactPage = new ContactPage(driver);

		contactPage.enterName("Test User");
		contactPage.enterEmail("testuser@gmail.com");
		contactPage.enterMessage("This is a test message.");
		contactPage.clickSubmit();

		Assert.assertTrue(contactPage.getSuccessMessage().contains("Thank you"), "Contact form submission failed!");
	}
}
