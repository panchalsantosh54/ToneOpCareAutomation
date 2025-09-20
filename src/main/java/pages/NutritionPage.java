package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NutritionPage {
	WebDriver driver;

	By planTitle = By.xpath("//h1[contains(text(),'Nutrition Plans')]");

	public NutritionPage(WebDriver driver) {
		this.driver = driver;
	}

	public String getNutritionPageTitle() {
		return driver.findElement(planTitle).getText();
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
}
