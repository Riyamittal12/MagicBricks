
package com.pages;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class AgentDetailsPage extends BasePage {
	// constructor
	public AgentDetailsPage(WebDriver driver) {
		super(driver);
	}

	/** Assert only by URL (per your instruction) */
	public void assertOpened() {
		boolean urlLooksRight = urlContainsAllIgnoreCase("top-agent-details");

		Assert.assertTrue(urlLooksRight,
				"Agent details page did not open properly.\n" + "URL: " + driver.getCurrentUrl());

		System.out.println("✅ Agent details page opened successfully");
	}
}
