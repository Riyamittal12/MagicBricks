package com.stepdefs;

import com.SetUp.BaseSteps;
import com.pages.*;
import io.cucumber.java.en.*;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import com.pages.AgentDetailsPage;
import com.pages.FlatsInPunePage;
import com.pages.HomePage;
import com.parameters.ExcelReader;

public class Steps {

	// HomePage object
	HomePage homePage;

	// ReadyToMoveSteps
	ReadyToMovePage readyPage;
	PropertyDetailsPage detailsPage;

	// TopAgentsSteps
	FlatsInPunePage punePage;
	TopAgentsPage agentsPage;
	AgentDetailsPage agentDetailsPage;

	// BudgetHomesSteps
	BudgetHomesPage budgetHomesPage;
	FilteredPropertyPage filteredPropertyPage;

	// MapFlowSteps
	PlotInPunePage plotInPunePage;
	MapPage mapPage;

	// PremiumHomesSteps
	PremiumHomesPage premiumHomesPage;
	InteriorDesignerPage interiorDesignerPage;

	// InvalidEmailSteps
	OwnerPropertiesPage ownerPage;
	ContactFormPage contactFormPage;
	ExcelReader excel;

	// -----------------------------------------------------------
	// (SCENERIO 1)
	// -----------------------------------------------------------
	@Given("User open the site and close the initial popup")
	public void user_open_the_site_and_close_the_initial_popup() {
		homePage = new HomePage(BaseSteps.getDriver());
		homePage.closeInitialPopup();
	}

	@When("User hover on Buy and click Ready to Move then switch to the new tab")
	public void user_hover_on_buy_and_click_ready_to_move_then_switch_to_the_new_tab() {
		homePage.hoverBuy();
		readyPage = homePage.clickReadyToMove();
	}

	@And("User capture listing title and price and open it")
	public void user_capture_listing_title_and_price_and_open_it() {
		readyPage.captureFirstListingDetails();
		detailsPage = readyPage.openFirstListing();
	}

	@Then("the property details page is opened")
	public void the_property_details_page_is_opened() {
		detailsPage.assertOpened();
		Assert.assertTrue(true);
	}

	// -----------------------------------------------------------
	// (SCENERIO 2)
	// -----------------------------------------------------------
	@Given("User am on MagicBricks home and close initial popup")
	public void user_am_on_magicbricks_home_and_close_initial_popup() {
		homePage = new HomePage(BaseSteps.getDriver());
		homePage.closeInitialPopup();
	}

	@When("User hover on Buy and open Flats in Pune")
	public void user_hover_on_buy_and_open_flats_in_pune() {
		homePage.hoverBuy();
		punePage = homePage.clickFlatsInPune(); // switches new tab + closes popups
	}

	@And("User navigate to Top Agents and open first agent details")
	public void user_navigate_to_top_agents_and_open_first_agent_details() {
		agentsPage = punePage.clickTopAgents();
		agentDetailsPage = agentsPage.openFirstAgentDetails(); // switches tab for details
	}

	@Then("the agent details page is opened")
	public void the_agent_details_page_is_opened_top_agents() {
		agentDetailsPage.assertOpened(); // URL-only assert: "top-agent-details"
		Assert.assertTrue(true);
	}

	// -----------------------------------------------------------
	// (SCENERIO 3)
	// -----------------------------------------------------------
	@Given("User am on home page")
	public void user_am_on_home_page() {
		homePage = new HomePage(BaseSteps.getDriver());
		homePage.closeInitialPopup();
	}

	@When("User hover on Buy and open Budget Homes")
	public void user_hover_on_buy_and_open_budget_homes() {
		homePage.hoverBuy();
		budgetHomesPage = homePage.clickBudgetHomes(); // switches to new tab + closes popups inside
	}

	@And("Open Top Localities filter and select locality")
	public void open_top_localities_filter_and_select_locality() throws InterruptedException {
		budgetHomesPage.openTopLocalities();
		budgetHomesPage.selectLocality();
	}

	@And("Open the first property from results")
	public void open_the_first_property_from_results() {
		filteredPropertyPage = budgetHomesPage.openFirstProperty(); // switches to details tab
	}

	@Then("the property address contains same locality")
	public void the_property_address_contains_same_locality() {
		filteredPropertyPage.assertAddressContains();
		Assert.assertTrue(true);
	}

	// -----------------------------------------------------------
	// (SCENERIO 4)
	// -----------------------------------------------------------
	@Given("User am on MagicBricks home page")
	public void user_am_on_magicbricks_home_page() {
		homePage = new HomePage(BaseSteps.getDriver());
		homePage.closeInitialPopup();
	}

	@When("User hover on Buy and open Plots in Pune")
	public void user_hover_on_buy_and_open_plots_in_pune() {
		homePage.hoverBuy();
		plotInPunePage = homePage.clickPlotInPune();
	}

	@And("User click See on map and enter fullscreen on the map")
	public void user_click_see_on_map_and_enter_fullscreen_on_the_map() {
		plotInPunePage.clickSeeOnMap();
		mapPage = plotInPunePage.enterFullscreen();
	}

	@Then("the fullscreen map is opened")
	public void the_fullscreen_map_is_opened() {
		mapPage.assertFullscreenOpened();
		Assert.assertTrue(true);
	}

	// -----------------------------------------------------------
	// (SCENERIO 5)
	// -----------------------------------------------------------
	@Given("User am on the home page of MagicBricks")
	public void user_am_on_the_home_page_of_magicbricks() {
		homePage = new HomePage(BaseSteps.getDriver());
		homePage.closeInitialPopup();
	}

	@When("User hover on Buy and open Premium Homes")
	public void user_hover_on_buy_and_open_premium_homes() {
		homePage.hoverBuy();
		premiumHomesPage = homePage.clickPremiumHomes();
	}

	@And("User scroll to and open Interior Designers in Pune")
	public void user_scroll_to_and_open_interior_designers_in_pune() {
		interiorDesignerPage = premiumHomesPage.clickInteriorDesignersInPune();
	}

	@Then("the Interior Designers page opens with property listings")
	public void the_interior_designers_page_opens_with_property_listings() {
		interiorDesignerPage.assertHeadingInteriorDesignersInPune();
		Assert.assertTrue(true);
	}

	// -----------------------------------------------------------
	// (SCENERIO 6)
	// -----------------------------------------------------------
	@Given("User is on the MagicBricks home page")
	public void user_is_on_the_magicbricks_home_page() {
		homePage = new HomePage(BaseSteps.getDriver());
		homePage.closeInitialPopup();
		excel = new ExcelReader();
	}

	@When("User hover on Buy and open Plot in Pune")
	public void user_hover_on_buy_and_open_plot_in_pune() {
		homePage.hoverBuy();
		ownerPage = homePage.clickOwnerProperties(); // JS click + switch tab + close popups
	}

	@And("User clicks on first property card and Get Phone No. button")
	public void user_clicks_on_first_property_card_and_get_phone_no_button() {
		contactFormPage = ownerPage.openFirstProperty();
		contactFormPage.clickGetPhoneNo();
	}

	@And("Enter Name from sheet {int} and Email from row {int}")
	public void enter_name_from_sheet_and_email_from_row(Integer sheetno, Integer rowno) throws Exception {
		String[] data = excel.getCred(sheetno, rowno);
		String name = data[0];
		String email = data[1];
		contactFormPage.typeData(name, email);
	}

	@And("User clicks on Get Contact Details button")
	public void user_clicks_on_get_contact_details_button() {
		contactFormPage.submitContactForm();
	}

	@Then("User should see email error message")
	public void user_should_see_email_error_message() {
		contactFormPage.assertInvalidEmailError();
		Assert.assertTrue(true);
	}
	
	   // -----------------------------------------------------------
		// (SCENERIO 6) Optional
		// -----------------------------------------------------------

	@Given("User is on the MagicBricks home pages")
	public void user_is_on_the_magic_bricks_home_pages() {
		homePage = new HomePage(BaseSteps.getDriver());
		homePage.closeInitialPopup();
		excel = new ExcelReader();
	}
	@When("Enter Name  and Email")
	public void enter_name_and_email(io.cucumber.datatable.DataTable dataTable) throws IOException {
		List<String> list=dataTable.asList();
		String[] cred=excel.LoginReader(list.get(0));
		contactFormPage.typeData(cred[0], cred[1]);
	}
}
