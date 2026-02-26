Feature: Login using MySQL data

  Scenario: Verify login using database
    Given user launches browser
    When user opens login page
    And user logs in using database data
    Then close browser