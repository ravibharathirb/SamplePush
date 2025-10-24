package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.addproductlist.AddProductList_Input_Pojo;
import com.omrbranch.pojo.addproductlist.AddProductList_Output_Pojo;
import com.omrbranch.pojo.clearcart.ClearCart_Output_Pojo;
import com.omrbranch.pojo.getcategory.Category;
import com.omrbranch.pojo.getcategory.CategoryList_Output_Pojo;
import com.omrbranch.pojo.getcategory.ChildCatList;
import com.omrbranch.pojo.getproductlist.ProducList_Output_Pojo;
import com.omrbranch.pojo.getproductlist.ProductList;
import com.omrbranch.pojo.getproductlist.ProductList_Input_Pojo;
import com.omrbranch.pojo.getproductlist.Variation;
import com.omrbranch.pojo.getproductlist.VariationOption;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC005_AddProductStep extends BaseClass {

	Response response;

	@Given("User sets bearer authorization for ClearCart endpoint")
	public void userSetsBearerAuthorizationForClearCartEndpoint() {

		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + (GlobalDatas.getGlobalDataInstance().getLogToken()));
		lstHeader.add(h1);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User sends {string} request to the ClearCart endpoint")
	public void userSendsRequestToTheClearCartEndpoint(String string) {
		response = getRequest(string, Endpoints.CLEARCART);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the response message is {string}")
	public void verifyTheResponseMessageIs(String expMessage) {

		
		

		ClearCart_Output_Pojo clearCart_Output_Pojo = response.as(ClearCart_Output_Pojo.class);
		String actMessage = clearCart_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying clear cart success message", expMessage, actMessage);
	}

	@Given("User sets headers for CategoryList")
	public void userSetsHeadersForCategoryList() {
		initRestAssured();
		addHeader("accept", "application/json");

	}

	@When("User sends {string} request to CategoryList endpoint")
	public void userSendsRequestToCategoryListEndpoint(String string) {

		response = getRequest(string, Endpoints.CATEGORYLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the response message in category is {string}")
	public void verifyTheResponseMessageInCategoryIs(String expMessage) {
		
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String actMessage = categoryList_Output_Pojo.getMessage();
		
		Assert.assertEquals("Verifying category message", actMessage, expMessage);
		
		
	}


	@Then("User saves the category ID for the main category {string} and subcategory {string}")
	public void userSavesTheCategoryIDForTheMainCategoryAndSubcategory(String string, String string2) {
		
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
					if(name2.equals(string2)) {
						int subCatId = category2.getId();
						String subCatIdText = String.valueOf(subCatId);
						GlobalDatas.getGlobalDataInstance().setSubCatIdText(subCatIdText);
					break;
					}
					
				}
				

			}
		}

		
	}





	

	@Given("User sets headers for ProductList")
	public void userSetsHeadersForProductList() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User sets request body with category ID and page no {string}")
	public void userSetsRequestBodyWithCategoryIDAndPageNo(String string) {
		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getSubCatIdText()), string);
		addPayload(productList_Input_Pojo);
	System.out.println("cat" + (GlobalDatas.getGlobalDataInstance().getSubCatIdText()));
	}

	@When("User sends {string} request to ProductList endpoint")
	public void userSendsRequestToProductListEndpoint(String string) {
		 response = getRequest(string, Endpoints.PRODUCTLIST);
			int statusCode = getStatusCode(response);
			GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}



	
	
	

	@Then("Verify the response contains product {string}")
	public void verifyTheResponseContainsProduct(String expName) {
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

	@Then("Save the variant ID with specification {string}")
	public void saveTheVariantIDWithSpecification(String string) {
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

	@Given("User sets bearer authorization for AddToCart endpoint")
	public void userSetsBearerAuthorizationForAddToCartEndpoint() {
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

	@When("User sets request body using saved variant ID")
	public void userSetsRequestBodyUsingSavedVariantID() {
		AddProductList_Input_Pojo addProductList_Input_Pojo = new AddProductList_Input_Pojo(
				(GlobalDatas.getGlobalDataInstance().getProduct_id()),
				(GlobalDatas.getGlobalDataInstance().getVariation_idText()), "plus");
		addPayload(addProductList_Input_Pojo);
		System.out.println("Product ID = " + GlobalDatas.getGlobalDataInstance().getProduct_id());
		System.out.println("Variation ID = " + GlobalDatas.getGlobalDataInstance().getVariation_idText());
	}

	@When("User sends {string} request to the AddToCart endpoint")
	public void userSendsRequestToTheAddToCartEndpoint(String string) {
		response = getRequest(string, Endpoints.ADDTOCART);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}


	@Then("Verify the response message in add to cart is {string}")
	public void verifyTheResponseMessageInAddToCartIs(String expMessage) {
		
		AddProductList_Output_Pojo addProductList_Output_Pojo = response.as(AddProductList_Output_Pojo.class);
		String actMessage = addProductList_Output_Pojo.getMessage();
		
		Assert.assertEquals("Verifying add to cart success message", actMessage, expMessage);
	}



}
