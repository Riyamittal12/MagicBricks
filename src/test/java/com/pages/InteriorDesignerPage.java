
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class InteriorDesignerPage extends BasePage {

	@FindBy(xpath = "//div[contains(@class,'intsrp__pages')]//h1")
	WebElement headingH1;

	public InteriorDesignerPage(WebDriver driver) {
		super(driver);
	}

	// Assert heading text contains "Interior Designers in Pune"
	public void assertHeadingInteriorDesignersInPune() {
		String text = waitVisible(headingH1).getText();
		Assert.assertTrue(text.contains("Interior Designers in Pune"),
				"Heading does not contain expected text. Actual: " + text);
		System.out.println("✅ Interior Designers in Pune asserted.");
	}
}
