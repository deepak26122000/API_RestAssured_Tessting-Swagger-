Feature: Add a pet with nested object and array
@test
  Scenario: Create a pet with category and tags
    Given I set up the pet with details
      | id | name  | status    |
      | 10 | Tommy | available |
    And I set up the category
      | id  | name |
      | 101 | Dogs |
    And I set up the photoUrls
      | photoUrls |
      | string    |
      | Deepu     |
  And I set up the tags
      | id  | name     |
      | 201 | Puppy    |
      | 202 | Friendly |
    When I send a POST request
    Then the response code should be correct
