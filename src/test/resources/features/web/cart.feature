@web
Feature: Shopping cart
  As a shopper
  I want to manage the products in my cart
  So that I only buy what I need

  Background:
    Given I open the Demoblaze home page

  @smoke @cart
  Scenario: Add a product to the cart
    When I open the product "Samsung galaxy s6"
    And I add the current product to the cart
    Then I should see the alert message "Product added"
    When I open the cart page
    Then the cart should contain "Samsung galaxy s6"

  @cart
  Scenario: Add multiple products and check the cart total
    Given I add the product "Samsung galaxy s6" to the cart
    And I add the product "Nokia lumia 1520" to the cart
    When I open the cart page
    Then the cart should contain "Samsung galaxy s6"
    And the cart should contain "Nokia lumia 1520"
    And the cart total should equal the sum of the added products

  @cart
  Scenario: Remove a product from the cart
    Given I add the product "Samsung galaxy s6" to the cart
    And I open the cart page
    When I remove "Samsung galaxy s6" from the cart
    Then the cart should not contain "Samsung galaxy s6"
