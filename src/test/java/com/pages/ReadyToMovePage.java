
package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class ReadyToMovePage extends BasePage {

	// First listing card
	@FindBy(xpath = "(//div[contains(@class,'mb-srp__card')])[1]")
	WebElement firstListingCard;
	@FindBy(xpath = "(//div[contains(@class,'mb-srp__card')])[1]//h2")
	WebElement firstCardTitle;
	@FindBy(xpath = "(//div[contains(@class,'mb-srp__card')])[1]//*[contains(@class,'price--amount')]")
	WebElement firstCardPrice;

	// captured info
	String capturedTitle;
	String capturedPrice;

	// Initializes ReadyToMovePage with the given WebDriver */
	public ReadyToMovePage(WebDriver driver) {
		super(driver);
	}

	// Captures title and price from the first listing card */
	public void captureFirstListingDetails() {
		// ensure card is visible before reading its inner elements
		waitVisible(firstListingCard);

		capturedTitle = firstCardTitle.getText().trim();
		try {
			capturedPrice = firstCardPrice.getText().trim();
		} catch (NoSuchElementException e) {
			capturedPrice = "N/A";
		}
		System.out.println("Listing Title: " + capturedTitle);
		System.out.println("Listing Price: " + capturedPrice);
	}

	// Opens the first listing in a new tab and returns its details page */
	public PropertyDetailsPage openFirstListing() {
		waitVisible(firstListingCard);

		jsClick(firstCardTitle);
		switchToNewTab();
		closePopupIfPresent();
		return new PropertyDetailsPage(driver, capturedTitle, capturedPrice);
	}

	// Returns the captured listing title */
	public String getCapturedTitle() {
		return capturedTitle;
	}

	// Returns the captured listing price */
	public String getCapturedPrice() {
		return capturedPrice;
	}
}
