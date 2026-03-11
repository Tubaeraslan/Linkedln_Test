Feature: LinkedIn Automation Tests
  Scenario: Search by multiple titles and generate PDF
    Given Logged in to LinkedIn
    When Search for multiple titles

  Scenario: Create a company page, post, and delete it
    Given Logged in to LinkedIn2
    When Create a new company page
    And Post a message on the company page
    Then delete the company page
