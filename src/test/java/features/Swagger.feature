Feature: Pet API Testing
@create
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

  @update
  Scenario: Update an existing pet
    Given I Update the pet with details
      | id | name | status  |
      | 10 | Jyo  | pending |
    And I Update the category
      | id  | name |
      | 101 | cats |
    And I Update the photoUrls
      | photoUrls |
      | string    |
      | Deepu     |
    And I update the tags
      | id  | name     |
      | 201 | Yashu    |
      | 202 | Friendly |
    When I send a PUT request
    Then the Update responce code should be correct

  @status
  Scenario Outline: Get all pets by status
    When I retrieve pets with status "<status>"
    Then the GET response code should be correct

    Examples:
      | status     |
      | available  |
      | pending    |
      | sold       |

  @upload
  Scenario: Upload an image for a pet
    Given I have a pet with ID 101
    And I set additional metadata "My pet image"
    And I select an image file "src/main/resources/image.jpg"
    When I upload the image to the pet
    Then the response code should be 200

