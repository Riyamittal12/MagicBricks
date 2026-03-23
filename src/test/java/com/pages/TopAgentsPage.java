
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TopAgentsPage extends BasePage {

	// First "View Details" button or link
	@FindBy(xpath = "(//a[contains(.,'View Details')] | //button[contains(.,'View Details')])[1]")
	WebElement firstViewDetails;

	public TopAgentsPage(WebDriver driver) {
		super(driver);
	}

	// Open first agent's details in new tab and return AgentDetailsPage
	public AgentDetailsPage openFirstAgentDetails() {
		WebElement btn = waitClickable(firstViewDetails);
		jsClick(btn);
		switchToNewTab();
		return new AgentDetailsPage(driver);
	}
}
