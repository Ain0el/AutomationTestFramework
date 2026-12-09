@web
Feature: Browse products
  As a visitor
  I want to browse products by category and see their details
  So that I can decide what to buy

  Background:
    Given I open the Demoblaze home page

  @smoke @product
  Scenario Outline: Filter products by category
    When I select the "<category>" category
    Then the product list should contain "<product>"

    Examples:
      | category | product           |
      | Phones   | Samsung galaxy s6 |
      | Laptops  | MacBook air       |
      | Monitors | Apple monitor 24  |

  @product
  Scenario: View the detail of a product
    When I open the product "Samsung galaxy s6"
    Then the product page should show the name "Samsung galaxy s6" and a price containing "$360"
