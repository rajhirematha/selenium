Feature: Login functionality
  As a user
  I want to login to the application
  So that I can access my account

  Scenario: Successful login
    Given I am on the login page
    When I enter username "user" and password "password"
    And I click the login button
    Then I should see the welcome message "Welcome Back!"

  Scenario: Unsuccessful login
    Given I am on the login page
    When I enter username "invalid" and password "invalid"
    And I click the login button
    Then I should see the error message "Invalid credentials"
