
package com.pages;

import org.openqa.selenium.*;
import org.testng.Assert;

public class PropertyDetailsPage extends BasePage {
	public PropertyDetailsPage(WebDriver driver, String listTitle, String listPrice) {
		super(driver);
	}
	//Assert by url
	public void assertOpened() {
		boolean urlLooksRight = urlContainsAllIgnoreCase("property", "detail");

		Assert.assertTrue(urlLooksRight,
				"Property details page did not look correct.\n" + "URL: " + driver.getCurrentUrl());

		System.out.println("✅ Property Details page opened");
	}
}
