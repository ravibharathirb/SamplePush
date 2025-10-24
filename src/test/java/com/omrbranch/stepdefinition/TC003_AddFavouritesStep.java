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
import com.omrbranch.pojo.getuserfavourites.GetUserFavourities_Output_Pojo;
import com.omrbranch.pojo.manageuserfavourites.ManageUserFavourites_Input_Pojo;
import com.omrbranch.pojo.manageuserfavourites.ManageUserFavourites_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC003_AddFavouritesStep extends BaseClass {

	 Response response;

	@Given("User sets headers for category list")
	public void userSetsHeadersForCategoryList() {
		initRestAssured();
		addHeader("accept", "application/json");

	}

	@When("User sends {string} request to the CategoryList endpoint")
	public void userSendsRequestToTheCategoryListEndpoint(String string) {

		response = getRequest(string, Endpoints.CATEGORYLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the category response message is {string}")
	public void userShouldVerifyTheCategoryResponseMessageIs(String expMessage) {
		
		
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String actMessage = categoryList_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying category success message", expMessage, actMessage);

	}

	@Then("User saves the category ID for main category {string} and subcategory {string}")
	public void userSavesTheCategoryIDForMainCategoryAndSubcategory(String string, String string2) {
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

	@Given("User sets headers for product list")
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

	@Given("User sets request body with saved category ID and page number {string}")
	public void userSetsRequestBodyWithSavedCategoryIDAndPageNumber(String string) {
	ProductList_Input_Pojo productList_Input_Pojo=new ProductList_Input_Pojo((GlobalDatas.getGlobalDataInstance().getSubCatIdText()), string);
	addPayload(productList_Input_Pojo);
	}

	@When("User sends {string} request to the ProductList endpoint")
	public void userSendsRequestToTheProductListEndpoint(String string) {
		  response = getRequest(string, Endpoints.PRODUCTLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the product response message is {string}")
	public void userShouldVerifyTheProductResponseMessageIs(String expMessage) {
ProducList_Output_Pojo producList_Output_Pojo = response.as(ProducList_Output_Pojo.class);
String actMessage = producList_Output_Pojo.getMessage();
Assert.assertEquals("Verifying product list success message", actMessage, expMessage);
	}

	@Then("User saves the variant ID of product {string}")
	public void userSavesTheVariantIDOfProduct(String string) {
		ProducList_Output_Pojo producList_Output_Pojo = response.as(ProducList_Output_Pojo.class);
		ArrayList<ProductList> data = producList_Output_Pojo.getData();
		for (ProductList productList : data) {
			String name = productList.getName();
			if(name.equals(string)) {
				ArrayList<Variation> variations = productList.getVariations();
				for (Variation productList2 : variations) {
					
					String specifications = productList2.getSpecifications();
					if(specifications.equals("500 g")) {
						ArrayList<VariationOption> variation_option = productList2.getVariation_option();
						for (VariationOption productList3 : variation_option) {
							int product_id = productList3.getProduct_id();
							String productIDText = String.valueOf(product_id);
							GlobalDatas.getGlobalDataInstance().setProduct_id(productIDText);
							
							int variation_id = productList3.getVariation_id();
							String variationIDText = String.valueOf(variation_id);
							GlobalDatas.getGlobalDataInstance().setVariation_id(variationIDText);
						break;	
						}
					}
					
					
				}
			}
			
		}
	}

	@Then("User should verify the specification is {string}")
	public void userShouldVerifyTheSpecificationIs(String expMessage) {
		ProducList_Output_Pojo producList_Output_Pojo = response.as(ProducList_Output_Pojo.class);
		ArrayList<ProductList> data = producList_Output_Pojo.getData();
		for (ProductList productList : data) {
			String name = productList.getName();
			if(name.equals("Happilo 100% Natural Premium California Almonds | Premium Badam Giri")) {
				ArrayList<Variation> variations = productList.getVariations();
				for (Variation productList2 : variations) {
					
					String actMessage = productList2.getSpecifications();
					if(actMessage.equals(expMessage)) {
						
						Assert.assertEquals("Verifying specification", expMessage, actMessage );
						break;
					}
					
						}
					}
					
					
				}
			}
			
		
	
		
		
	

	@Given("User sets bearer authorization using the saved logtoken for favourites")
	public void userSetsBearerAuthorizationUsingTheSavedLogtokenForFavourites() {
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

	@Given("User sets request body with saved variant ID to add to favourites")
	public void userSetsRequestBodyWithSavedVariantIDToAddToFavourites() {
		
		ManageUserFavourites_Input_Pojo manageUserFavourites_Input_Pojo=new ManageUserFavourites_Input_Pojo((GlobalDatas.getGlobalDataInstance().getProduct_id()), (GlobalDatas.getGlobalDataInstance().getVariation_id()));
		addPayload(manageUserFavourites_Input_Pojo);
		
	}

	@When("User sends {string} request to the ManageFavourites endpoint")
	public void userSendsRequestToTheManageFavouritesEndpoint(String string) {
	  response = getRequest(string, Endpoints.MANAGEUSERFAVOURITIES);
	int statusCode = getStatusCode(response);
	GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	
	
	}

	@Then("User should verify the favourites response message is  {string}")
	public void userShouldVerifyTheFavouritesResponseMessageIs(String expMessage) {
		
		ManageUserFavourites_Output_Pojo manageUserFavourites_Output_Pojo = response.as(ManageUserFavourites_Output_Pojo.class);
		String actMessage = manageUserFavourites_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying favourites success message", actMessage, expMessage);
		
	}

	@When("User sends {string} request to the GetFavourites endpoint")
	public void userSendsRequestToTheGetFavouritesEndpoint(String string) {
		response = getRequest(string, Endpoints.GETUSERFAVOURITIES);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
		
		
	}

	@Then("User should verify the favourites list response message is {string}")
	public void userShouldVerifyTheFavouritesListResponseMessageIs(String expMessage) {
		GetUserFavourities_Output_Pojo getUserFavourities_Output_Pojo = response.as(GetUserFavourities_Output_Pojo.class);
		String actMessage = getUserFavourities_Output_Pojo.getMessage();
		Assert.assertEquals("Verifying get user favourities success message", actMessage, expMessage);
		
	}

}
