@SearchFunctionality
Feature: To verify the Search functionality in NopeCommerce website

  @Smoke @Sanity @ValidSearch
  Scenario Outline:Search functionality validation with valid products in NopCommerce website
    Given the user directed to the NopCommerce Website page
    When the user enters product in search bar "<product>"
    And the user clicks the search button
    Then the user will finds the product which he enters
    Examples:
      | product                      |
      | Apple iPhone 16 128GB        |
      | Asus Laptop                  |


  @Smoke @Sanity @InValidSearch
  Scenario Outline:Search functionality validation with invalid products in NopCommerce website
    Given the user directed to the NopCommerce Website page
    When the user enters product in search bar "<product>"
    And the user clicks the search button
    Then the user will finds the "<message>"
    Examples:
      | product | message                                            |
      | bike    | No products were found that matched your criteria. |



