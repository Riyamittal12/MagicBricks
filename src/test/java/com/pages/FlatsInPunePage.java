
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FlatsInPunePage extends BasePage {

	@FindBy(linkText = "Top Agents")
	WebElement topAgentsLink;

	public FlatsInPunePage(WebDriver driver) {
		super(driver);
	}

	// Click Top Agents and go to TopAgentsPage
	public TopAgentsPage clickTopAgents() {
		WebElement link = waitClickable(topAgentsLink);
		jsClick(link);
		return new TopAgentsPage(driver);
	}
}
