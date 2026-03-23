
package com.testRunner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resource/Features/login1.feature", 
		glue = { "com.stepdefs","com.SetUp" }, 
		plugin = { "pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
			"html:target/CucumberReport/Cucumber.html", "json:target/CucumberReport/Cucumber.json",
				"junit:target/CucumberReport/Cucumber.junit" }
		

//		   "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
//         "json:target/cucumber.json or junit:target/cucumberJunit.junit or html:target/CucumberReport/Cucumber.html  
//         tags="@runThis"
//         dryRun=true
//         monochrome=true

)
public class TestRunnerTestNG extends AbstractTestNGCucumberTests {
	
//	@Override
//	@DataProvider(parallel=true)
//	public Object[][] scenarios() {
//		// TODO Auto-generated method stub
//		return super.scenarios();
//	}
}
