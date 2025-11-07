Feature: Test OHRM CRM

  Background:
    Given user open a Ohrm url

  @LoginPage @SachinG @Regression
  Scenario: Test Login Functionality
    When user enter valid username and password
    Then user click on login button
