package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.getuserfavourites.GetUserFavourities_Output_Pojo;
import com.omrbranch.pojo.manageuserfavourites.ManageUserFavourites_Input_Pojo;
import com.omrbranch.pojo.manageuserfavourites.ManageUserFavourites_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC004_RemoveFavourites extends BaseClass {
	Response response;

	@Given("User sets bearer authorization for managing favourites")
	public void userSetsBearerAuthorizationForManagingFavourites() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + (GlobalDatas.getGlobalDataInstance().getLogToken()));
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
		
		
	}

	@Given("User sets request body with saved variant ID to remove from favourites")
	public void userSetsRequestBodyWithSavedVariantIDToRemoveFromFavourites() {
		ManageUserFavourites_Input_Pojo manageUserFavourites_Input_Pojo=new ManageUserFavourites_Input_Pojo((GlobalDatas.getGlobalDataInstance().getProduct_id()), (GlobalDatas.getGlobalDataInstance().getVariation_id()));
		addPayload(manageUserFavourites_Input_Pojo);
	}

	@When("User sends {string} request to the ManageFavourites endpoint for removal")
	public void userSendsRequestToTheManageFavouritesEndpointForRemoval(String string) {
		
		 response = getRequest(string, Endpoints.MANAGEUSERFAVOURITIES);
			int statusCode = getStatusCode(response);
			GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}




	

	@Then("Verify the Remove product response message is {string}")
	public void verifyTheRemoveProductResponseMessageIs(String expMessage) {
		ManageUserFavourites_Output_Pojo manageUserFavourites_Output_Pojo = response.as(ManageUserFavourites_Output_Pojo.class);
		String actMessage = manageUserFavourites_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying remove favourites success message", actMessage, expMessage);
		
	}

	@Given("User sets bearer authorization for retrieving favourites")
	public void userSetsBearerAuthorizationForRetrievingFavourites() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + (GlobalDatas.getGlobalDataInstance().getLogToken()));
		lstHeader.add(h1);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	
	}


	@When("User sends {string} request to the GetFavourites endpoint after removal")
	public void userSendsRequestToTheGetFavouritesEndpointAfterRemoval(String string) {
		response = getRequest(string, Endpoints.GETUSERFAVOURITIES);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}







	@Then("Verify the favourites list response message is {string}")
	public void verifyTheFavouritesListResponseMessageIs(String expMessage) {
	GetUserFavourities_Output_Pojo getUserFavourities_Output_Pojo = response.as(GetUserFavourities_Output_Pojo.class);
	String actMessage = getUserFavourities_Output_Pojo.getMessage();
	Assert.assertEquals("Verifying favourities list message", actMessage, expMessage);
	
	
	}

}
