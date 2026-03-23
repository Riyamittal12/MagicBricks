
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class FilteredPropertyPage extends BasePage {

	// Address value on details page
	@FindBy(xpath = "//li[.//div[normalize-space(text())='Address']]//div[contains(@class,'list--value')]")
	WebElement addressElement;

	public FilteredPropertyPage(WebDriver driver) {
		super(driver);
	}

	// Assert that the Address contains expected locality (case-insensitive)
	public void assertAddressContains() {
		String addressText = waitVisible(addressElement).getText().trim();
		System.out.println("Address found: " + addressText);
		Assert.assertTrue(addressText.toLowerCase().contains("hinjewadi"),
				"Expected address to contain 'Hinjewadi'. Actual: " + addressText);
		System.out.println("✅ Locality filter applied successfully");

	}
}
