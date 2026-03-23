
Feature: All the properties in Buy Module of MagicBricks

  # Scenario 1: Ready to Move property selection
  Scenario: Validate that selecting a property from Ready to Move listing shows correct details. 
    Given User open the site and close the initial popup 
    When User hover on Buy and click Ready to Move then switch to the new tab 
    And User capture listing title and price and open it
    Then the property details page is opened

  # Scenario 2: Top Agents -> First View Details -> Agent details opens
  Scenario: Select an agent and validate that the agent details page opens in Top Agents.
    Given User am on MagicBricks home and close initial popup
    When User hover on Buy and open Flats in Pune
    And User navigate to Top Agents and open first agent details
    Then the agent details page is opened
    
    
  # Scenario 3: Budget Homes -> Top Localities -> Hinjewadi -> First property -> Address assert
  Scenario: Validate that selecting a locality filter from Budget Homes shows correct details.
    Given User am on home page
    When User hover on Buy and open Budget Homes
    And Open Top Localities filter and select locality 
    And Open the first property from results
    Then the property address contains same locality

  
  # Scenario 4: Plot in Pune -> See on map -> Fullscreen -> Assert Exit Fullscreen visible
  Scenario: Validate See on Map and Full Screen functionality in Plots in Pune section.
    Given User am on MagicBricks home page
    When User hover on Buy and open Plots in Pune
    And User click See on map and enter fullscreen on the map
    Then the fullscreen map is opened

    
    # Scenario 5: Premium Homes -> Interior Designers in Pune -> All verified Listings
  Scenario: Open Premium Homes and click on “Interior Designer in Pune” and validate that the page opens correctly.s
    Given User am on the home page of MagicBricks
    When User hover on Buy and open Premium Homes
    And User scroll to and open Interior Designers in Pune
    Then the Interior Designers page opens with property listings
	
	
	
    Scenario Outline: Validate invalid email shows error and blocks phone reveal
    Given User is on the MagicBricks home page
    When User hover on Buy and open Plot in Pune
    And User clicks on first property card and Get Phone No. button
    And Enter Name from sheet <sheetno> and Email from row <rowno>
    And User clicks on Get Contact Details button
    Then User should see email error message 

    Examples:
     | sheetno | rowno |
     | 0       | 1     |
     | 0       | 2     |
     | 0       | 3     |

      
      
      Scenario Outline: Validate invalid email shows error and blocks phone reveal
    Given User is on the MagicBricks home pages
    When User hover on Buy and open Plot in Pune
    And User clicks on first property card and Get Phone No. button
    And Enter Name  and Email
    |Data.xlsx|
    And User clicks on Get Contact Details button
    Then User should see email error message 