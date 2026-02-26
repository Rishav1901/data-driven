Feature: Login using List

  Scenario: Enter multiple usernames using list
    Given user launches browser
    When user opens login page
    And user enters usernames
      | student |
      | admin   |
      | test123 |
    Then close browser