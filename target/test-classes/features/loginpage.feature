Feature: Login Functionality for E-Commerce Website

  As as user of the OpenCart website
  I want to be able to log in with my account
  So that I can access my account-related feature and manage my orders

  Background:
    Given I am on the OpenCart Login page

  Scenario: Successful login with valid credentials
    Given I have entered valid username and password
    When I click on the login button
    Then I should be logged in successfully

    Scenario Outline: Unsuccessful login with invalid or empty credentials
      Given I have entered invalid "<username>" and "<password>"
      When I click on the login button
      Then  I should see an error message indicating "<error_message>"
      Examples:
        | username          | password        | error_message                                         |
        | invalid@email.com | invalidpassword | Warning : No match for E-mail address and/or password |
        | abccc             | validpassword   | Warning : No match for E-mail address and/or password |
        | invalid@email.com | validpassword   | Warning : No match for E-mail address and/or password |

  Scenario: Navigating to the forgotten password page
    When I click on the "Forgotten password" link
    Then I should be redirectecd to the password reset page