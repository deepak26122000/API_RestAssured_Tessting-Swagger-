Feature: Gets all the Product From  the Api

  Scenario: Verify the get api for the Products
    Given I hit the url of get products api endpoints
    When I pass the url of products in the request
    Then I Receive status code as 200