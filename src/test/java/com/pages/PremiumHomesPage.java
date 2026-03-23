
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PremiumHomesPage extends BasePage {

	@FindBy(xpath = "//a[contains(.,'Interior Designers in Pune')]")
	WebElement interiorDesignersInPuneLink;

	public PremiumHomesPage(WebDriver driver) {
		super(driver);
	}

	// Scroll to "Interior Designers in Pune" and click (JS), switch tab, return
	// InteriorDesignerPage
	public InteriorDesignerPage clickInteriorDesignersInPune() {
		WebElement link = waitClickable(interiorDesignersInPuneLink);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", link);
		jsClick(link); // JS click like your code
		switchToNewTab(); // details open in new tab
		return new InteriorDesignerPage(driver);
	}
}
