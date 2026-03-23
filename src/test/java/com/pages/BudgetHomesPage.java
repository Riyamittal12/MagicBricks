
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BudgetHomesPage extends BasePage {

	//Web Elements
	@FindBy(xpath = "//div[@class='title-ellipsis' and text()='Top Localities']")
	WebElement topLocalitiesFilter;
	@FindBy(xpath = "(//div[contains(@class,'mb-srp__card')])[1]")
	WebElement firstListingCard;
	@FindBy(xpath = "(//div[contains(@class,'mb-srp__card')])[1]//h2")
	WebElement firstCardTitle;
	@FindBy(xpath = "//label[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'hinjawadi')]")
	WebElement hinjewadiOption;

	public BudgetHomesPage(WebDriver driver) {
		super(driver);
	}

	// Scroll to and open Top Localities filter */
	public void openTopLocalities() {
		WebElement filter = waitClickable(topLocalitiesFilter);
		jsClick(filter);
	}

	// Select a locality (case-insensitive) inside Top Localities.
	public void selectLocality() throws InterruptedException {
		WebElement opt = waitClickable(hinjewadiOption);
		jsClick(opt);
		Thread.sleep(3000);
		waitVisible(firstListingCard);
	}

	// Open the first property from SRP results and go to FilteredPropertyPage */
	public FilteredPropertyPage openFirstProperty() {
		waitVisible(firstListingCard);
		jsClick(firstCardTitle);
		switchToNewTab();
		closePopupIfPresent();
		return new FilteredPropertyPage(driver);
	}
}
