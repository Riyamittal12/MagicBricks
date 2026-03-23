
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PlotInPunePage extends BasePage {

	// "See on map" control
	@FindBy(xpath = "(//span[text()='See on map'])[1]")
	WebElement seeOnMap;

	// Map section (container)
	@FindBy(xpath = "//div[contains(@class,'map')]")
	WebElement mapSection;

	// Enter fullscreen button on the map
	@FindBy(xpath = "//button[@aria-label='Enter fullscreen' or @title='Enter fullscreen']")
	WebElement enterFullscreenButton;

	public PlotInPunePage(WebDriver driver) {
		super(driver);
	}

	// Clicks "See on map" using normal click
	public void clickSeeOnMap() {
		WebElement btn = waitClickable(seeOnMap);
		btn.click();
	}

	// Scrolls to map section and clicks "Enter fullscreen"
	public MapPage enterFullscreen() {
		waitVisible(mapSection);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", mapSection);
		jsClick(waitClickable(enterFullscreenButton));
		closePopupIfPresent();
		return new MapPage(driver);
	}
}
