package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.NutritionPage;

public class NavigationTest extends BaseTest {

	@Test
	public void navigateToNutritionPlans() {
		HomePage homePage = new HomePage(driver);
		homePage.clickNutrition();

		NutritionPage nutritionPage = new NutritionPage(driver);
		Assert.assertTrue(nutritionPage.getCurrentUrl().contains("nutrition"), "Navigation to Nutrition Plans failed!");
	}
}
