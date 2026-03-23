
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OwnerPropertiesPage extends BasePage {

	@FindBy(xpath = "(//div[contains(@class,'mb-srp__card')])[1]")
	WebElement firstListingCard;

	@FindBy(xpath = "(//div[contains(@class,'mb-srp__card')])[1]//h2")
	WebElement firstCardTitle;

	public OwnerPropertiesPage(WebDriver driver) {
		super(driver);
	}

	// Open first property (JS click on title) -> new tab -> close popup ->
	// ContactFormPage */
	public ContactFormPage openFirstProperty() {
		waitVisible(firstListingCard);
		jsClick(firstCardTitle);
		switchToNewTab();
		closePopupIfPresent(); // close login popup if appears
		return new ContactFormPage(driver);
	}
}
