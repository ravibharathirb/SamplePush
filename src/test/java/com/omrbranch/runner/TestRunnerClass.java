package com.omrbranch.runner;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.AfterClass;

import org.junit.runner.RunWith;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.report.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(snippets = io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE,tags = "@api", dryRun = false, publish = false, monochrome = false, plugin = {
		"pretty","json:target//output.json", "html:target//output.html" },stepNotifications = true, glue = "com.omrbranch.stepdefinition", features = "src\\test\\resources")

public class TestRunnerClass extends BaseClass {

	@AfterClass
	public static void afterClass() throws FileNotFoundException, IOException {
		Reporting.generateJVMReport(getProjectPath() + getPropertyFileValue("jsonFilePath"));

	}
}
