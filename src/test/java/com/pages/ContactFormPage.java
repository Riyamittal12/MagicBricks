
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class ContactFormPage extends BasePage {

	@FindBy(xpath = "(//button[text()='Get Phone No.'])[1]")
	WebElement getPhoneNoBtn;

	@FindBy(id = "userName")
	WebElement nameField;

	@FindBy(id = "userEmail")
	WebElement emailField;

	@FindBy(xpath = "//button[normalize-space()='Get Contact Details' or text()='Continue']")
	WebElement getContactDetailsBtn;

	final String ERR_EMAIL = "Please enter valid Email Id.";
	final String ERR_EMAIL2 = "Your Email ID can not begin or end with ‘@’. Please enter a valid Email ID.";
	final String ERR_EMAIL3 = "Please enter Valid Email Id";
	final String ERR_EMAIL4 ="Enter a valid number starting with 6,7,8,9 only";

	@FindBy(xpath = "//div[contains(@class,'contact-form__error') and " + "(" + "normalize-space()='" + ERR_EMAIL
			+ "' or " + "normalize-space()='" + ERR_EMAIL2 + "' or " + "normalize-space()='" + ERR_EMAIL3 + "'" + ")"
			+ "]")
	WebElement anyErrorMsg;

	public ContactFormPage(WebDriver driver) {
		super(driver);
	}

	// Step 1: "Get Phone No." per your script (JS click)
	public void clickGetPhoneNo() {
		WebElement btn = waitClickable(getPhoneNoBtn);
		jsClick(btn);
	}

	// data from excel sheet
	public void typeData(String name, String email) {
		waitVisible(nameField).clear();
		nameField.sendKeys(name);

		waitVisible(emailField).clear();
		emailField.sendKeys(email);

	}

	// Click "Get Contact Details"
	public void submitContactForm() {
		WebElement btn = waitClickable(getContactDetailsBtn);
		jsClick(btn);
	}

	// Assert invalid email error text
	public void assertInvalidEmailError() {
		String actual = waitVisible(anyErrorMsg).getText().trim();
		System.out.println("Error message: " + actual);
		Assert.assertTrue(actual.contains(ERR_EMAIL) || actual.contains(ERR_EMAIL2) || actual.contains(ERR_EMAIL3)||
				actual.contains(ERR_EMAIL4),
				
				"Error text mismatch. Actual: " + actual);
	}
}
