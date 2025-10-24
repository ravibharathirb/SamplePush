package com.omrbranch.stepdefinition;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TC001_LoginStep extends BaseClass {

	Response response;

	@Given("User adds required login headers")
	public void userAddsRequiredLoginHeaders() {
		initRestAssured();
		addHeader("accept", "application/json");

	}

	@When("User adds basic authentication for login")
	public void userAddsBasicAuthenticationForLogin() throws FileNotFoundException, IOException {
		addBasicAuth(getPropertyFileValue("userName"), getPropertyFileValue("password"));

	}

	@When("User sends {string} request to the login endpoint")
	public void userSendsRequestToTheLoginEndpoint(String type) {
		response = getRequest(type, Endpoints.LOGIN);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the login response body contains firstName {string} and save the logtoken")
	public void userShouldVerifyTheLoginResponseBodyContainsFirstNameAndSaveTheLogtoken(String expFirstName) {

		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
				.as(PostmanBasicAuthLogin_Output_Pojo.class);

		String actFirst_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		String logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		GlobalDatas.getGlobalDataInstance().setLogToken(logtoken);
		Assert.assertEquals("verify first name", expFirstName, actFirst_name);
		System.out.println(actFirst_name);
		System.out.println(logtoken);

	}

}
