
package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(linkText = "Buy")
    WebElement buyMenu;

    // Initializes HomePage with the given WebDriver */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Closes any initial popup if present */
    public void closeInitialPopup() {
        closePopupIfPresent();
    }

    // Hovers over the Buy menu */
    public void hoverBuy() {
        actions.moveToElement(waitVisible(buyMenu)).perform();

    }

    // Navigates to Ready To Move page in a new tab and returns its page object */
    public ReadyToMovePage clickReadyToMove() {

        WebElement readyToMoveLink = waitClickable(By.xpath(propertyReader.getProperty("home.readyToMove.xpath")));
        jsClick(readyToMoveLink);
        switchToNewTab();
        closePopupIfPresent();
        return new ReadyToMovePage(driver);
    }

    // Navigates to Flats in Pune page in a new tab and returns its page object */
    public FlatsInPunePage clickFlatsInPune() {
        WebElement flatsinPuneLink = waitClickable(By.xpath(propertyReader.getProperty("home.readyToMove.xpath")));
        jsClick(flatsinPuneLink);
        switchToNewTab();
        closePopupIfPresent();
        return new FlatsInPunePage(driver);
    }

    // Navigates to Budget Homes page in a new tab and returns its page object */
    public BudgetHomesPage clickBudgetHomes() {
        WebElement budgetHomesLink = waitClickable(By.xpath(propertyReader.getProperty("home.budgetHomes.xpath")));
        jsClick(budgetHomesLink);
        switchToNewTab();
        closePopupIfPresent();
        return new BudgetHomesPage(driver);
    }

    // Navigates to Plot in Pune page in a new tab and returns its page object */
    public PlotInPunePage clickPlotInPune() {
        WebElement plotslink = waitClickable(By.xpath(propertyReader.getProperty("home.plotInPune.xpath")));
        jsClick(plotslink);
        switchToNewTab();
        closePopupIfPresent();
        return new PlotInPunePage(driver);
    }

    // Navigates to Premium Homes page in a new tab and returns its page object */
    public PremiumHomesPage clickPremiumHomes() {
        WebElement premiumlink = waitClickable(By.xpath(propertyReader.getProperty("home.premiumhomes.xpath")));
        jsClick(premiumlink);
        switchToNewTab();
        closePopupIfPresent();
        return new PremiumHomesPage(driver);
    }

    // Navigates to Owner Properties page in a new tab and returns its page object */
    public OwnerPropertiesPage clickOwnerProperties() {
        WebElement ownerlink = waitClickable(By.xpath(propertyReader.getProperty("home.ownerlink.xpath")));
        jsClick(ownerlink);
        switchToNewTab();
        closePopupIfPresent();
        return new OwnerPropertiesPage(driver);
    }

}
