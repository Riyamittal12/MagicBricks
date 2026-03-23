
package com.SetUp;

import io.cucumber.java.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class BaseSteps {

	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	public static EdgeOptions eoptions;
	public static ChromeOptions coptions;
	public static final String BASE_URL = "https://www.magicbricks.com/";

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	@Before
	public void setup() {

		WebDriverManager.edgedriver().setup();

		EdgeOptions options = new EdgeOptions();
		options.setPageLoadStrategy(PageLoadStrategy.EAGER);
		WebDriver driver = new EdgeDriver(options);
		driver.manage().window().maximize();
		tlDriver.set(driver);
		driver.get(BASE_URL);
	}

	@After
	public void tearDown(Scenario scenario) {
		WebDriver driver = tlDriver.get();
		if (driver != null) {
			try {
				final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
				scenario.attach(screenshot, "image/png", scenario.getName());
			} catch (Exception e) {
				System.err.println("Screenshot capture failed: " + e.getMessage());
			} finally {
				// Quit driver
				driver.quit();
				tlDriver.remove();
			}
		}
	}

}
