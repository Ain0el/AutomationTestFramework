@web
Feature: Sign up and login on Demoblaze
  As a visitor
  I want to create an account and log in
  So that I can shop on the store

  Background:
    Given I open the Demoblaze home page

  @smoke @signup
  Scenario: Sign up with a new username
    When I sign up with a new random username and password
    Then I should see the alert message "Sign up successful."

  @signup @negative
  Scenario: Sign up with a username that is already registered
    Given a registered user exists
    When I try to sign up again with the same username
    Then I should see the alert message "This user already exist."

  @smoke @login
  Scenario: Login with valid credentials
    Given a registered user exists
    When I log in with the registered credentials
    Then I should see the welcome message for the registered user

  @login @negative
  Scenario: Login with a wrong password
    Given a registered user exists
    When I try to log in with the registered username and password "wrong-password"
    Then I should see the alert message "Wrong password."

  @login @negative
  Scenario Outline: Login with invalid input
    When I try to log in with username "<username>" and password "<password>"
    Then I should see the alert message "<message>"

    Examples:
      | username             | password | message                              |
      | not_registered_user9 | secret   | User does not exist.                 |
      |                      |          | Please fill out Username and Password. |

  @login
  Scenario: Logout after login
    Given a registered user exists
    And I log in with the registered credentials
    When I log out
    Then I should see the login link
