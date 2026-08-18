Feature: counter Functionality
  Scenario:verify counter increments
    Given user  open counterclick Application
    When user click the clickme button 5 times
    Then counter value should be 5
    And user close the browser