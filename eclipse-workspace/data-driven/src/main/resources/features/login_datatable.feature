Feature: Login using Data Table

  Scenario: Verify login with multiple users using datatable
    Given user launches browser
    When user opens login page
    And user enters following credentials
      | username | password    |
      | student  | Password123 |
      | wrong    | wrong123    |
    Then user validates login results