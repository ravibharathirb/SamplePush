package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.addaddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.addaddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.addproductlist.AddProductList_Input_Pojo;
import com.omrbranch.pojo.addproductlist.AddProductList_Output_Pojo;
import com.omrbranch.pojo.cancelorder.CancelOrder_Input_Pojo;
import com.omrbranch.pojo.clearcart.ClearCart_Output_Pojo;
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

public class TC009_CancelOrderStep extends BaseClass {

	Response response;

	@Given("User add header and bearer authorization for accessing clear cart endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingClearCartEndpoints() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + (GlobalDatas.getGlobalDataInstance().getLogToken()));
		lstHeader.add(h1);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User send {string} request for clear cart endpoint")
	public void userSendRequestForClearCartEndpoint(String string) {
		response = getRequest(string, Endpoints.CLEARCART);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the response message {string}")
	public void userShouldVerifyTheResponseMessage(String expMessage) {
		ClearCart_Output_Pojo clearCart_Output_Pojo = response.as(ClearCart_Output_Pojo.class);
		String actMessage = clearCart_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying clear cart success message", expMessage, actMessage);

	}

	@Given("User add headers for category List")
	public void userAddHeadersForCategoryList() {
		initRestAssured();
		addHeader("accept", "application/json");

	}

	@When("User send {string} request for category List endpoint")
	public void userSendRequestForCategoryListEndpoint(String string) {
		response = getRequest(string, Endpoints.CATEGORYLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the category List response message matches {string} and get the category id of main category Name {string} and the sub category Name of {string} saved")
	public void userShouldVerifyTheCategoryListResponseMessageMatchesAndGetTheCategoryIdOfMainCategoryNameAndTheSubCategoryNameOfSaved(
			String expMessage, String string2, String string3) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String actMessage = categoryList_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying category list message", expMessage, actMessage);
		ArrayList<Category> data = categoryList_Output_Pojo.getData();
		for (Category category : data) {
			String name = category.getName();
			if (name.equals(string2)) {
				int mainCatId = category.getId();
				GlobalDatas.getGlobalDataInstance().setMainCatId(mainCatId);

				ArrayList<ChildCatList> child_cat_list = category.getChild_cat_list();
				for (ChildCatList category2 : child_cat_list) {
					String name2 = category2.getName();
					if (name2.equals(string3)) {
						int subCatId = category2.getId();
						String subCatIdText = String.valueOf(subCatId);
						GlobalDatas.getGlobalDataInstance().setSubCatIdText(subCatIdText);
						break;
					}

				}

			}
		}
	}

	@Given("User add headers for product List")
	public void userAddHeadersForProductList() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User add request body for product list with category_id and page no {string}")
	public void userAddRequestBodyForProductListWithCategoryIdAndPageNo(String string) {
		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getSubCatIdText()), string);
		addPayload(productList_Input_Pojo);
	}

	@When("User send {string} request for product List endpoint")
	public void userSendRequestForProductListEndpoint(String string) {
		response = getRequest(string, Endpoints.PRODUCTLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the product List response message matches {string} with product name of {string}  and save variant id with specifications {string}")
	public void userShouldVerifyTheProductListResponseMessageMatchesWithProductNameOfAndSaveVariantIdWithSpecifications(
			String expMessage, String string2, String string3) {

		ProducList_Output_Pojo producList_Output_Pojo = response.as(ProducList_Output_Pojo.class);
		ArrayList<ProductList> data = producList_Output_Pojo.getData();
		for (ProductList productList : data) {
			String name = productList.getName();
			if (name.equals(string2)) {
				String actMessage = producList_Output_Pojo.getMessage();
				Assert.assertEquals("Verifying product list message", expMessage, actMessage);
				ArrayList<Variation> variations = productList.getVariations();
				for (Variation productList2 : variations) {
					String specifications = productList2.getSpecifications();
					if (specifications.equals(string3)) {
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

	@Given("User add header and bearer authorization for accessing add to cart endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingAddToCartEndpoints() {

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

	@When("User add request body for add to cart")
	public void userAddRequestBodyForAddToCart() {
		AddProductList_Input_Pojo addProductList_Input_Pojo = new AddProductList_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getProduct_id()),
				(GlobalDatas.getGlobalDataInstance().getVariation_idText()), "plus");
		addPayload(addProductList_Input_Pojo);
	}

	@When("User send {string} request for add to cart endpoint")
	public void userSendRequestForAddToCartEndpoint(String string) {
		response = getRequest(string, Endpoints.ADDTOCART);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the add to cart response message matches {string}")
	public void userShouldVerifyTheAddToCartResponseMessageMatches(String expMessage) {
		AddProductList_Output_Pojo addProductList_Output_Pojo = response.as(AddProductList_Output_Pojo.class);
		String actMessage = addProductList_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying add to cart success message", actMessage, expMessage);

	}

	@Given("User add header and bearer authorization for accessing get cart endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingGetCartEndpoints() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + (GlobalDatas.getGlobalDataInstance().getLogToken()));
		lstHeader.add(h1);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User send {string} request for get cart endpoint")
	public void userSendRequestForGetCartEndpoint(String string) {
		response = getRequest(string, Endpoints.GETCART);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the get cart response message matches {string} and save the cart id")
	public void userShouldVerifyTheGetCartResponseMessageMatchesAndSaveTheCartId(String expMessage) {
		GetCartItem_Output_Pojo getCartItem_Output_Pojo = response.as(GetCartItem_Output_Pojo.class);
		String actMessage = getCartItem_Output_Pojo.getMessage();
		Assert.assertEquals("Verifyin get cart success message", expMessage, actMessage);
		ArrayList<GetCartItem> data = getCartItem_Output_Pojo.getData();
		for (GetCartItem getCart : data) {
			int cart_id = getCart.getCart_id();
			String CartIDText = String.valueOf(cart_id);
			GlobalDatas.getGlobalDataInstance().setCartIDText(CartIDText);
		}

	}

	@Given("User add header and bearer authorization for accessing address endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingAddressEndpoints() {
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

	@When("User add request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},and {string}")
	public void userAddRequestBodyForAddNewAddressAnd(String string, String string2, String string3, String string4,
			String string5, String string6, String string7, String string8, String string9, String string10) {
		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(string, string2, string3,
				string4, string5, string6, string7, string8, string9, string10);
		addPayload(addUserAddress_Input_Pojo);
	}

	@When("User send {string} request for addUserAddress endpoint")
	public void userSendRequestForAddUserAddressEndpoint(String string) {
		response = getRequest(string, Endpoints.ADDUSERADDRESS);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the addUserAddress response message matches with {string} and save the address id")
	public void userShouldVerifyTheAddUserAddressResponseMessageMatchesWithAndSaveTheAddressId(String expMessage) {
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		int addressId = addUserAddress_Output_Pojo.getAddress_id();
		String address_Id = String.valueOf(addressId);
		GlobalDatas.getGlobalDataInstance().setAddress_Id(address_Id);
		String actMessage = addUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying address success message", actMessage, expMessage);

	}

	@Given("User add header and bearer authorization for accessing set address endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingSetAddressEndpoints() {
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

	@When("User add request body for set address product")
	public void userAddRequestBodyForSetAddressProduct() {
		SetAddress_Input_Pojo setAddress_Input_Pojo = new SetAddress_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getAddress_Id()),
				(GlobalDatas.getGlobalDataInstance().getCartIDText()));
		addPayload(setAddress_Input_Pojo);
	}

	@When("User send {string} request for set address endpoint")
	public void userSendRequestForSetAddressEndpoint(String string) {
		response = getRequest(string, Endpoints.SETADDRESS);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the set address response message matches {string}")
	public void userShouldVerifyTheSetAddressResponseMessageMatches(String expMessage) {
		SetAddress_Output_Pojo setAddress_Output_Pojo = response.as(SetAddress_Output_Pojo.class);
		String actMessage = setAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying set address success message", expMessage, actMessage);

	}

	@Given("User add header and bearer authorization for accessing create order endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingCreateOrderEndpoints() {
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

	@When("User add request body for create order product")
	public void userAddRequestBodyForCreateOrderProduct(io.cucumber.datatable.DataTable dataTable) {

		List<Map<String, String>> asMaps = dataTable.asMaps();
		Map<String, String> cardDetails = asMaps.get(0);
		String paymentMethod = cardDetails.get("PaymentMethod");
		String cardNo = cardDetails.get("CardNo");
		String cardType = cardDetails.get("CardType");
		String year = cardDetails.get("Year");
		String month = cardDetails.get("Month");
		String cvv = cardDetails.get("CVV");

		CreateOrder_Input_Pojo createOrder_Input_Pojo = new CreateOrder_Input_Pojo(paymentMethod, cardNo, cardType,
				year, month, cvv);
		addPayload(createOrder_Input_Pojo);
		System.out.println(createOrder_Input_Pojo);

	}

	@When("User send {string} request for create order endpoint")
	public void userSendRequestForCreateOrderEndpoint(String string) {
		
		response = getRequest(string, Endpoints.CREATEORDER);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
		printResponse(response);
	}

	@Then("User should verify the create order response message matches {string} and save the order id")
	public void userShouldVerifyTheCreateOrderResponseMessageMatchesAndSaveTheOrderId(String expMessage) {
		CreateOrder_Output_Pojo createOrder_Output_Pojo = response.as(CreateOrder_Output_Pojo.class);
		String actMessage = createOrder_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying create order success message", expMessage, actMessage);
		CreateOrder data = createOrder_Output_Pojo.getData();
		int orderId = data.getId();
		String orderIdText = String.valueOf(orderId);
		GlobalDatas.getGlobalDataInstance().setOrderIdText(orderIdText);
	}

	@Given("User add header and bearer authorization for accessing cancel Order endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingCancelOrderEndpoints() {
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

	@When("User add request body for cancel Order")
	public void userAddRequestBodyForCancelOrder() {
		CancelOrder_Input_Pojo cancelOrder_Input_Pojo=new CancelOrder_Input_Pojo((GlobalDatas.getGlobalDataInstance().getOrderIdText()));
		addPayload(cancelOrder_Input_Pojo);
		
		
	}

	@When("User send {string} request for cancel order endpoint")
	public void userSendRequestForCancelOrderEndpoint(String string) {
		
		 response = getRequest(string, Endpoints.CANCELORDER);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the cancel order response message matches {string}")
	public void userShouldVerifyTheCancelOrderResponseMessageMatches(String expMessage) {
	
	CreateOrder_Output_Pojo createOrder_Output_Pojo = response.as(CreateOrder_Output_Pojo.class);
	String actMessage = createOrder_Output_Pojo.getMessage();
	Assert.assertEquals("Verifying cancel order success message", expMessage, actMessage);
	}

}
