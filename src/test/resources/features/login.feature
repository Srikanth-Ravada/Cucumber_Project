@Login @Smoke
Feature: To verify the login functionality in NopeCommerce website

  Background:
    Given the user directed to the NopCommerce Website page
    And the user directed to the login page contains "Welcome, Please Sign In!"

  @ValidLogin @Smoke
  Scenario: Login validation with valid credentials
    When the user enters valid login credentials
      | email    | jagan609@gmail.com |
      | password | jagan@123          |
    And the user clicks the login button
    Then the system directed to his account contains "My account" link

  @InvalidLogin @Regression
  Scenario Outline: Login validation with invalid credentials
    When the user enters invalid login credentials "<mail>" "<password>"
    And the user clicks the login button
    Then the system displays message No customer account found message
    Examples:
      | mail               | password  |
      | sudhan07@gmail.com | sudhan@07 |
      | teja123@gmail.com  | teja@123  |

