Feature: login functionality

  Scenario: Check Login with valid credentials
    Given User Navigated to Login Page
    When User Enter Valid Username And Valid Password
    Then User is LoggedIn Successfully and Welcome message appears

  #to run a scenario with multiple data
  Scenario Outline: Check Login with valid credentials
    Given User Navigated to Login Page
    When User Enter "<Username>" And "<Password>"
    Then User is LoggedIn Successfully and Welcome message appears
  Examples:
  | Username | Password |
  | aya12345 | 123      |
  | aya12345 | 12       |
  |aaaa      | 123      |
  |aaaa      | 222      |

#    Scenario: Check Login With Invalid Credentials
#      Given User Navigated to Login Page
#      When User Enter Invalid UserName And Password
#      Then User isn't LoggedIn and Error message appears