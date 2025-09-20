package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage {
	WebDriver driver;

	By nameField = By.id("name");
	By emailField = By.id("email");
	By messageField = By.id("message");
	By submitButton = By.id("submitButton");
	By successMessage = By.xpath("//div[contains(text(),'Thank you')]");

	public ContactPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterName(String name) {
		driver.findElement(nameField).sendKeys(name);
	}

	public void enterEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
	}

	public void enterMessage(String message) {
		driver.findElement(messageField).sendKeys(message);
	}

	public void clickSubmit() {
		driver.findElement(submitButton).click();
	}

	public String getSuccessMessage() {
		return driver.findElement(successMessage).getText();
	}
}
