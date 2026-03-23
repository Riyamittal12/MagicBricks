
package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import com.parameters.PropertyReader;

import java.time.Duration;
import java.util.Set;

public class BasePage {
	WebDriver driver;
	WebDriverWait wait;
	Actions actions;
	JavascriptExecutor js;
	PropertyReader propertyReader;

	// constructor
	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.actions = new Actions(driver);
		this.js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
		propertyReader = new PropertyReader();
	}

	// waiting codes
	WebElement waitVisible(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	WebElement waitClickable(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	WebElement waitVisible(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	WebElement waitClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

    //Javascript Click
	public void jsClick(WebElement element) {
		try {
			js.executeScript("arguments[0].click();", element);
		} catch (JavascriptException e) {
			element.click();
		}
	}

    //Popup Closing
	public void closePopupIfPresent() {
		String[] popupXPaths = { "//button[normalize-space()='Accept']",
				"//button[contains(.,'OK') or contains(.,'Got it') or contains(.,'Allow')]",
				"//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'close')]",
				"//button[contains(.,'Skip') or contains(.,'Not Now')]" };

		for (String xp : popupXPaths) {
			try {
				WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(5))
						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xp)));
				btn.click();
				Thread.sleep(300); // small pause for overlay to disappear
			} catch (Exception ignored) {
				// If popup not found or click fails, move to next XPath
			}
		}
	}

	/** Switch to a new tab when it opens, then focus on the last handle */
	public void switchToNewTab() {
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> d.getWindowHandles().size() > 1);
		Set<String> handles = driver.getWindowHandles();
		String last = handles.stream().reduce((first, second) -> second).orElse(driver.getWindowHandle());
		driver.switchTo().window(last);
	}

	/** Case-insensitive URL contains all fragments */
	public boolean urlContainsAllIgnoreCase(String... fragments) {
		String url = driver.getCurrentUrl().toLowerCase();
		for (String f : fragments) {
			if (!url.contains(f.toLowerCase()))
				return false;
		}
		return true;
	}
}
