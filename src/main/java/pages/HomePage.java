package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	WebDriver driver;

	By loginLink = By.linkText("Login");
	By signupLink = By.linkText("Sign Up");
	By nutritionLink = By.linkText("Nutrition Plans");
	By contactLink = By.linkText("Contact");

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	public void clickLogin() {
		driver.findElement(loginLink).click();
	}

	public void clickSignup() {
		driver.findElement(signupLink).click();
	}

	public void clickNutrition() {
		driver.findElement(nutritionLink).click();
	}

	public void clickContact() {
		driver.findElement(contactLink).click();
	}

	public String getPageTitle() {
		return driver.getTitle();
	}
}
