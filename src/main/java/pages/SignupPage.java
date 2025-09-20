package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage {
	WebDriver driver;

	By emailField = By.id("email");
	By passwordField = By.id("password");
	By confirmPasswordField = By.id("confirmPassword");
	By signupButton = By.id("signupButton");
	By errorMessage = By.xpath("//div[contains(@class,'error')]");

	public SignupPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
	}

	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}

	public void enterConfirmPassword(String confirmPassword) {
		driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
	}

	public void clickSignup() {
		driver.findElement(signupButton).click();
	}

	public String getErrorMessage() {
		return driver.findElement(errorMessage).getText();
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
}
