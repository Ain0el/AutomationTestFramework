@web
Feature: Checkout
  As a shopper
  I want to place an order
  So that I can buy the products in my cart

  Background:
    Given I open the Demoblaze home page
    And I add the product "Samsung galaxy s6" to the cart
    And I open the cart page

  @smoke @checkout
  Scenario: Place an order with complete details
    When I place an order with the following details
      | name      | country   | city    | card             | month | year |
      | QA Tester | Indonesia | Jakarta | 4111111111111111 | 12    | 2027 |
    Then I should see the purchase confirmation "Thank you for your purchase!"
    And the order amount should equal the sum of the added products
    When I confirm the purchase
    Then the purchase confirmation should be closed

  @checkout @negative
  Scenario: Place an order without filling the form
    When I place an order without filling the form
    Then I should see the alert message "Please fill out Name and Creditcard."
