
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class MapPage extends BasePage {

	// Assertion by Exit fullscreen button
	@FindBy(xpath = "//button[@aria-label='Exit fullscreen' or @title='Exit fullscreen']")
	WebElement exitFullscreenButton;

	public MapPage(WebDriver driver) {
		super(driver);
	}

	// Assert fullscreen map is opened (same assertion text as your standalone). */
	public void assertFullscreenOpened() {
		WebElement exitBtn = waitVisible(exitFullscreenButton);
		Assert.assertTrue(exitBtn.isDisplayed(), "Fullscreen map not opened");
		System.out.println("✅ Fullscreen map is opened");
	}
}
