Feature: Login Functionality

  @Regg
  Scenario: Verify login functionality
    When User enter valid user id
    And User enter valid password
    And User click on login button
    Then Validate user navigate on home page

    @Regg
    Scenario Outline: Verify login functionality with invalid credential
      When User enter invalid "<id>" and "<password>"
      And User click on login button
      Then Validate display error massage

      Examples:
      |id|password|
      |Adminn|admim1234|
      |AdminK|admin123K|
      |adminG|admin1235|



