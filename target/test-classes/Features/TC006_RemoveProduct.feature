@api
Feature: Remove Product from cart

  This feature validates the complete flow of selecting a product from a category,
  Remove it from the cart
  
  
  @Login
  Scenario: Get User logtoken from login endpoint
    Given User adds required login headers
    When User adds basic authentication for login
    And User sends "POST" request to the login endpoint
    Then User should verify the status code is 200
    And User should verify the login response body contains firstName "Hariprasath" and save the logtoken


# @cart @clear
 #Scenario: Verify cart is already empty
  #Given User sets bearer authorization for ClearCart endpoint
 #When User sends "GET" request to the ClearCart endpoint
 #Then  User should verify the status code is 200
 #And Verify the response message is "Cart has been cleared."

  @category @fetch
  Scenario: Get Category List and Save Grocery > Fruit & Nuts Subcategory
    Given User sets headers for CategoryList
    When User sends "GET" request to the CategoryList endpoint to remove product
    Then  User should verify the status code is 200
    And Verify the response message in category list is "OK"
    And User saves the category ID in remove product  for main category "Grocery" and subcategory "Fruit & Nuts"

  @product @fetch 
  Scenario: Get Product List for selected category
    Given User sets headers for ProductList to remove product
    When User sets request body to remove product with category ID and page no "0"
    And User sends "POST" request to the ProductList endpoint to remove product
    Then  User should verify the status code is 200
    And Verify the response in remove product contains product "Happilo 100% Natural Premium California Almonds | Premium Badam Giri"
    And Save the variant ID with specification "500 g" in remove product

  @cart @add
  Scenario: Remove product from cart
    Given User sets bearer authorization for AddToCart endpoint to remove product
    When User sets request body using saved variant ID to remove the product from cart
    And User sends "POST" request to the AddToCart endpoint to remove from cart
    Then  User should verify the status code is 200
    And Verify the response message in remove from cart is "Product removed successfully"
