Feature: Home Page Filteration

  Scenario: User Filtered Products By Phone
    Given User Navigated to the Home Page
    When User Clicked On Phones Category
    Then All phone products appears

    Scenario: User Filtered Products By Laptops
      Given User Navigated to the Home Page
      When User Clicked On Laptops Category
      Then All Laptop products appears

      Scenario: User Filtered Products By Monitors
        Given User Navigated to the Home Page
        When User Clicked On Monitors Category
        Then All Monitors products appears