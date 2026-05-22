Feature: User registration in OpenCart

  Scenario Outline: Register a new user account
    Given the user is on the OpenCart home page
    When the user opens the registration page
    And the user completes the registration form with "<firstName>", "<lastName>", "<email>", "<password>", "<newsletter>", "<privacyPolicy>"
    Then the user should see the registration message "<expectedMessage>"

    Examples:
      | firstName | lastName | email                         | password    | newsletter | privacyPolicy | expectedMessage                |
      | Brayan    | Gomez    | brayan{timestamp}@test.com    | Test12345*  | no         | yes           | Your Account Has Been Created! |
      | Mariana   | Perez    | mariana{timestamp}@test.com   | Test12345*  | yes        | yes           | Your Account Has Been Created! |