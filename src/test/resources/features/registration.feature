@Register @Smoke
Feature: To verify the Registration functionality in NopeCommerce website

  Background:
    Given the user directed to the NopCommerce Website page
    And the user directed to the Register page contains "Register"

  @ValidRegistration @Smoke @Sanity
  Scenario: Registration validation with valid data in NopCommerce website
    When the user enters the valid data in compulsory fields "jagan","p","jagan609@gmail.com","jagan@123","jagan@123"
    And the user clicks the Register button
    Then the system display successful registration message "Your registration completed"

  @InvalidRegistration @Regression
  Scenario: Registration with invalid data
    When the user enters the already registered email with change of other fields
      | fname  | lname | email              | password     | confirmPassword |
      | mahesh | ch    | jagan609@gmail.com | mahesh@123   | mahesh@123      |
      | ravi   | p     | jagan509@gmail.com | yeswanth@124 | yeswanth@124    |
    And the user clicks the Register button
    Then the system displays the message "The specified email already exists"

  @InsufficientRegistration @Sanity
  Scenario Outline: Registering with insufficient data
    When the user enters insufficient data "<fname>" "<lname>" "<email>" "<password>" "<confirm_pass>"
    And the user clicks the Register button
    Then the system displays the requirment fields
    Examples:
      | fname | lname | email             | password  | confirm_pass |
      | satya | v     |                   | satya@123 | satya@123    |
      | hari  |       | harii07@gmail.com | hari@07   | hari@07      |
