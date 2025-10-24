package com.omrbranch.stepdefinition;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.changeprofilepicture.ChangeProfilePicture_Output_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC008_ChangeProfilePictureStep extends BaseClass {
	Response response;

	@Given("User add header")
	public void userAddHeader() {
		initRestAssured();
		addHeader("accept", "application/json");
		
	}
	@When("User add basic authentication for login")
	public void userAddBasicAuthenticationForLogin() throws FileNotFoundException, IOException {
		addBasicAuth(getPropertyFileValue("userName"), getPropertyFileValue("password"));
	}
	@When("User send {string} request for login endpoint")
	public void userSendRequestForLoginEndpoint(String string) {
		response = getRequest(string, Endpoints.LOGIN);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}
	@Then("User should verify the login response body firstName present as {string} and get the logtoken saved")
	public void userShouldVerifyTheLoginResponseBodyFirstNamePresentAsAndGetTheLogtokenSaved(String expFirstName) {
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
				.as(PostmanBasicAuthLogin_Output_Pojo.class);

		String actFirst_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		String logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		GlobalDatas.getGlobalDataInstance().setLogToken(logtoken);
		Assert.assertEquals("verify first name", expFirstName, actFirst_name);
		System.out.println(actFirst_name);
		System.out.println(logtoken);
	}


	@Given("User add header and bearer authorization for accessing change profile picture endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingChangeProfilePictureEndpoints() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "multipart/form-data");
		Header h3 = new Header("Authorization", "Bearer " + (GlobalDatas.getGlobalDataInstance().getLogToken()));
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	
	}
	@When("User add request body for change profile picture")
	public void userAddRequestBodyForChangeProfilePicture() {
		addPayload("profile_picture",
				new File(System.getProperty("user.dir") + "\\src\\test\\resources\\Data\\API.jpg"));

	}
	@When("User send {string} request for change profile endpoint")
	public void userSendRequestForChangeProfileEndpoint(String string) {
		 response = getRequest("POST", Endpoints.CHANGEPROFILEPICTURE);
		 int statusCode = getStatusCode(response);
		 GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}
	@Then("User should verify the change profile picture response message matches {string}")
	public void userShouldVerifyTheChangeProfilePictureResponseMessageMatches(String expMessage) {
	ChangeProfilePicture_Output_Pojo changeProfilePicture_Output_Pojo = response.as(ChangeProfilePicture_Output_Pojo.class);
	String actMessage = changeProfilePicture_Output_Pojo.getMessage();
	Assert.assertEquals("Verifying change profile picture message", expMessage, actMessage);
	}





}
