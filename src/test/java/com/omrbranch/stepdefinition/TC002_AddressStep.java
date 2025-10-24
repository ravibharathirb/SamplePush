package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.addaddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.addaddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.deleteaddress.DeleteAddress_Input_Pojo;
import com.omrbranch.pojo.deleteaddress.DeleteAddress_Output_Pojo;
import com.omrbranch.pojo.getaddress.GetUserAddress_Output_Pojo;
import com.omrbranch.pojo.getcitylist.CityList_Input_Pojo;
import com.omrbranch.pojo.getcitylist.CityList_Output_Pojo;
import com.omrbranch.pojo.getstatelist.DatumState;
import com.omrbranch.pojo.getstatelist.StateList_Output_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Input_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC002_AddressStep extends BaseClass {

	Response response;

	@Given("User adds headers for StateList")
	public void userAddsHeadersForStateList() {

		initRestAssured();
		addHeader("accept", "application/json");

	}

	@When("User sends {string} request to StateList endpoint")
	public void userSendsRequestToStateListEndpoint(String string) {
		response = getRequest(string, Endpoints.STATELIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the stateList response message matches {string} and save the state id")
	public void userShouldVerifyTheStateListResponseMessageMatchesAndSaveTheStateId(String expStateName) {
		StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);
		// find the state id of tamilnadu

		ArrayList<DatumState> stateList = stateList_Output_Pojo.getData();
		for (DatumState eachStateList : stateList) {
			String StateName = eachStateList.getName();
			if (StateName.equals("Tamil Nadu")) {
				int stateId = eachStateList.getId();
				String actStateName = eachStateList.getName();
				Assert.assertEquals("verifying state name", expStateName, actStateName);

				String stateIdText = String.valueOf(stateId);
				GlobalDatas.getGlobalDataInstance().setStateId(stateIdText);

				break;

			}

		}

	}

	@Given("User adds headers for CityList")
	public void userAddsHeadersForCityList() {

		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User adds request body with state id for city list")
	public void userAddsRequestBodyWithStateIdForCityList() {
		CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getStateId()));
		addPayload(cityList_Input_Pojo);
	}

	@When("User sends {string} request to CityList endpoint")
	public void userSendsRequestToCityListEndpoint(String string) {
		 response = getRequest(string, Endpoints.CITYLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the cityList response message matches {string} and save the city id")
	public void userShouldVerifyTheCityListResponseMessageMatchesAndSaveTheCityId(String expCityName) {
		CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.getcitylist.Datum> cityList = cityList_Output_Pojo.getData();
		for (com.omrbranch.pojo.getcitylist.Datum eachCityList : cityList) {

			String cityName = eachCityList.getName();

			if (cityName.equals("Yercaud")) {
				String actCityName = eachCityList.getName();
				Assert.assertEquals("Verifying city name", expCityName, actCityName);
				int cityIdNum = eachCityList.getId();
				String cityId = String.valueOf(cityIdNum);
				GlobalDatas.getGlobalDataInstance().setCityId(cityId);
				break;
			}

		}

	}

	@Given("User adds headers and bearer authorization for accessing address endpoints")
	public void userAddsHeadersAndBearerAuthorizationForAccessingAddressEndpoints() {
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

	@When("User adds request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void userAddsRequestBodyForAddNewAddress(String string, String string2, String string3, String string4,
			String string5, String string6, String string7, String string8, String string9, String string10) {
		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(string, string2, string3,
				string4, string5,string6, string7, string8, string9, string10);
		addPayload(addUserAddress_Input_Pojo);

	}

	@Then("User sends {string} request to addUserAddress endpoint")
	public void userSendsRequestToAddUserAddressEndpoint(String string) {

		response = getRequest(string, Endpoints.ADDUSERADDRESS);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the addUserAddress response message matches {string} and save the address id")
	public void userShouldVerifyTheAddUserAddressResponseMessageMatchesAndSaveTheAddressId(String expMessage) {

		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		int addressId = addUserAddress_Output_Pojo.getAddress_id();
		String address_Id = String.valueOf(addressId);
		GlobalDatas.getGlobalDataInstance().setAddress_Id(address_Id);
		String actMessage = addUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying address success message", actMessage, expMessage);

	}

	@When("User adds request body to update address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void userAddsRequestBodyToUpdateAddress(String string, String string2, String string3, String string4,
			String string5, String string6, String string7, String string8, String string9, String string10,
			String string11) {

		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(
		(GlobalDatas.getGlobalDataInstance().getAddress_Id()), string2, string3, string4, string5,string6,string7,
				string8, string9, string10, string11);
		addPayload(updateUserAddress_Input_Pojo);
		
		System.out.println("Address id" + (GlobalDatas.getGlobalDataInstance().getAddress_Id()));

	}

	@When("User sends {string} request to updateUserAddress endpoint")
	public void userSendsRequestToUpdateUserAddressEndpoint(String string) {
		response = getRequest(string, Endpoints.UPDATEUSERADDRESS);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the updateUserAddress response message matches {string}")
	public void userShouldVerifyTheUpdateUserAddressResponseMessageMatches(String expMessage) {
		UpdateUserAddress_Output_Pojo updateUserAddress_Output_Pojo = response.as(UpdateUserAddress_Output_Pojo.class);
		String actMessage = updateUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("verifying address update message", actMessage, expMessage);

	}

	@Given("User adds headers and bearer authorization for accessing get address endpoints")
	public void userAddsHeadersAndBearerAuthorizationForAccessingGetAddressEndpoints() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + (GlobalDatas.getGlobalDataInstance().getLogToken()));
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User sends {string} request to GetUserAddress endpoint")
	public void userSendsRequestToGetUserAddressEndpoint(String string) {
		response = getRequest(string, Endpoints.GETUSERADDRESS);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the GetUserAddress response message matches {string}")
	public void userShouldVerifyTheGetUserAddressResponseMessageMatches(String expMessage) {

		GetUserAddress_Output_Pojo getUserAddress_Output_Pojo = response.as(GetUserAddress_Output_Pojo.class);
		String actMessage = getUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying get address success message", actMessage, expMessage);
	}

	@When("User adds request body with address id")
	public void userAddsRequestBodyWithAddressId() {
		DeleteAddress_Input_Pojo deleteAddress_Input_Pojo = new DeleteAddress_Input_Pojo(
				GlobalDatas.getGlobalDataInstance().getAddress_Id());
		addPayload(deleteAddress_Input_Pojo);

	}

	@When("User sends {string} request to DeleteAddress endpoint")
	public void userSendsRequestToDeleteAddressEndpoint(String string) {
		  response = getRequest(string, Endpoints.DELETEADDRESS);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the DeleteAddress response message matches {string}")
	public void userShouldVerifyTheDeleteAddressResponseMessageMatches(String expMessage) {
		DeleteAddress_Output_Pojo deleteAddress_Output_Pojo = response.as(DeleteAddress_Output_Pojo.class);
		String actMessage = deleteAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying delete address message", actMessage, expMessage);
	}

}
