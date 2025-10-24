package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.getcategory.Category;
import com.omrbranch.pojo.getcategory.CategoryList_Output_Pojo;
import com.omrbranch.pojo.getcategory.ChildCatList;
import com.omrbranch.pojo.getproductlist.ProducList_Output_Pojo;
import com.omrbranch.pojo.getproductlist.ProductList;
import com.omrbranch.pojo.getproductlist.ProductList_Input_Pojo;
import com.omrbranch.pojo.getproductlist.Variation;
import com.omrbranch.pojo.getproductlist.VariationOption;
import com.omrbranch.pojo.removeproductlist.RemoveProductList_Input_Pojo;
import com.omrbranch.pojo.removeproductlist.RemoveProductList_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC006_RemoveProductStep extends BaseClass {

	Response response;

	@When("User sends {string} request to the CategoryList endpoint to remove product")
	public void userSendsRequestToTheCategoryListEndpointToRemoveProduct(String string) {
		response = getRequest(string, Endpoints.CATEGORYLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the response message in category list is {string}")
	public void verifyTheResponseMessageInCategoryListIs(String expMessage) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String actMessage = categoryList_Output_Pojo.getMessage();

		Assert.assertEquals("Verifying category message", actMessage, expMessage);

	}

	@Given("User sets headers for ProductList to remove product")
	public void userSetsHeadersForProductListToRemoveProduct() {

		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User sets request body to remove product with category ID and page no {string}")
	public void userSetsRequestBodyToRemoveProductWithCategoryIDAndPageNo(String string) {
		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getSubCatIdText()), string);
		addPayload(productList_Input_Pojo);
	}

	@Then("User saves the category ID in remove product  for main category {string} and subcategory {string}")
	public void userSavesTheCategoryIDInRemoveProductForMainCategoryAndSubcategory(String string, String string2) {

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

	@When("User sends {string} request to the ProductList endpoint to remove product")
	public void userSendsRequestToTheProductListEndpointToRemoveProduct(String string) {
		response = getRequest(string, Endpoints.PRODUCTLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the response in remove product contains product {string}")
	public void verifyTheResponseInRemoveProductContainsProduct(String expName) {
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

	@Then("Save the variant ID with specification {string} in remove product")
	public void saveTheVariantIDWithSpecificationInRemoveProduct(String string) {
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


	@Given("User sets bearer authorization for AddToCart endpoint to remove product")
	public void userSetsBearerAuthorizationForAddToCartEndpointToRemoveProduct() {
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



	
	@When("User sets request body using saved variant ID to remove the product from cart")
	public void userSetsRequestBodyUsingSavedVariantIDToRemoveTheProductFromCart() {
		RemoveProductList_Input_Pojo removeProductList_Input_Pojo = new RemoveProductList_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getProduct_id()),
				(GlobalDatas.getGlobalDataInstance().getVariation_idText()), "minus");

		addPayload(removeProductList_Input_Pojo);
	}

	
	

	@When("User sends {string} request to the AddToCart endpoint to remove from cart")
	public void userSendsRequestToTheAddToCartEndpointToRemoveFromCart(String string) {
		response = getRequest(string, Endpoints.ADDTOCART);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}



	@Then("Verify the response message in remove from cart is {string}")
	public void verifyTheResponseMessageInRemoveFromCartIs(String expMessage) {

	RemoveProductList_Output_Pojo removeProductList_Output_Pojo = response.as(RemoveProductList_Output_Pojo.class);
	String actMessage = removeProductList_Output_Pojo.getMessage();
	System.out.println("Actual message" + actMessage);
	Assert.assertEquals("Verifying remove from cart success message", expMessage, actMessage);
	
	}



}


