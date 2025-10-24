package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.addaddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.addaddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder;
import com.omrbranch.pojo.createorder.CreateOrder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.getcartitem.GetCartItem;
import com.omrbranch.pojo.getcartitem.GetCartItem_Output_Pojo;
import com.omrbranch.pojo.getcategory.Category;
import com.omrbranch.pojo.getcategory.CategoryList_Output_Pojo;
import com.omrbranch.pojo.getcategory.ChildCatList;
import com.omrbranch.pojo.getproductlist.ProducList_Output_Pojo;
import com.omrbranch.pojo.getproductlist.ProductList;
import com.omrbranch.pojo.getproductlist.ProductList_Input_Pojo;
import com.omrbranch.pojo.getproductlist.Variation;
import com.omrbranch.pojo.getproductlist.VariationOption;
import com.omrbranch.pojo.setaddress.SetAddress_Input_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC007_CreateOrderByCategory extends BaseClass {
	Response response;

	@When("User should sends {string} request to the CategoryList endpoint")
	public void userShouldSendsRequestToTheCategoryListEndpoint(String string) {
		response = getRequest(string, Endpoints.CATEGORYLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should Verify the response message in category is {string}")
	public void userShouldVerifyTheResponseMessageInCategoryIs(String expMessage) {

		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String actMessage = categoryList_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying category message", expMessage, actMessage);

	}

	@Then("User should saves the category ID for main category {string} and subcategory {string}")
	public void userShouldSavesTheCategoryIDForMainCategoryAndSubcategory(String string, String string2) {

		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		ArrayList<Category> data = categoryList_Output_Pojo.getData();
		for (Category category : data) {
			String name = category.getName();
			if (name.equals(string)) {
				int mainCatId = category.getId();
				GlobalDatas.getGlobalDataInstance().setMainCatId(mainCatId);

				ArrayList<ChildCatList> child_cat_list = category.getChild_cat_list();
				for (ChildCatList category2 : child_cat_list) {
					String name2 = category2.getName();
					if (name2.equals(string2)) {
						int subCatId = category2.getId();
						String subCatIdText = String.valueOf(subCatId);
						GlobalDatas.getGlobalDataInstance().setSubCatIdText(subCatIdText);
						break;
					}

				}

			}
		}
	}

	@Given("User should sets headers for ProductList")
	public void userShouldSetsHeadersForProductList() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User should sets request body with category ID and page no {string}")
	public void userShouldSetsRequestBodyWithCategoryIDAndPageNo(String string) {

		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getSubCatIdText()), string);
		addPayload(productList_Input_Pojo);

	}

	@When("User should sends {string} request to the ProductList endpoint")
	public void userShouldSendsRequestToTheProductListEndpoint(String string) {

		response = getRequest(string, Endpoints.PRODUCTLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should Verify the response contains product {string}")
	public void userShouldVerifyTheResponseContainsProduct(String expName) {
		ProducList_Output_Pojo producList_Output_Pojo = response.as(ProducList_Output_Pojo.class);
		ArrayList<ProductList> data = producList_Output_Pojo.getData();
		for (ProductList productList : data) {
			String name = productList.getName();
			if (name.equals(expName)) {
				String actName = productList.getName();
				Assert.assertEquals("Verifying product message", actName, expName);
				break;

			}

		}
	}
	@Then("User should Save the variant ID with specification {string}")
	public void userShouldSaveTheVariantIDWithSpecification(String string) {
		ProducList_Output_Pojo producList_Output_Pojo = response.as(ProducList_Output_Pojo.class);
		ArrayList<ProductList> data = producList_Output_Pojo.getData();
		for (ProductList productList : data) {
			String name = productList.getName();
			if (name.equals("Happilo 100% Natural Premium California Almonds | Premium Badam Giri")) {
				ArrayList<Variation> variations = productList.getVariations();
				for (Variation productList2 : variations) {
					String specifications = productList2.getSpecifications();
					if (specifications.equals(string)) {
						ArrayList<VariationOption> variation_option = productList2.getVariation_option();

						for (VariationOption productList3 : variation_option) {
							int variation_id = productList3.getVariation_id();
							String variation_idText = String.valueOf(variation_id);
							GlobalDatas.getGlobalDataInstance().setVariation_idText(variation_idText);

						}
					}

				}
			}

		}
	}



	
	

	@Given("User sets bearer authorization for GetCart endpoint")
	public void userSetsBearerAuthorizationForGetCartEndpoint() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + (GlobalDatas.getGlobalDataInstance().getLogToken()));
		lstHeader.add(h1);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User sends {string} request to the GetCart endpoint")
	public void userSendsRequestToTheGetCartEndpoint(String string) {
		response = getRequest(string, Endpoints.GETCART);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the response message in get cart item is {string}")
	public void verifyTheResponseMessageInGetCartItemIs(String expMessage) {
		GetCartItem_Output_Pojo getCartItem_Output_Pojo = response.as(GetCartItem_Output_Pojo.class);
		String actMessage = getCartItem_Output_Pojo.getMessage();
		Assert.assertEquals("Verifyin get cart success message", expMessage, actMessage);
	}

	@Then("Save the cart ID")
	public void saveTheCartID() {
		GetCartItem_Output_Pojo getCartItem_Output_Pojo = response.as(GetCartItem_Output_Pojo.class);
		ArrayList<GetCartItem> data = getCartItem_Output_Pojo.getData();
		for (GetCartItem getCart : data) {
			int cart_id = getCart.getCart_id();
			String CartIDText = String.valueOf(cart_id);
			GlobalDatas.getGlobalDataInstance().setCartIDText(CartIDText);
		}

	}

	@Given("User sets bearer authorization for Address endpoint")
	public void userSetsBearerAuthorizationForAddressEndpoint() {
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

	@When("User sets request body to add address {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void userSetsRequestBodyToAddAddress(String string, String string2, String string3, String string4,
			String string5, String string6, String string7, String string8, String string9, String string10) {
		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(string, string2, string3,
				string4, string5, string6, string7, string8, string9, string10);
		addPayload(addUserAddress_Input_Pojo);
	}

	@When("User sends {string} request to the AddUserAddress endpoint")
	public void userSendsRequestToTheAddUserAddressEndpoint(String string) {

		response = getRequest(string, Endpoints.ADDUSERADDRESS);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}
	

	@Then("verify the addUserAddress response message matches {string} and save the address id")
	public void verifyTheAddUserAddressResponseMessageMatchesAndSaveTheAddressId(String expMessage) {

		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		int addressId = addUserAddress_Output_Pojo.getAddress_id();
		String address_Id = String.valueOf(addressId);
		GlobalDatas.getGlobalDataInstance().setAddress_Id(address_Id);
		String actMessage = addUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying address success message", actMessage, expMessage);

	}




	@Given("User sets bearer authorization for SetAddress endpoint")
	public void userSetsBearerAuthorizationForSetAddressEndpoint() {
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

	@When("User sets request body with saved address ID and cart ID")
	public void userSetsRequestBodyWithSavedAddressIDAndCartID() {
		SetAddress_Input_Pojo setAddress_Input_Pojo = new SetAddress_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getAddress_Id()),
				(GlobalDatas.getGlobalDataInstance().getCartIDText()));
		addPayload(setAddress_Input_Pojo);
	}

	@When("User sends {string} request to the SetAddress endpoint")
	public void userSendsRequestToTheSetAddressEndpoint(String string) {
		response = getRequest(string, Endpoints.SETADDRESS);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the response message in set address is {string}")
	public void verifyTheResponseMessageInSetAddressIs(String expMessage) {
		SetAddress_Output_Pojo setAddress_Output_Pojo = response.as(SetAddress_Output_Pojo.class);
		String actMessage = setAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying set address success message", expMessage, actMessage);

	}

	@Given("User sets bearer authorization for CreateOrder endpoint")
	public void userSetsBearerAuthorizationForCreateOrderEndpoint() {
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

	@When("User sets request body to create order with {string}, {string}, {string}, {string}, {string}, {string}")
	public void userSetsRequestBodyToCreateOrderWith(String string, String string2, String string3, String string4,
			String string5, String string6) {
		CreateOrder_Input_Pojo createOrder_Input_Pojo = new CreateOrder_Input_Pojo(string, string2, string3, string4,
				string5, string6);
		addPayload(createOrder_Input_Pojo);

	}

	@When("User sends {string} request to the CreateOrder endpoint")
	public void userSendsRequestToTheCreateOrderEndpoint(String string) {
		response = getRequest(string, Endpoints.CREATEORDER);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the response message is {string} and save the order id")
	public void verifyTheResponseMessageIsAndSaveTheOrderId(String expMessage) {
		CreateOrder_Output_Pojo createOrder_Output_Pojo = response.as(CreateOrder_Output_Pojo.class);
		String actMessage = createOrder_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying create order success message", expMessage, actMessage);
		CreateOrder data = createOrder_Output_Pojo.getData();
		int order_no = data.getOrder_no();
		GlobalDatas.getGlobalDataInstance().setOrder_no(order_no);
		System.out.println("Order No is " + "  " + order_no);

	}

}
